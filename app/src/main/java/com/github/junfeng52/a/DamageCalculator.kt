package com.example.genshincalc

import com.example.genshincalc.StatType.*
import kotlin.math.max
import kotlin.math.min

data class BaseValues(val hp: Double, val atk: Double, val def: Double)

data class ResolvedStats(
    val hp: Double, val atk: Double, val def: Double, val em: Double,
    val cr: Double, val cd: Double, val er: Double,
    val dmgBonus: Double, val reactionBonus: Double,
    val defShred: Double, val resShred: Double
)

enum class ReactionKind { NONE, AMPLIFY, CATALYZE, TRANSFORMATIVE }

/** coef: multiplicador (amplificadoras), coeficiente (catalizadoras / transformativas). */
enum class Reaction(
    val label: String,
    val kind: ReactionKind,
    val coef: Double,
    val element: Element? = null
) {
    NONE("Sin reacción", ReactionKind.NONE, 1.0),
    VAPORIZE_FWD("Vaporize (Pyro sobre Hydro) ×1.5", ReactionKind.AMPLIFY, 1.5),
    VAPORIZE_REV("Vaporize inversa (Hydro sobre Pyro) ×2", ReactionKind.AMPLIFY, 2.0),
    MELT_FWD("Melt (Pyro sobre Cryo) ×2", ReactionKind.AMPLIFY, 2.0),
    MELT_REV("Melt inversa (Cryo sobre Pyro) ×1.5", ReactionKind.AMPLIFY, 1.5),
    AGGRAVATE("Aggravate", ReactionKind.CATALYZE, 1.15),
    SPREAD("Spread", ReactionKind.CATALYZE, 1.25),
    OVERLOADED("Overloaded", ReactionKind.TRANSFORMATIVE, 2.75, Element.PYRO),
    ELECTROCHARGED("Electro-Charged", ReactionKind.TRANSFORMATIVE, 2.0, Element.ELECTRO),
    SUPERCONDUCT("Superconduct", ReactionKind.TRANSFORMATIVE, 0.5, Element.CRYO),
    SHATTER("Shatter", ReactionKind.TRANSFORMATIVE, 3.0, Element.PHYSICAL),
    SWIRL("Swirl (elemento de la habilidad)", ReactionKind.TRANSFORMATIVE, 0.6),
    BURNING("Burning (tick)", ReactionKind.TRANSFORMATIVE, 0.25, Element.PYRO),
    BLOOM("Bloom", ReactionKind.TRANSFORMATIVE, 2.0, Element.DENDRO),
    HYPERBLOOM("Hyperbloom", ReactionKind.TRANSFORMATIVE, 3.0, Element.DENDRO),
    BURGEON("Burgeon", ReactionKind.TRANSFORMATIVE, 3.0, Element.DENDRO)
}

data class DamageInput(
    val stats: ResolvedStats,
    val ability: Ability,
    val multiplierPct: Double,
    val secondMultiplierPct: Double,
    val flatAdd: Double,
    val reaction: Reaction,
    val charLevel: Int,
    val enemyLevel: Int,
    val enemyResPct: Double
)

data class DamageResult(
    val nonCrit: Double,
    val crit: Double,
    val average: Double,
    val breakdown: List<Pair<String, String>>
)

/** Multiplicador de nivel (tabla de reacciones transformativas). Interpola entre niveles ancla. */
object LevelMultiplier {
    private val anchors = listOf(
        1 to 17.17, 20 to 80.58, 40 to 207.38, 50 to 323.60, 60 to 492.88,
        70 to 765.64, 80 to 1077.44, 90 to 1446.85, 100 to 1674.80
    )

    fun at(level: Int): Double {
        val l = level.coerceIn(1, 100)
        for (i in 0 until anchors.size - 1) {
            val (l0, v0) = anchors[i]
            val (l1, v1) = anchors[i + 1]
            if (l in l0..l1) return v0 + (v1 - v0) * (l - l0) / (l1 - l0).toDouble()
        }
        return anchors.last().second
    }
}

object DamageCalculator {

    fun resolve(base: BaseValues, sheet: Map<StatType, Double>): ResolvedStats {
        fun g(t: StatType) = sheet[t] ?: 0.0
        return ResolvedStats(
            hp = base.hp * (1 + g(HP_PCT) / 100) + g(HP_FLAT),
            atk = base.atk * (1 + g(ATK_PCT) / 100) + g(ATK_FLAT),
            def = base.def * (1 + g(DEF_PCT) / 100) + g(DEF_FLAT),
            em = g(EM),
            cr = g(CR), cd = g(CD), er = g(ER),
            dmgBonus = g(DMG_BONUS),
            reactionBonus = g(REACTION_BONUS),
            defShred = g(DEF_SHRED),
            resShred = g(RES_SHRED)
        )
    }

    /** (Nivel PJ + 100) / ((Nivel PJ + 100) + (Nivel enemigo + 100) × (1 − reducción DEF)) */
    fun defMultiplier(charLevel: Int, enemyLevel: Int, defReduction: Double): Double {
        val c = charLevel + 100.0
        val e = (enemyLevel + 100.0) * (1 - defReduction.coerceIn(0.0, 0.9))
        return c / (c + e)
    }

