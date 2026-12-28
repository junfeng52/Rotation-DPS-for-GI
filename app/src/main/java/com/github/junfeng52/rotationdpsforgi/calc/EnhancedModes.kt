package com.github.junfeng52.rotationdpsforgi.calc

import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Reaction
import com.github.junfeng52.rotationdpsforgi.model.RotationHit

/**
 * Modos que mejoran los ataques normales durante unos segundos tras usar una habilidad o una definitiva
 * (Hu Tao tras su E, Skirk tras su E, Xiao tras su Q, Mavuika…). Mientras el modo está activo, los ataques normales del
 * personaje pasan a ser los de su cadena mejorada; al terminar, vuelven a ser los normales. Nada de esto hay que
 * ponerlo a mano: se deduce del orden de la rotación y del tiempo que dura cada acción.
 */
object EnhancedModes {
    /** [trigger] = acción que activa el modo (Skill o Burst) y [seconds] lo que dura desde que se usa. */
    class Mode(val trigger: HitKind, val seconds: Float)

    /** Ventana de modo activa: quién, qué acción lo activó, cuánto dura y en qué frame empezó. */
    class Window(val owner: String, val trigger: HitKind, val seconds: Float, val startFrame: Float) {
        val endFrame: Float get() = startFrame + seconds * 60f
        val note: String get() = "${if (trigger == HitKind.Burst) "Q" else "E"} · ${"%.1f".format(seconds)} s"
    }

    /** Duración por defecto de un modo que no está en la tabla. */
    private const val DEFAULT_SECONDS = 10f

    /** Duraciones del juego (comprobadas con gcsim). Clave: identificador interno del personaje. */
    private val table = mapOf(
        "Hutao" to listOf(Mode(HitKind.Skill, 9f)),            // Paramita Papilio
        "Yoimiya" to listOf(Mode(HitKind.Skill, 10f)),         // Niwabi Fire-Dance
        "Xiao" to listOf(Mode(HitKind.Burst, 15f)),            // Bane of All Evil
        "Raiden" to listOf(Mode(HitKind.Burst, 7f)),           // Musou Isshin
        "Itto" to listOf(Mode(HitKind.Burst, 11f)),            // Royal Descent: Raging Oni King
        "Wanderer" to listOf(Mode(HitKind.Skill, 20f)),        // Windfavored
        "Cyno" to listOf(Mode(HitKind.Burst, 12f)),            // Pactsworn Pathclearer
        "Tartaglia" to listOf(Mode(HitKind.Skill, 30f)),       // Foul Legacy: Tide Withholder
        "Ayato" to listOf(Mode(HitKind.Skill, 6f)),            // Shunsuiken
        "Skirk" to listOf(Mode(HitKind.Skill, 12.6f)),         // Serpent's Subtlety
        "Mavuika" to listOf(Mode(HitKind.Skill, 8.9f), Mode(HitKind.Burst, 7f)) // Flamestrider / Sun's Strength
    )

    /** Modos del personaje; vacío si no tiene ataques normales mejorados en sus datos. */
    fun modes(c: Character): List<Mode> {
        val enhanced = RotationBuilder.chains(c).filter { it.enhanced }
        if (enhanced.isEmpty()) return emptyList()
        table[c.name]?.let { return it }
        // Personaje con cadena mejorada que no está en la tabla: la activa su habilidad (o su definitiva) durante 10 s.
        return enhanced.map { ch -> if (ch.hits.first().kind == HitKind.Burst) HitKind.Burst else HitKind.Skill }
            .distinct().map { Mode(it, DEFAULT_SECONDS) }
    }

    /** Cadena mejorada que activa [trigger]: la que tiene los golpes de ese tipo, o la primera mejorada. */
    fun chainFor(c: Character, trigger: HitKind): RotationBuilder.NormalChain? {
        val enhanced = RotationBuilder.chains(c).filter { it.enhanced }
        return enhanced.firstOrNull { it.hits.first().kind == trigger } ?: enhanced.firstOrNull()
    }

    /**
     * Para cada golpe de la rotación (por posición), la ventana de modo mejorado que está activa para su personaje en el
     * momento en que se hace, o null. Una ventana empieza cuando el personaje usa la habilidad o definitiva que la
     * activa y dura [Mode.seconds]; usarla otra vez la reinicia.
     */
    fun windows(main: Character, team: List<Character>, plain: List<RotationTiming.Span>? = null): Array<Window?> {
        val hits = main.rotation.toList()
        val out = arrayOfNulls<Window>(hits.size)
        if (hits.isEmpty() || team.none { modes(it).isNotEmpty() }) return out
        val spans = plain ?: RotationTiming.schedule(hits.map { RotationTiming.timed(it) }, main.name, { n -> team.firstOrNull { it.name == n }?.element?.name ?: ElementType.Elementless.name})
        val startOf = HashMap<Int, Float>()
        spans.forEach { sp -> sp.hitIndices.forEach { startOf[it] = sp.startFrame } }

        val current = HashMap<String, Window>()
        var last = 0f
        hits.forEachIndexed { i, h ->
            val ownerName = h.owner.ifEmpty { main.name }
            val t = startOf[i] ?: last
            last = t
            val ch = team.firstOrNull { it.name == ownerName } ?: return@forEachIndexed
            if (h.kind == HitKind.Skill || h.kind == HitKind.Burst) {
                modes(ch).firstOrNull { it.trigger == h.kind }?.let { current[ownerName] = Window(ownerName, it.trigger, it.seconds, t) }
            }
            current[ownerName]?.let { w -> if (t < w.endFrame) out[i] = w }
        }
        return out
    }

    /**
     * Los golpes de la rotación tal como se calculan: los ataques normales hechos dentro de un modo mejorado se
     * sustituyen por el mismo golpe de la cadena mejorada. Una cadena elegida a mano como mejorada no se toca.
     */
    fun effectiveHits(main: Character, team: List<Character>): List<RotationHit> {
        val hits = main.rotation.toList()
        if (hits.none { RotationBuilder.chainIndex(it.name) != null }) return hits
        val windows = windows(main, team)
        if (windows.all { it == null }) return hits
        return hits.mapIndexed { i, h ->
            val w = windows[i]
            val idx = RotationBuilder.chainIndex(h.name)
            val owner = team.firstOrNull { it.name == h.owner.ifEmpty { main.name } }
            if (w == null || idx == null || owner == null) return@mapIndexed h
            val normal = RotationBuilder.chains(owner).firstOrNull { !it.enhanced }
            if (normal == null || h.ref?.substringBefore("||") != normal.talent.name) return@mapIndexed h
            val enhanced = chainFor(owner, w.trigger) ?: return@mapIndexed h
            val source = enhanced.hits[(idx - 1).coerceIn(0, enhanced.hits.size - 1)]
            RotationBuilder.toHit(owner, enhanced.talent, source).also {
                it.count = h.count
                if (h.reaction != Reaction.None) it.reaction = h.reaction
            }
        }
    }
}
