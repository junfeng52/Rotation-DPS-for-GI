package com.github.junfeng52.rotationdpsforgi.calc

import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.HitSnapshot
import com.github.junfeng52.rotationdpsforgi.model.RotationHit

/** Golpe de una rotación reducido a lo que importa para calcular el tiempo. */
class TimedHit(val owner: String, val kind: HitKind, val name: String, val ref: String?, val count: Float)

/**
 * Duración de una rotación a partir de los frames de animación (60 FPS).
 *
 * Fuente principal: KQM Theorycrafting Library ([FrameData]), que cuenta la animación completa de cada ataque. Cada golpe
 * es una acción (ataque normal N, ataque cargado, habilidad, definitiva o descendente) y tarda lo que indica KQM hasta
 * poder hacer la siguiente: `next_na` (otro ataque normal), `ca` (cargado), `n1` (volver a atacar), `skill`, `burst`,
 * `plunge` o `swap` (cambiar de personaje; si falta, el tiempo normal de la acción).
 *
 * gcsim ([GcsimFrames]) solo se usa para los personajes o acciones que KQM no tiene (cuenta algunos frames de animación
 * menos) y, si tampoco, una duración típica. Entre dos cambios de personaje seguidos pasan al menos [SWAP_COOLDOWN]
 * frames (enfriamiento del cambio de personaje del juego).
 *
 * Los golpes de un mismo lanzamiento de habilidad/definitiva (p. ej. impacto inicial y daño continuo) cuentan una vez.
 * Los golpes de tipo «Otro» no consumen tiempo.
 */
object RotationTiming {
    private const val FPS = 60f
    private const val SWAP_COOLDOWN = 60f

    private enum class Type { NA, CA, SKILL, BURST, PLUNGE }

    private class Act(
        val owner: String, val type: Type, val index: Int, val talent: String, val hit: String, val count: Float,
        /** Posiciones (en la lista de golpes) que forman esta acción: los golpes del mismo lanzamiento cuentan juntos. */
        val hitIdx: MutableList<Int> = mutableListOf(),
        /** Ataque hecho con el modo mejorado activo: usa los frames «(in E)/(in Q)» de KQM si el personaje los tiene. */
        val enhanced: Boolean = false
    )

    /** Acción ya situada en el tiempo (en frames desde el inicio de la rotación). */
    class Span(val owner: String, val hitIndices: List<Int>, val startFrame: Float, val endFrame: Float)

    private val chainIndex = Regex("^\\s*(\\d+)")

    /** «N-Hit DMG»: golpe de una cadena de ataques normales, también los mejorados por una habilidad o definitiva. */
    private val chainName = Regex("^\\s*(\\d+)-Hit DMG\\s*$")
    private fun norm(s: String) = s.lowercase().filter { it.isLetterOrDigit() }

    /** Frames típicos cuando no hay datos del personaje o de la acción. */
    private fun typical(t: Type) = when (t) {
        Type.NA -> 25f
        Type.CA -> 55f
        Type.PLUNGE -> 60f
        Type.SKILL -> 50f
        Type.BURST -> 90f
    }

    fun timed(h: RotationHit) = TimedHit(h.owner, h.kind, h.name, h.ref, h.count)
    fun timed(h: HitSnapshot) = TimedHit(h.owner, h.kind, h.name, h.ref, h.count)

    /** Segundos de la rotación del personaje principal [main] con el [team] actual. */
    fun seconds(main: Character, team: List<Character>): Float =
        (scheduleFor(main, team).lastOrNull()?.endFrame ?: 0f) / FPS

    /**
     * Línea de tiempo de la rotación del personaje principal. Primero se calcula sin modos para saber cuándo se usa cada
     * habilidad o definitiva; con eso se ve qué ataques normales caen dentro de un modo mejorado y se vuelve a calcular
     * usando sus frames propios (solo cambia algo en los personajes con frames distintos dentro del modo).
     */
    fun scheduleFor(main: Character, team: List<Character>): List<Span> {
        val hits = main.rotation.map { timed(it) }
        val elementOf = { n: String -> team.firstOrNull { it.name == n }?.element?.name }
        val plain = schedule(hits, main.name, elementOf)
        val windows = EnhancedModes.windows(main, team, plain)
        val inMode = windows.indices.filter { windows[it] != null }.toSet()
        return if (inMode.isEmpty()) plain else schedule(hits, main.name, elementOf, inMode)
    }

