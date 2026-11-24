package com.github.junfeng52.rotationdpsforgi.dpscalc.domain

enum class Element(val label: String) {
    PYRO("Pyro"), HYDRO("Hydro"), ANEMO("Anemo"), ELECTRO("Electro"),
    DENDRO("Dendro"), CRYO("Cryo"), GEO("Geo"), NONE("Sin elemento")
}

/** Acciones de una rotación. */
enum class Step(val label: String) { E("E"), Q("Q"), N3C("N3C"), N1C("N1C") }

/** Categorías de daño del desglose. */
enum class Category { BURST, SKILL, COORDINATED, NORMAL }

data class Weapon(val name: String, val baseAtk: Int)

data class CategoryNames(val burst: String, val skill: String, val coordinated: String, val normal: String) {
    fun of(c: Category) = when (c) {
        Category.BURST -> burst; Category.SKILL -> skill
        Category.COORDINATED -> coordinated; Category.NORMAL -> normal
    }
}

/** Multiplicadores de talento (en %, talento nivel 10 para el burst). */
data class Multipliers(
    val normals: List<Double>, val charged: Double, val skill: Double,
    val burst: Double, val coordinatedHit: Double, val coordinatedHits: Int
)

data class Rotation(val name: String, val seconds: Double, val steps: List<Step>)

data class CombatStats(
    val atk: Double, val critRate: Double, val critDmg: Double, val elementBonus: Double,
    val talentLevel: Int, val enemyRes: Double, val enemyLevel: Int, val enemyDef: Double
)

data class CharacterProfile(
    val name: String, val element: Element, val role: String, val weapon: Weapon,
    val names: CategoryNames, val mult: Multipliers, val burstSeconds: Int,
    val defaults: CombatStats, val rotations: List<Rotation>
)

data class SkillDamage(val label: String, val damage: Double, val share: Double)

data class DpsResult(
    val dps: Double, val totalDamage: Double, val duration: Double,
    val hits: Int, val breakdown: List<SkillDamage>
)
