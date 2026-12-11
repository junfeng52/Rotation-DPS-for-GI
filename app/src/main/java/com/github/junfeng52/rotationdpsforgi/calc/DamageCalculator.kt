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
private val flatStats = setOf("Hp", "Atk", "Def", "EM")

/** Acumulador de bonificaciones (estadísticas, bonos de daño por tipo, efectos especiales y derivados). */
class Totals {
    val stat = FloatArray(NSTAT)
    val kind = FloatArray(NKIND)
    var resShred = 0f
    var defRed = 0f
    var reaction = 0f
    /** Efectos que dependen de otra estadística final (p. ej. ATQ según PV o Recarga). */
    val derived = ArrayList<Pair<Effect, Int>>()

    fun apply(e: Effect, refine: Int) {
        if (e.from.isNotEmpty()) { derived.add(e to refine); return }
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
    val nonCrit: Float = damage, val crit: Float = damage, val owner: String = ""
)

data class RotationResult(val hits: List<HitResult>, val total: Float, val seconds: Float) {
    val dps: Float get() = if (seconds > 0f) total / seconds else 0f

    /** Daño total agrupado por tipo de golpe. */
    val byKind: Map<HitKind, Float>
        get() = hits.groupBy { it.kind }.mapValues { (_, l) -> l.sumOf { it.damage.toDouble() }.toFloat() }

    /** Daño total de cada personaje del equipo. */
    val byOwner: Map<String, Float>
        get() = hits.groupBy { it.owner }.mapValues { (_, l) -> l.sumOf { it.damage.toDouble() }.toFloat() }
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