    /** [elementOf] devuelve el elemento de un personaje (solo se usa para los datos de KQM de Aether y Lumine). */
    fun seconds(hits: List<TimedHit>, mainName: String, elementOf: (String) -> String?): Float =
        frames(hits, mainName, elementOf) / FPS

    fun frames(hits: List<TimedHit>, mainName: String, elementOf: (String) -> String?): Float =
        schedule(hits, mainName, elementOf).lastOrNull()?.endFrame ?: 0f

    /**
     * Situa cada acción de la rotación en el tiempo (como el registro de acciones de gcsim): cuándo empieza y cuándo
     * puede empezar la siguiente. Los golpes que no consumen tiempo («Otro») no aparecen en ninguna acción.
     */
    fun schedule(hits: List<TimedHit>, mainName: String, elementOf: (String) -> String?, enhancedHits: Set<Int> = emptySet()): List<Span> {
        val acts = ArrayList<Act>()
        for ((hi, h) in hits.withIndex()) {
            val type = when {
                h.kind == HitKind.Charged -> Type.CA
                h.kind == HitKind.Plunge -> Type.PLUNGE
                h.kind == HitKind.Normal -> Type.NA
                (h.kind == HitKind.Skill || h.kind == HitKind.Burst) && chainName.matches(h.name) -> Type.NA
                h.kind == HitKind.Skill -> Type.SKILL
                h.kind == HitKind.Burst -> Type.BURST
                else -> continue
            }
            val owner = h.owner.ifEmpty { mainName }
            val talent = h.ref?.substringBefore("||").orEmpty()
            val prev = acts.lastOrNull()
            // Otro golpe del mismo lanzamiento de habilidad/definitiva: no vuelve a gastar tiempo.
            if (prev != null && (type == Type.SKILL || type == Type.BURST) && prev.owner == owner &&
                prev.type == type && talent.isNotEmpty() && prev.talent == talent && prev.hit != h.name
            ) {
                prev.hitIdx += hi
                continue
            }
            val index = if (type == Type.NA) chainIndex.find(h.name)?.groupValues?.get(1)?.toIntOrNull() ?: 1 else 0
            acts += Act(owner, type, index, talent, h.name, h.count, mutableListOf(hi), hi in enhancedHits)
        }

        val gc = HashMap<String, GcsimFrames.CharTables?>()
        val kqm = HashMap<String, FrameData.CharFrames?>()
        val spans = ArrayList<Span>()
        var t = 0f
        var lastSwap = -SWAP_COOLDOWN
        acts.forEachIndexed { i, a ->
            val next = acts.getOrNull(i + 1)
            val g = gc.getOrPut(a.owner) { GcsimFrames.of(a.owner) }
            val k = kqm.getOrPut(a.owner) { FrameData.of(a.owner, elementOf(a.owner)) }
            val frames = kqmFrames(a, next, k) ?: gcsimFrames(a, next, g) ?: typicalFrames(a)
            var end = t + frames
            // Cambio de personaje: no puede ocurrir antes de que pase el enfriamiento del cambio anterior.
            if (next != null && next.owner != a.owner) {
                end = maxOf(end, lastSwap + SWAP_COOLDOWN)
                lastSwap = end
            }
            spans += Span(a.owner, a.hitIdx.toList(), t, end)
            t = end
        }
        return spans
    }

    // ---------------------------------------------------------------- gcsim (respaldo)

    private fun gcTable(a: Act, g: GcsimFrames.CharTables): GcsimFrames.Table? {
        val h = norm(a.hit)
        return when (a.type) {
            Type.NA -> g.na.getOrNull((a.index - 1).coerceAtLeast(0)) ?: g.na.lastOrNull()
            Type.CA -> if (g.ca.size > 1 && (h.contains("full") || h.contains("charged"))) g.ca.last() else g.ca.firstOrNull()
            Type.SKILL -> if (h.contains("hold") && g.skillHold != null) g.skillHold else g.skill
            Type.BURST -> g.burst
            Type.PLUNGE -> if (h.contains("low")) g.low ?: g.high else g.high ?: g.low
        }
    }

