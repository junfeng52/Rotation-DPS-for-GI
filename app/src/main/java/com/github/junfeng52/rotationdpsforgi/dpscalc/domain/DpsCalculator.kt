package com.github.junfeng52.rotationdpsforgi.dpscalc.domain

import kotlin.math.max
import kotlin.math.min

/** Estimación teórica promedio: sin reacciones ni buffs externos. */
object DpsCalculator {

    fun defenseMultiplier(charLevel: Int, enemyDef: Double): Double {
        val own = 5.0 * charLevel + 500.0
        return own / (own + max(enemyDef, 0.0))
    }

    fun resistanceMultiplier(resPercent: Double): Double {
        val r = resPercent / 100.0
        return when {
            r < 0 -> 1 - r / 2
            r < 0.75 -> 1 - r
            else -> 1 / (4 * r + 1)
        }
    }

    fun calculate(c: CharacterProfile, s: CombatStats, rotation: Rotation, charLevel: Int): DpsResult {
        val crit = 1 + min(max(s.critRate, 0.0), 100.0) / 100 * s.critDmg / 100
        val base = s.atk * crit * (1 + s.elementBonus / 100) *
            defenseMultiplier(charLevel, s.enemyDef) * resistanceMultiplier(s.enemyRes)
        val talentScale = 0.6 + 0.04 * s.talentLevel // el burst escala con el nivel de talento

        val totals = Category.values().associateWith { 0.0 }.toMutableMap()
        var hits = 0
        fun hit(cat: Category, mult: Double) { totals[cat] = totals.getValue(cat) + base * mult / 100; hits++ }

        val m = c.mult
        rotation.steps.forEach { step ->
            when (step) {
                Step.E -> {
                    hit(Category.SKILL, m.skill)
                    repeat(m.coordinatedHits) { hit(Category.COORDINATED, m.coordinatedHit) }
                }
                Step.Q -> hit(Category.BURST, m.burst * talentScale)
                Step.N3C -> { m.normals.take(3).forEach { hit(Category.NORMAL, it) }; hit(Category.NORMAL, m.charged) }
                Step.N1C -> { hit(Category.NORMAL, m.normals.first()); hit(Category.NORMAL, m.charged) }
            }
        }
        val total = totals.values.sum()
        val breakdown = totals.filter { it.value > 0 }
            .map {
                SkillDamage(
                    c.names.of(it.key),
                    it.value,
                    if (total > 0) it.value / total else 0.0
                )
            }
            .sortedByDescending { it.damage }
        return DpsResult(total / rotation.seconds, total, rotation.seconds, hits, breakdown)
    }
}
