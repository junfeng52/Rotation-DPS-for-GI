package com.github.junfeng52.rotationdpsforgi.calc

import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.RotationHit
import com.github.junfeng52.rotationdpsforgi.model.Talent
import com.github.junfeng52.rotationdpsforgi.model.TalentHit

/** Crea golpes de rotación a partir de los talentos del personaje. */
object RotationBuilder {
    private val chainName = Regex("^(\\d+)-Hit DMG$")

    /** Golpes de talento de un tipo (Normal, Charged, Plunge, Skill, Burst). */
    private val optionsCache = java.util.concurrent.ConcurrentHashMap<String, List<Pair<Talent, TalentHit>>>()
    private val chainsCache = java.util.concurrent.ConcurrentHashMap<String, List<NormalChain>>()

    /** Los talentos son datos fijos: se calculan una vez por personaje (se llama muchas veces en cada recomposición). */
    fun options(c: Character, kind: HitKind): List<Pair<Talent, TalentHit>> {
        val data = GameData.character(c.name) ?: return emptyList()
        return optionsCache.getOrPut("${c.name}|$kind") {
            data.talents.flatMap { t -> t.hits.filter { it.kind == kind }.map { t to it } }
        }
    }

    fun toHit(c: Character, talent: Talent, h: TalentHit) = RotationHit(
        name = h.name, multiplier = 0f, scaling = h.scaling, element = h.element ?: c.element,
        reaction = h.reaction, kind = h.kind, ref = "${talent.name}||${h.name}", owner = c.name
    )

    /** Número de golpe de una cadena («3-Hit DMG» → 3), o null si el nombre no es de cadena. */
    fun chainIndex(name: String): Int? = chainName.find(name)?.groupValues?.get(1)?.toIntOrNull()

    /**
     * Cadena de ataques normales de un talento: golpes 1, 2, 3… que SIEMPRE se hacen en orden empezando por el primero.
     * [enhanced] = ataques normales mejorados por una habilidad o definitiva (cuyos golpes no son de tipo Normal).
     */
    class NormalChain(val talent: Talent, val hits: List<TalentHit>, val enhanced: Boolean) {
        val label: String get() = if (enhanced) talent.name else "Ataque normal"
    }

    /** Cadenas disponibles del personaje: primero la normal y después las mejoradas (si el personaje las tiene). */
    fun chains(c: Character): List<NormalChain> {
        if (GameData.character(c.name) == null) return emptyList()
        return chainsCache.getOrPut(c.name) { computeChains(c) }
    }

    private fun computeChains(c: Character): List<NormalChain> {
        val talents = GameData.character(c.name)?.talents.orEmpty()
        val out = ArrayList<NormalChain>()
        var firstChainTalent = -1
        talents.forEachIndexed { ti, t ->
            val byIndex = t.hits.mapNotNull { h -> chainIndex(h.name)?.let { it to h } }.sortedBy { it.first }
            val run = ArrayList<TalentHit>()
            var expected = 1
            for ((idx, h) in byIndex) {
                if (idx == expected) { run += h; expected++ } else if (idx > expected) break
            }
            if (run.isNotEmpty()) {
                if (firstChainTalent < 0) firstChainTalent = ti
                // Mejorada: la cadena de otro talento distinto del ataque normal (la habilidad o la definitiva la activan).
                out += NormalChain(t, run, enhanced = ti != firstChainTalent || run.first().kind != HitKind.Normal)
            }
        }
        // Golpes normales que no son de cadena (p. ej. «Normal Attack DMG»): una cadena de un solo golpe.
        options(c, HitKind.Normal).filter { chainIndex(it.second.name) == null }
            .forEach { (t, h) -> out += NormalChain(t, listOf(h), enhanced = false) }
        return out.sortedBy { it.enhanced }
    }

    /** Primera cadena de ataques normales (1-Hit, 2-Hit, ...) del personaje. */
    fun normalChain(c: Character): List<RotationHit> =
        chains(c).firstOrNull()?.let { ch -> ch.hits.map { toHit(c, ch.talent, it) } }.orEmpty()
}