    private fun gcNext(a: Act, next: Act): GcsimFrames.Next = when {
        next.owner != a.owner -> GcsimFrames.Next.Swap
        else -> when (next.type) {
            Type.NA -> GcsimFrames.Next.Attack
            Type.CA -> GcsimFrames.Next.Charge
            Type.SKILL -> GcsimFrames.Next.Skill
            Type.BURST -> GcsimFrames.Next.Burst
            Type.PLUNGE -> if (norm(next.hit).contains("low")) GcsimFrames.Next.LowPlunge else GcsimFrames.Next.HighPlunge
        }
    }

    /** Frames de [a] según gcsim, o null si no hay datos de esa acción. */
    private fun gcsimFrames(a: Act, next: Act?, g: GcsimFrames.CharTables?): Float? {
        val table = g?.let { gcTable(a, it) } ?: return null
        val transition = if (next == null) table.animation else table.after(gcNext(a, next))
        // Ataques normales/cargados repetidos: cada repetición extra se encadena consigo misma.
        val repeat = when (a.type) {
            Type.NA -> (a.count - 1f).coerceAtLeast(0f) * table.after(GcsimFrames.Next.Attack)
            Type.CA -> (a.count - 1f).coerceAtLeast(0f) * table.after(GcsimFrames.Next.Charge)
            else -> 0f
        }
        return transition + repeat
    }

    // ---------------------------------------------------------------- KQM (fuente principal)

    private fun pick(a: Act, f: FrameData.CharFrames): FrameData.Action? = when (a.type) {
        Type.NA -> (if (a.enhanced && f.naMode.isNotEmpty()) f.naMode else f.na).let { l -> l.getOrNull((a.index - 1).coerceAtLeast(0)) ?: l.lastOrNull() }
        Type.CA -> (if (a.enhanced && f.caMode.isNotEmpty()) f.caMode else f.ca).let { l -> l.firstOrNull { norm(it.name).isNotEmpty() && norm(a.hit).contains(norm(it.name)) } ?: l.firstOrNull() }
        Type.PLUNGE -> f.plunge.firstOrNull()
        Type.SKILL -> {
            val h = norm(a.hit)
            f.skill.firstOrNull { e ->
                val n = norm(e.name)
                (n.contains("hold") && h.contains("hold")) || ((n.contains("press") || n.contains("tap")) && (h.contains("press") || h.contains("tap")))
            } ?: f.skill.firstOrNull()
        }
        Type.BURST -> f.burst.firstOrNull()
    }

    /** Frames de [a] según KQM, o null si KQM no tiene datos de ese personaje o de esa acción. */
    private fun kqmFrames(a: Act, next: Act?, f: FrameData.CharFrames?): Float? {
        val entry = f?.let { pick(a, it) } ?: return null

        val keys = ArrayList<String>()
        if (next != null) {
            if (next.owner != a.owner) keys += "swap"
            else keys += when (next.type) {
                Type.NA -> if (a.type == Type.NA) "next_na" else "n1"
                Type.CA -> "ca"
                Type.SKILL -> "skill"
                Type.BURST -> "burst"
                Type.PLUNGE -> "plunge"
            }
        }
        val self = if (a.type == Type.NA) "next_na" else "n1"
        keys += listOf(self, "n1", "next_na", "release", "hm")

        val transition = keys.firstNotNullOfOrNull { entry[it] }?.toFloat() ?: return null
        val repeat = if (a.type == Type.NA || a.type == Type.CA) {
            (a.count - 1f).coerceAtLeast(0f) * (entry[self] ?: entry["n1"] ?: transition.toInt()).toFloat()
        } else 0f
        return transition + repeat
    }

    /** Duración típica cuando no hay datos de ninguna fuente. */
    private fun typicalFrames(a: Act): Float =
        typical(a.type) * if (a.type == Type.NA || a.type == Type.CA) a.count.coerceAtLeast(1f) else 1f
}
