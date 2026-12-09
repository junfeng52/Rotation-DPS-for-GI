package com.github.junfeng52.rotationdpsforgi.calc

import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.model.Artifacts
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.EnemyConfig
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.RotationHit
import com.github.junfeng52.rotationdpsforgi.model.ScalingStat
import com.github.junfeng52.rotationdpsforgi.model.TalentHit
import com.github.junfeng52.rotationdpsforgi.ui.component.damageBonusStat

val NSTAT = StatType.entries.size
val NKIND = HitKind.entries.size
private val statByName: Map<String, StatType> = StatType.entries.associateBy { it.name }

/** Acumulador de bonificaciones (estadísticas, bonos de daño por tipo y efectos especiales). */
class Totals {
    val stat = FloatArray(NSTAT)
    val kind = FloatArray(NKIND)
    var resShred = 0f
    var defRed = 0f
    var reaction = 0f

    fun copyFrom(o: Totals) {
        System.arraycopy(o.stat, 0, stat, 0, NSTAT)
        System.arraycopy(o.kind, 0, kind, 0, NKIND)
        resShred = o.resShred; defRed = o.defRed; reaction = o.reaction
    }

    fun addVector(v: FloatArray) { for (i in 0 until NSTAT) stat[i] += v[i] }

    fun addAll(o: Totals) {
        for (i in 0 until NSTAT) stat[i] += o.stat[i]
        for (i in 0 until NKIND) kind[i] += o.kind[i]
        resShred += o.resShred; defRed += o.defRed; reaction += o.reaction
    }

    fun apply(e: Effect, refine: Int) {
        val v = e.valueAt(refine)
        when (e.stat) {
            "DmgBonus" -> kind[e.appliesTo.ordinal] += v
            "ResShred" -> resShred += v
            "DefReduction" -> defRed += v
            "ReactionBonus" -> reaction += v
            else -> statByName[e.stat]?.let { stat[it.ordinal] += v }
        }
    }
}

/** Valores base que no dependen de los artefactos. [baseAtk] incluye el ATQ del arma. */
class BaseCtx(val baseHp: Float, val baseAtk: Float, val baseDef: Float)

class FinalStats(
    val hp: Float, val atk: Float, val def: Float, val em: Float, val er: Float,
    val critRate: Float, val critDmg: Float,
    private val statArr: FloatArray, private val kindArr: FloatArray,
    val resShred: Float, val defReduction: Float, val reactionBonus: Float
) {
    fun bonusOf(t: StatType): Float = statArr[t.ordinal]

    val bonuses: Map<StatType, Float> by lazy {
        listOf(
            StatType.AnemoDMG, StatType.CryoDMG, StatType.ElectroDMG, StatType.GeoDMG,
            StatType.HydroDMG, StatType.PyroDMG, StatType.DendroDMG, StatType.PhysicalDMG
        ).associateWith { statArr[it.ordinal] }
    }

    fun kindBonus(kind: HitKind): Float =
        kindArr[HitKind.All.ordinal] + (if (kind != HitKind.All) kindArr[kind.ordinal] else 0f)
}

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

/** Golpe de la rotación con todos sus valores ya resueltos (sin estados de Compose). */
class HitParams(
    val name: String, val kind: HitKind, val scaling: ScalingStat, val mult: Float, val flat: Float,
    val count: Float, val bonusStat: StatType, val reactionMult: Float
)

class EvalCtx(val charLevel: Float, val enemyLevel: Float, val enemyRes: Float, val seconds: Float)

object DamageCalculator {

    // ---------------- efectos ----------------
    private fun mk(c: Character, source: String, prefix: String, e: Effect, refine: Int): ActiveEffect? {
        if (c.constelacion < e.minConst || c.ascension < e.minAsc) return null
        val key = "$prefix:${e.name}"
        return ActiveEffect(key, source, e, refine, e.defaultOn != (key in c.toggledEffects))
    }

