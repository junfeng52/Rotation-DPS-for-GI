package com.github.junfeng52.rotationdpsforgi.calc

import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.EnemyConfig
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.RotationHit
import com.github.junfeng52.rotationdpsforgi.model.ScalingStat
import com.github.junfeng52.rotationdpsforgi.model.TalentHit
import com.github.junfeng52.rotationdpsforgi.ui.component.damageBonusStat

data class FinalStats(
    val hp: Float, val atk: Float, val def: Float, val em: Float, val er: Float,
    val critRate: Float, val critDmg: Float,
    val bonuses: Map<StatType, Float>,
    val dmgByKind: Map<HitKind, Float>,
    val resShred: Float, val defReduction: Float, val reactionBonus: Float
)

data class HitResult(
    val name: String, val damage: Float, val kind: HitKind = HitKind.Other,
    val nonCrit: Float = damage, val crit: Float = damage
)

data class RotationResult(val hits: List<HitResult>, val total: Float, val seconds: Float) {
    val dps: Float get() = if (seconds > 0f) total / seconds else 0f

    /** Daño total agrupado por tipo de golpe. */
    val byKind: Map<HitKind, Float>
        get() = hits.groupBy { it.kind }.mapValues { (_, l) -> l.sumOf { it.damage.toDouble() }.toFloat() }
}

/** Efecto aplicable al personaje (cumple constelación/ascensión). */
data class ActiveEffect(val key: String, val source: String, val effect: Effect, val refine: Int, val enabled: Boolean)

object DamageCalculator {

    /** Todos los efectos aplicables: del personaje, del arma y de los conjuntos de artefactos. */
    fun effects(c: Character): List<ActiveEffect> {
        val list = mutableListOf<ActiveEffect>()
        fun add(source: String, prefix: String, e: Effect, refine: Int) {
            if (c.constelacion < e.minConst || c.ascension < e.minAsc) return
            val key = "$prefix:${e.name}"
            list.add(ActiveEffect(key, source, e, refine, e.defaultOn != (key in c.toggledEffects)))
        }
        GameData.character(c.name)?.effects?.forEach { add(c.name, "char", it, 1) }
        val w = c.currentWeapon
        w.catalogName?.let { GameData.weapon(it) }?.effects?.forEach { add(w.name, "weapon:${w.name}", it, w.refinement) }
        val counts = c.artifacts.artifactsMap.values.groupingBy { it.set }.eachCount()
        GameData.sets.forEach { s ->
            val n = counts[s.name] ?: 0
            if (n >= 2) s.twoPiece.forEach { add("${s.name} (2)", "set:${s.name}:2", it, 1) }
            if (n >= 4) s.fourPiece.forEach { add("${s.name} (4)", "set:${s.name}:4", it, 1) }
        }
        return list
    }

