package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Pacto del arroyo y el manantial */
class FootprintOfTheRainbow : Weapon(
    iconId = R.drawable.weapon_footprint_of_the_rainbow_icon,
    awakenIconId = R.drawable.weapon_footprint_of_the_rainbow_awaken_icon,
    key = "FootprintOfTheRainbow", name = "Estela Iridiscente", type = WeaponType.Polearm, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.DefPer, subInit = 11.26f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Pacto del arroyo y el manantial (after Skill) · DEF%", stat = "DefPer", values = listOf(16.0f, 20.0f, 24.0f, 28.0f, 32.0f), defaultOn = false)
    )
)