    /** Efectos del personaje y de su arma. */
    fun charWeaponEffects(c: Character): List<ActiveEffect> {
        val list = mutableListOf<ActiveEffect>()
        GameData.character(c.name)?.effects?.forEach { e -> mk(c, c.name, "char", e, 1)?.let(list::add) }
        val w = c.currentWeapon
        w.catalogName?.let { GameData.weapon(it) }?.effects?.forEach { e -> mk(c, w.name, "weapon:${w.name}", e, w.refinement)?.let(list::add) }
        return list
    }

    /** Efectos de un conjunto con [pieces] piezas (2 o 4). */
    fun setEffects(c: Character, setName: String, pieces: Int): List<ActiveEffect> {
        val s = GameData.sets.firstOrNull { it.name == setName } ?: return emptyList()
        val src = if (pieces >= 4) s.fourPiece else s.twoPiece
        return src.mapNotNull { e -> mk(c, "${s.name} ($pieces)", "set:${s.name}:$pieces", e, 1) }
    }

    private fun activeSetEffects(c: Character, arts: Artifacts): List<ActiveEffect> {
        val counts = arts.artifactsMap.values.groupingBy { it.set }.eachCount()
        return counts.flatMap { (name, n) ->
            (if (n >= 2) setEffects(c, name, 2) else emptyList()) + (if (n >= 4) setEffects(c, name, 4) else emptyList())
        }
    }

    /** Todos los efectos aplicables: del personaje, del arma y de los conjuntos equipados. */
    fun effects(c: Character, arts: Artifacts = c.artifacts): List<ActiveEffect> =
        charWeaponEffects(c) + activeSetEffects(c, arts)

    // ---------------- acumulación ----------------
    private fun weaponAtk(c: Character): Float {
        val w = c.currentWeapon
        val wd = w.catalogName?.let { GameData.weapon(it) }
        return wd?.levelFor(w.level, w.ascension)?.atk ?: wd?.baseAtk ?: w.baseAtk
    }

    private fun weaponStat(c: Character): Pair<StatType?, Float> {
        val w = c.currentWeapon
        val wd = w.catalogName?.let { GameData.weapon(it) } ?: return w.secondaryType to w.secondaryValue
        val v = wd.levelFor(w.level, w.ascension)?.secondary ?: wd.secondaryValue
        return wd.secondaryStat to v
    }

    fun baseCtx(c: Character): BaseCtx {
        val row = GameData.character(c.name)?.statsFor(c.level, c.ascension)
        return BaseCtx(row?.hp ?: c.baseHp, (row?.atk ?: c.baseAtk) + weaponAtk(c), row?.def ?: c.baseDef)
    }

    /** Bonificaciones sin artefactos ni conjuntos: ascensión, arma, efectos y buffs manuales. */
    fun baseTotals(c: Character): Totals {
        val t = Totals()
        val b = c.buffs
        val data = GameData.character(c.name)
        val ascStat = data?.ascStat
        if (data != null && ascStat != null) t.stat[ascStat.ordinal] += data.ascValues.getOrElse(c.ascension) { 0f }
        val (ws, wv) = weaponStat(c)
        if (ws != null) t.stat[ws.ordinal] += wv
        t.stat[StatType.AtkPer.ordinal] += b.atkPct
        t.stat[StatType.Atk.ordinal] += b.atkFlat
        t.stat[StatType.CritRate.ordinal] += b.critRate
        t.stat[StatType.CritDMG.ordinal] += b.critDmg
        t.kind[HitKind.All.ordinal] += b.dmgBonus
        t.resShred += b.resShred; t.defRed += b.defReduction; t.reaction += b.reactionBonus
        charWeaponEffects(c).filter { it.enabled }.forEach { t.apply(it.effect, it.refine) }
        return t
    }

    /** Suma de los efectos activados de los conjuntos para el recuento de piezas dado. */
    fun setTotals(c: Character, setName: String, pieces: Int): Totals {
        val t = Totals()
        setEffects(c, setName, pieces).filter { it.enabled }.forEach { t.apply(it.effect, it.refine) }
        return t
    }

