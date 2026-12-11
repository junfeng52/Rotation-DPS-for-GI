package com.github.junfeng52.rotationdpsforgi.calc

import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.RotationHit
import com.github.junfeng52.rotationdpsforgi.model.Talent
import com.github.junfeng52.rotationdpsforgi.model.TalentHit

/** Crea golpes de rotación a partir de los talentos del personaje. */
object RotationBuilder {
    private val chainName = Regex("^\\d+-Hit DMG$")

    /** Golpes de talento de un tipo (Normal, Charged, Plunge, Skill, Burst). */
    fun options(c: Character, kind: HitKind): List<Pair<Talent, TalentHit>> =
        GameData.character(c.name)?.talents.orEmpty()
            .flatMap { t -> t.hits.filter { it.kind == kind }.map { t to it } }

    fun toHit(c: Character, talent: Talent, h: TalentHit) = RotationHit(
        name = h.name, multiplier = 0f, scaling = h.scaling, element = h.element ?: c.element,
        reaction = h.reaction, kind = h.kind, ref = "${talent.name}||${h.name}", owner = c.name
    )

    /** Cadena de ataques normales (1-Hit, 2-Hit, ...). */
    fun normalChain(c: Character): List<RotationHit> =
        options(c, HitKind.Normal).filter { chainName.matches(it.second.name) }.map { toHit(c, it.first, it.second) }

    /** Plantilla rápida: habilidad (E) → definitiva (Q) → cadena de ataques normales. */
    fun quick(c: Character): List<RotationHit> =
        options(c, HitKind.Skill).map { toHit(c, it.first, it.second) } +
            options(c, HitKind.Burst).map { toHit(c, it.first, it.second) } +
            normalChain(c)
}