    /** RES < 0: 1 − RES/2 ; 0 ≤ RES < 75 %: 1 − RES ; RES ≥ 75 %: 1 / (4·RES + 1) */
    fun resMultiplier(res: Double): Double = when {
        res < 0.0 -> 1 - res / 2
        res < 0.75 -> 1 - res
        else -> 1 / (4 * res + 1)
    }

    private fun scalingValue(s: ResolvedStats, sc: Scaling) = when (sc) {
        Scaling.ATK -> s.atk
        Scaling.HP -> s.hp
        Scaling.DEF -> s.def
        Scaling.EM -> s.em
    }

    fun calculate(i: DamageInput): DamageResult {
        val st = i.stats
        val resFinal = (i.enemyResPct - st.resShred) / 100.0
        val res = resMultiplier(resFinal)
        val lvl = LevelMultiplier.at(i.charLevel)
        val breakdown = mutableListOf<Pair<String, String>>()
        breakdown += "ATQ total" to st.atk.f0()
        breakdown += "Vida total" to st.hp.f0()
        breakdown += "DEF total" to st.def.f0()
        breakdown += "Maestría" to st.em.f0()
        breakdown += "CR / CD" to "${min(st.cr, 100.0).f1()}% / ${st.cd.f1()}%"
        breakdown += "Mult. RES enemiga" to res.f3()

        // --- Reacciones transformativas: no escalan con ATQ/talentos ni crítico ---
        if (i.reaction.kind == ReactionKind.TRANSFORMATIVE) {
            val emBonus = 16 * st.em / (st.em + 2000)
            val dmg = lvl * i.reaction.coef * (1 + emBonus + st.reactionBonus / 100) * res
            breakdown += "Bono EM (transformativa)" to "${(emBonus * 100).f1()}%"
            return DamageResult(dmg, dmg, dmg, breakdown)
        }

        // --- Daño base ---
        var base = i.multiplierPct / 100 * scalingValue(st, i.ability.scaling) +
                i.secondMultiplierPct / 100 * scalingValue(st, i.ability.secondScaling) +
                i.flatAdd

        // Catalizadoras: se suman al daño base (antes del bono de daño)
        if (i.reaction.kind == ReactionKind.CATALYZE) {
            val emBonus = 5 * st.em / (st.em + 1200)
            base += lvl * i.reaction.coef * (1 + emBonus + st.reactionBonus / 100)
            breakdown += "Bono EM (catalizadora)" to "${(emBonus * 100).f1()}%"
        }

        // Amplificadoras: multiplican al final
        var amp = 1.0
        if (i.reaction.kind == ReactionKind.AMPLIFY) {
            val emBonus = 2.78 * st.em / (st.em + 1400)
            amp = i.reaction.coef * (1 + emBonus + st.reactionBonus / 100)
            breakdown += "Mult. amplificadora" to amp.f3()
        }

        val dmgMult = 1 + st.dmgBonus / 100
        val def = defMultiplier(i.charLevel, i.enemyLevel, st.defShred / 100)
        breakdown += "Mult. DEF enemiga" to def.f3()
        breakdown += "Daño base" to base.f0()

        val nonCrit = base * dmgMult * def * res * amp
        val crit = nonCrit * (1 + st.cd / 100)
        val cr = (st.cr / 100).coerceIn(0.0, 1.0)
        val avg = nonCrit * (1 + cr * st.cd / 100)
        return DamageResult(nonCrit, crit, avg, breakdown)
    }
}

/** Reparte N rolls de substats de forma voraz (greedy) maximizando el daño promedio. */
object SubstatOptimizer {
    data class Roll(val stat: StatType, val value: Double) // valor medio por roll (85 % del máx.)

    val options = listOf(
        Roll(ATK_PCT, 4.96), Roll(ATK_FLAT, 16.5), Roll(CR, 3.31), Roll(CD, 6.60),
        Roll(EM, 19.8), Roll(ER, 5.51), Roll(HP_PCT, 4.96), Roll(HP_FLAT, 253.9), Roll(DEF_PCT, 6.20)
    )

    data class Plan(val rolls: Map<StatType, Int>, val extra: Map<StatType, Double>, val average: Double)

    fun optimize(totalRolls: Int, maxPerStat: Int = 10, evaluate: (Map<StatType, Double>) -> Double): Plan {
        val counts = mutableMapOf<StatType, Int>()
        val extra = mutableMapOf<StatType, Double>()
        var current = evaluate(extra)
        repeat(totalRolls) {
            var bestRoll: Roll? = null
            var bestValue = current
            for (r in options) {
                if ((counts[r.stat] ?: 0) >= maxPerStat) continue
                val trial = extra.toMutableMap()
                trial[r.stat] = (trial[r.stat] ?: 0.0) + r.value
                val v = evaluate(trial)
                if (v > bestValue) { bestValue = v; bestRoll = r }
            }
            val r = bestRoll ?: return@repeat
            counts[r.stat] = (counts[r.stat] ?: 0) + 1
            extra[r.stat] = (extra[r.stat] ?: 0.0) + r.value
            current = bestValue
        }
        return Plan(counts, extra, max(current, 0.0))
    }
}

fun Double.f0() = String.format(java.util.Locale.US, "%,.0f", this)
fun Double.f1() = String.format(java.util.Locale.US, "%.1f", this)
fun Double.f3() = String.format(java.util.Locale.US, "%.3f", this)
