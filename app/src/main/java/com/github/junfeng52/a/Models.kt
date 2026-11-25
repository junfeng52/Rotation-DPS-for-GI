package com.example.genshincalc

enum class Element(val label: String) {
    PYRO("Pyro"), HYDRO("Hydro"), ANEMO("Anemo"), ELECTRO("Electro"),
    DENDRO("Dendro"), CRYO("Cryo"), GEO("Geo"), PHYSICAL("Físico")
}

enum class Scaling(val label: String) { ATK("ATQ"), HP("Vida"), DEF("DEF"), EM("Maestría") }

/** Todos los porcentajes se guardan como número "humano": 46.6 significa 46.6 %. */
enum class StatType(val label: String, val isPercent: Boolean) {
    HP_FLAT("Vida plana", false),
    HP_PCT("Vida %", true),
    ATK_FLAT("ATQ plano", false),
    ATK_PCT("ATQ %", true),
    DEF_FLAT("DEF plana", false),
    DEF_PCT("DEF %", true),
    EM("Maestría elemental", false),
    CR("Prob. crítica %", true),
    CD("Daño crítico %", true),
    ER("Recarga de energía %", true),
    DMG_BONUS("Bono de daño %", true),
    REACTION_BONUS("Bono de reacción %", true),
    DEF_SHRED("Reducción DEF enemiga %", true),
    RES_SHRED("Reducción RES enemiga %", true)
}

data class Ability(
    val name: String,
    val multiplierPct: Double,
    val scaling: Scaling = Scaling.ATK,
    val element: Element,
    val secondMultiplierPct: Double = 0.0,
    val secondScaling: Scaling = Scaling.EM
)

data class Character(
    val name: String,
    val element: Element,
    val baseHp: Double,
    val baseAtk: Double,
    val baseDef: Double,
    val ascension: Pair<StatType, Double>,
    val abilities: List<Ability>
)

data class Weapon(
    val name: String,
    val baseAtk: Double,
    val sub: Pair<StatType, Double>,
    val passive: List<Pair<StatType, Double>> = emptyList()
)

data class Buff(val label: String, val effects: List<Pair<StatType, Double>>)