    /** Efectos del personaje y de su arma (pasivas). */
    fun charWeaponEffects(c: Character): List<ActiveEffect> {
        val list = mutableListOf<ActiveEffect>()
        GameData.character(c.name)?.effects?.forEach { e -> mk(c, c.name, "char", e, 1)?.let(list::add) }
        val w = c.currentWeapon
        w.effects.forEach { e -> mk(c, w.name, "weapon:${w.key}", e, w.refinement)?.let(list::add) }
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
    /** Estadísticas base del personaje al nivel y ascensión actuales (sin arma ni artefactos). */
    fun charBase(c: Character): Triple<Float, Float, Float> {
        val row = GameData.character(c.name)?.statsFor(c.level, c.ascension)
        return Triple(row?.hp ?: c.baseHp, row?.atk ?: c.baseAtk, row?.def ?: c.baseDef)
    }

    fun baseCtx(c: Character): BaseCtx {
        val (hp, atk, def) = charBase(c)
        return BaseCtx(hp, atk + c.currentWeapon.baseAtk, def)
    }

    /** Bonificaciones sin artefactos ni conjuntos: ascensión, arma, efectos y buffs manuales. */
    fun baseTotals(c: Character): Totals {
        val t = Totals()
        val b = c.buffs
        val data = GameData.character(c.name)
        val ascStat = data?.ascStat
        if (data != null && ascStat != null) t.stat[ascStat.ordinal] += data.ascValues.getOrElse(c.ascension) { 0f }
        val w = c.currentWeapon
        w.subStat?.let { t.stat[it.ordinal] += w.subValue }
        t.stat[StatType.AtkPer.ordinal] += b.atkPct
        t.stat[StatType.Atk.ordinal] += b.atkFlat
        t.stat[StatType.CritRate.ordinal] += b.critRate
        t.stat[StatType.CritDMG.ordinal] += b.critDmg
        t.kind[HitKind.All.ordinal] += b.dmgBonus
        t.resShred += b.resShred; t.defRed += b.defReduction; t.reaction += b.reactionBonus
        charWeaponEffects(c).filter { it.enabled }.forEach { t.apply(it.effect, it.refine) }
        return t
    }

    private fun accumulate(c: Character, arts: Artifacts): Totals {
        val t = baseTotals(c)
        arts.stats.values.forEach { (k, v) -> t.stat[k.ordinal] += v }
        activeSetEffects(c, arts).filter { it.enabled }.forEach { t.apply(it.effect, it.refine) }
        return t
    }

    fun finalize(b: BaseCtx, t: Totals): FinalStats {
        var s = t.stat
        var kinds = t.kind
        if (t.derived.isNotEmpty()) {
            s = s.copyOf(); kinds = kinds.copyOf()
            val hp0 = b.baseHp * (1f + s[StatType.HpPer.ordinal] / 100f) + s[StatType.Hp.ordinal]
            val def0 = b.baseDef * (1f + s[StatType.DefPer.ordinal] / 100f) + s[StatType.Def.ordinal]
            val em0 = s[StatType.EM.ordinal]
            val er0 = 100f + s[StatType.ER.ordinal]
            for ((e, refine) in t.derived) {
                val srcPct = e.from == "ER"
                val src = when (e.from) { "Hp" -> hp0; "Def" -> def0; "EM" -> em0; "ER" -> er0; else -> continue }
                val adj = src + e.fromOffset * (if (srcPct) 100f else 1f)
                val tgtPct = e.stat !in flatStats
                val factor = when { srcPct == tgtPct -> 1f; !srcPct -> 100f; else -> 0.01f }
                var v = (e.valueAt(refine) * adj * factor).coerceAtLeast(0f)
                if (e.cap.isNotEmpty()) v = minOf(v, e.cap.getOrElse(refine - 1) { e.cap.last() } * (if (tgtPct) 100f else 1f))
                if (e.stat == "DmgBonus") kinds[e.appliesTo.ordinal] += v
                else statByName[e.stat]?.let { s[it.ordinal] += v }
            }
        }
        return FinalStats(
            hp = b.baseHp * (1f + s[StatType.HpPer.ordinal] / 100f) + s[StatType.Hp.ordinal],
            atk = b.baseAtk * (1f + s[StatType.AtkPer.ordinal] / 100f) + s[StatType.Atk.ordinal],
            def = b.baseDef * (1f + s[StatType.DefPer.ordinal] / 100f) + s[StatType.Def.ordinal],
            em = s[StatType.EM.ordinal], er = 100f + s[StatType.ER.ordinal],
            critRate = (5f + s[StatType.CritRate.ordinal]).coerceIn(0f, 100f),
            critDmg = 50f + s[StatType.CritDMG.ordinal],
            statArr = s, kindArr = kinds,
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

    fun evalCtx(c: Character, seconds: Float = c.rotationSeconds) =
        EvalCtx(c.level.toFloat() + 100f, EnemyConfig.level + 100f, EnemyConfig.res, seconds)

    fun hitParams(c: Character, hit: RotationHit) = HitParams(
        hit.name, hit.kind, hit.scaling, multiplier(c, hit), hit.flat, hit.count,
        hit.element.damageBonusStat(), hit.reaction.multiplier
    )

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

    /**
     * Calcula la rotación de [main] con golpes de cualquier miembro del [team]: cada golpe usa
     * las estadísticas, el arma y los talentos de quien lo realiza. Un golpe cuyo dueño ya no está
     * en el equipo no hace daño.
     */
    fun calculateTeam(main: Character, team: List<Character>): RotationResult {
        val cache = HashMap<String, Pair<FinalStats, EvalCtx>>()
        val hits = main.rotation.map { hit ->
            val ownerName = hit.owner.ifEmpty { main.name }
            val owner = team.firstOrNull { it.name == ownerName }
            if (owner == null) {
                HitResult(hit.name, 0f, hit.kind, 0f, 0f, ownerName)
            } else {
                val (st, ctx) = cache.getOrPut(owner.name) { stats(owner) to evalCtx(owner, main.rotationSeconds) }
                val avg = damage(ctx, st, hitParams(owner, hit))
                val non = avg / (1f + st.critRate / 100f * st.critDmg / 100f)
                HitResult(hit.name, avg, hit.kind, non, non * (1f + st.critDmg / 100f), owner.name)
            }
        }
        return RotationResult(hits, hits.sumOf { it.damage.toDouble() }.toFloat(), main.rotationSeconds)
    }
}