    fun stats(c: Character): FinalStats {
        val data = GameData.character(c.name)
        val row = data?.statsFor(c.level, c.ascension)
        val b = c.buffs
        val w = c.currentWeapon
        val wd = w.catalogName?.let { GameData.weapon(it) }
        val wl = wd?.levelFor(w.level, w.ascension)
        val wAtk = wl?.atk ?: wd?.baseAtk ?: w.baseAtk
        val wStatType = if (wd != null) wd.secondaryStat else w.secondaryType
        val wStatValue = wl?.secondary ?: (if (wd != null) wd.secondaryValue else w.secondaryValue)

        val extra = HashMap<StatType, Float>()
        val dmgByKind = HashMap<HitKind, Float>()
        dmgByKind[HitKind.All] = b.dmgBonus
        var resShred = b.resShred
        var defRed = b.defReduction
        var reactionBonus = b.reactionBonus

        val ascStat = data?.ascStat
        if (data != null && ascStat != null) {
            extra[ascStat] = (extra[ascStat] ?: 0f) + data.ascValues.getOrElse(c.ascension) { 0f }
        }
        for (ae in effects(c)) {
            if (!ae.enabled) continue
            val v = ae.effect.valueAt(ae.refine)
            when (ae.effect.stat) {
                "DmgBonus" -> dmgByKind[ae.effect.appliesTo] = (dmgByKind[ae.effect.appliesTo] ?: 0f) + v
                "ResShred" -> resShred += v
                "DefReduction" -> defRed += v
                "ReactionBonus" -> reactionBonus += v
                else -> StatType.entries.firstOrNull { it.name == ae.effect.stat }
                    ?.let { extra[it] = (extra[it] ?: 0f) + v }
            }
        }

        val art = c.artifacts.stats
        fun s(t: StatType) = art[t] + (if (wStatType == t) wStatValue else 0f) + (extra[t] ?: 0f)

        val baseHp = row?.hp ?: c.baseHp
        val baseAtk = row?.atk ?: c.baseAtk
        val baseDef = row?.def ?: c.baseDef
        val atk = (baseAtk + wAtk) * (1f + (s(StatType.AtkPer) + b.atkPct) / 100f) + s(StatType.Atk) + b.atkFlat
        val hp = baseHp * (1f + s(StatType.HpPer) / 100f) + s(StatType.Hp)
        val def = baseDef * (1f + s(StatType.DefPer) / 100f) + s(StatType.Def)
        val bonuses = listOf(
            StatType.AnemoDMG, StatType.CryoDMG, StatType.ElectroDMG, StatType.GeoDMG,
            StatType.HydroDMG, StatType.PyroDMG, StatType.DendroDMG, StatType.PhysicalDMG
        ).associateWith { s(it) }

        return FinalStats(
            hp = hp, atk = atk, def = def, em = s(StatType.EM), er = 100f + s(StatType.ER),
            critRate = (5f + s(StatType.CritRate) + b.critRate).coerceIn(0f, 100f),
            critDmg = 50f + s(StatType.CritDMG) + b.critDmg,
            bonuses = bonuses, dmgByKind = dmgByKind,
            resShred = resShred, defReduction = defRed, reactionBonus = reactionBonus
        )
    }

    fun findTalentHit(c: Character, ref: String): TalentHit? {
        val parts = ref.split("||")
        if (parts.size < 2) return null
        return GameData.character(c.name)?.talents?.firstOrNull { it.name == parts[0] }
            ?.hits?.firstOrNull { it.name == parts[1] }
    }

    /** Multiplicador efectivo (%): del talento si el golpe está vinculado, si no el manual. */
    fun multiplier(c: Character, hit: RotationHit): Float {
        val th = hit.ref?.let { findTalentHit(c, it) } ?: return hit.multiplier
        return th.mult(c.talentLevel(th.kind))
    }

    fun hitDamage(c: Character, st: FinalStats, hit: RotationHit): Float {
        val scaling = when (hit.scaling) {
            ScalingStat.Atk -> st.atk
            ScalingStat.Hp -> st.hp
            ScalingStat.Def -> st.def
            ScalingStat.EM -> st.em
        }
        val base = scaling * multiplier(c, hit) / 100f + hit.flat
        val kindBonus = (st.dmgByKind[HitKind.All] ?: 0f) +
            (if (hit.kind != HitKind.All) st.dmgByKind[hit.kind] ?: 0f else 0f)
        val dmgBonus = 1f + ((st.bonuses[hit.element.damageBonusStat()] ?: 0f) + kindBonus) / 100f
        val crit = 1f + st.critRate / 100f * st.critDmg / 100f

        val charLevel = c.level.toFloat() + 100f
        val enemyLevel = EnemyConfig.level + 100f
        val defMult = charLevel / (charLevel + enemyLevel * (1f - st.defReduction / 100f).coerceAtLeast(0f))

        val r = (EnemyConfig.res - st.resShred) / 100f
        val resMult = when {
            r < 0f -> 1f - r / 2f
            r < 0.75f -> 1f - r
            else -> 1f / (4f * r + 1f)
        }
        val reaction = if (hit.reaction.multiplier == 1f) 1f else
            hit.reaction.multiplier * (1f + 2.78f * st.em / (st.em + 1400f) + st.reactionBonus / 100f)

        return base * dmgBonus * crit * defMult * resMult * reaction * hit.count
    }

    fun calculate(c: Character): RotationResult {
        val st = stats(c)
        val avgFactor = 1f + st.critRate / 100f * st.critDmg / 100f
        val hits = c.rotation.map {
            val avg = hitDamage(c, st, it)
            val non = avg / avgFactor
            HitResult(it.name, avg, it.kind, non, non * (1f + st.critDmg / 100f))
        }
        return RotationResult(hits, hits.sumOf { it.damage.toDouble() }.toFloat(), c.rotationSeconds)
    }
}
