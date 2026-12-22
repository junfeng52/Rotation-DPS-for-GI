package com.github.junfeng52.rotationdpsforgi.calc

import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.HitSnapshot
import com.github.junfeng52.rotationdpsforgi.model.RotationHit

/** Golpe de una rotación reducido a lo que importa para calcular el tiempo. */
class TimedHit(val owner: String, val kind: HitKind, val name: String, val ref: String?, val count: Float)

/**
 * Duración de una rotación a partir de los tiempos de animación de gcsim (60 FPS).
 *
 * Cada golpe es una acción (ataque normal N, ataque cargado, habilidad, definitiva o descendente). gcsim da, para cada
 * acción, los frames hasta poder hacer la siguiente acción concreta:
 * - ataque normal → siguiente ataque normal, ataque cargado, habilidad, definitiva o cambio de personaje;
 * - habilidad, definitiva, cargado, descendente → ataque, habilidad, definitiva, cambio…
 * La última acción cuenta su animación completa. Entre dos cambios de personaje seguidos pasan al menos
 * [SWAP_COOLDOWN] frames (enfriamiento del cambio de personaje del juego).
 *
 * Los golpes de un mismo lanzamiento de habilidad/definitiva (p. ej. impacto inicial y daño continuo) cuentan una vez.
 * Los golpes de tipo «Otro» no consumen tiempo. Si gcsim no tiene datos del personaje se usan los de KQM
 * ([FrameData]) y, si tampoco, una duración típica.
 */
object RotationTiming {
    private const val FPS = 60f
    private const val SWAP_COOLDOWN = 60f

    private enum class Type { NA, CA, SKILL, BURST, PLUNGE }

    private class Act(
        val owner: String, val type: Type, val index: Int, val talent: String, val hit: String, val count: Float,
        /** Posiciones (en la lista de golpes) que forman esta acción: los golpes del mismo lanzamiento cuentan juntos. */
        val hitIdx: MutableList<Int> = mutableListOf()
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
        seconds(main.rotation.map(::timed), main.name) { n -> team.firstOrNull { it.name == n }?.element?.name }

    /** [elementOf] devuelve el elemento de un personaje (solo se usa para los datos de KQM de Aether y Lumine). */
    fun seconds(hits: List<TimedHit>, mainName: String, elementOf: (String) -> String?): Float =
        frames(hits, mainName, elementOf) / FPS

    fun frames(hits: List<TimedHit>, mainName: String, elementOf: (String) -> String?): Float =
        schedule(hits, mainName, elementOf).lastOrNull()?.endFrame ?: 0f

    /**
     * Situa cada acción de la rotación en el tiempo (como el registro de acciones de gcsim): cuándo empieza y cuándo
     * puede empezar la siguiente. Los golpes que no consumen tiempo («Otro») no aparecen en ninguna acción.
     */
    fun schedule(hits: List<TimedHit>, mainName: String, elementOf: (String) -> String?): List<Span> {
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
            acts += Act(owner, type, index, talent, h.name, h.count, mutableListOf(hi))
        }

        val gc = HashMap<String, GcsimFrames.CharTables?>()
        val kqm = HashMap<String, FrameData.CharFrames?>()
        val spans = ArrayList<Span>()
        var t = 0f
        var lastSwap = -SWAP_COOLDOWN
        acts.forEachIndexed { i, a ->
            val next = acts.getOrNull(i + 1)
            val g = gc.getOrPut(a.owner) { GcsimFrames.of(a.owner) }
            val frames = gcsimFrames(a, next, g) ?: run {
                val k = kqm.getOrPut(a.owner) { FrameData.of(a.owner, elementOf(a.owner)) }
                kqmFrames(a, next, k)
            }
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

    // ---------------------------------------------------------------- gcsim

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

    // ---------------------------------------------------------------- KQM (respaldo)

    private fun pick(a: Act, f: FrameData.CharFrames): FrameData.Action? = when (a.type) {
        Type.NA -> f.na.getOrNull((a.index - 1).coerceAtLeast(0)) ?: f.na.lastOrNull()
        Type.CA -> f.ca.firstOrNull { norm(it.name).isNotEmpty() && norm(a.hit).contains(norm(it.name)) } ?: f.ca.firstOrNull()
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

    private fun kqmFrames(a: Act, next: Act?, f: FrameData.CharFrames?): Float {
        val repeats = if (a.type == Type.NA || a.type == Type.CA) a.count.coerceAtLeast(1f) else 1f
        val entry = f?.let { pick(a, it) } ?: return typical(a.type) * repeats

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

        val transition = keys.firstNotNullOfOrNull { entry[it] }?.toFloat() ?: typical(a.type)
        val repeat = if (a.type == Type.NA || a.type == Type.CA) {
            (a.count - 1f).coerceAtLeast(0f) * (entry[self] ?: entry["n1"] ?: transition.toInt()).toFloat()
        } else 0f
        return transition + repeat
    }
}