    private fun accumulate(c: Character, arts: Artifacts): Totals {
        val t = baseTotals(c)
        arts.stats.values.forEach { (k, v) -> t.stat[k.ordinal] += v }
        activeSetEffects(c, arts).filter { it.enabled }.forEach { t.apply(it.effect, it.refine) }
        return t
    }

    fun finalize(b: BaseCtx, t: Totals): FinalStats {
        val s = t.stat
        return FinalStats(
            hp = b.baseHp * (1f + s[StatType.HpPer.ordinal] / 100f) + s[StatType.Hp.ordinal],
            atk = b.baseAtk * (1f + s[StatType.AtkPer.ordinal] / 100f) + s[StatType.Atk.ordinal],
            def = b.baseDef * (1f + s[StatType.DefPer.ordinal] / 100f) + s[StatType.Def.ordinal],
            em = s[StatType.EM.ordinal], er = 100f + s[StatType.ER.ordinal],
            critRate = (5f + s[StatType.CritRate.ordinal]).coerceIn(0f, 100f),
            critDmg = 50f + s[StatType.CritDMG.ordinal],
            statArr = s, kindArr = t.kind,
            resShred = t.resShred, defReduction = t.defRed, reactionBonus = t.reaction
        )
    }

    fun stats(c: Character, arts: Artifacts = c.artifacts): FinalStats = finalize(baseCtx(c), accumulate(c, arts))

    // ---------------- golpes ----------------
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

    fun evalCtx(c: Character) = EvalCtx(c.level.toFloat() + 100f, EnemyConfig.level + 100f, EnemyConfig.res, c.rotationSeconds)

    fun hitParams(c: Character, hit: RotationHit) = HitParams(
        hit.name, hit.kind, hit.scaling, multiplier(c, hit), hit.flat, hit.count,
        hit.element.damageBonusStat(), hit.reaction.multiplier
    )

    fun hitParams(c: Character): List<HitParams> = c.rotation.map { hitParams(c, it) }

    /** Daño medio (con crítico esperado) de un golpe. */
    fun damage(ctx: EvalCtx, st: FinalStats, p: HitParams): Float {
        val scaling = when (p.scaling) {
            ScalingStat.Atk -> st.atk
            ScalingStat.Hp -> st.hp
            ScalingStat.Def -> st.def
            ScalingStat.EM -> st.em
        }
        val base = scaling * p.mult / 100f + p.flat
        val dmgBonus = 1f + (st.bonusOf(p.bonusStat) + st.kindBonus(p.kind)) / 100f
        val crit = 1f + st.critRate / 100f * st.critDmg / 100f
        val defMult = ctx.charLevel / (ctx.charLevel + ctx.enemyLevel * (1f - st.defReduction / 100f).coerceAtLeast(0f))
        val r = (ctx.enemyRes - st.resShred) / 100f
        val resMult = when {
            r < 0f -> 1f - r / 2f
            r < 0.75f -> 1f - r
            else -> 1f / (4f * r + 1f)
        }
        val reaction = if (p.reactionMult == 1f) 1f else
            p.reactionMult * (1f + 2.78f * st.em / (st.em + 1400f) + st.reactionBonus / 100f)
        return base * dmgBonus * crit * defMult * resMult * reaction * p.count
    }

    fun hitDamage(c: Character, st: FinalStats, hit: RotationHit): Float = damage(evalCtx(c), st, hitParams(c, hit))

    fun calculate(c: Character, arts: Artifacts = c.artifacts): RotationResult {
        val st = stats(c, arts)
        val ctx = evalCtx(c)
        val avgFactor = 1f + st.critRate / 100f * st.critDmg / 100f
        val hits = c.rotation.map {
            val avg = damage(ctx, st, hitParams(c, it))
            val non = avg / avgFactor
            HitResult(it.name, avg, it.kind, non, non * (1f + st.critDmg / 100f))
        }
        return RotationResult(hits, hits.sumOf { it.damage.toDouble() }.toFloat(), c.rotationSeconds)
    }
}
