package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Contrapeso de la ley */
class CovenantOfFrostAndSnow : Weapon(
    iconId = R.drawable.weapon_covenant_of_frost_and_snow_icon,
    awakenIconId = R.drawable.weapon_covenant_of_frost_and_snow_awaken_icon,
    key = "CovenantOfFrostAndSnow", name = "Juramento de la Escarcha", type = WeaponType.Bow, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.DefPer, subInit = 11.26f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Contrapeso de la ley (passive) · Maestría", stat = "EM", values = listOf(120.0f, 150.0f, 180.0f, 210.0f, 240.0f), defaultOn = false)
    )
)
