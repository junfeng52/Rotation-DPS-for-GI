package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Sueños nocturnos */
class DawningFrost : Weapon(
    iconId = R.drawable.weapon_dawning_frost_icon,
    awakenIconId = R.drawable.weapon_dawning_frost_awaken_icon,
    key = "DawningFrost", name = "Escarcha del Albor", type = WeaponType.Catalyst, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.CritDMG, subInit = 12.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Sueños nocturnos (charged Hit) · Maestría", stat = "EM", values = listOf(72.0f, 90.0f, 108.0f, 126.0f, 144.0f), defaultOn = false),
        Effect(name = "Sueños nocturnos (skill Hit) · Maestría", stat = "EM", values = listOf(48.0f, 60.0f, 72.0f, 84.0f, 96.0f), defaultOn = false)
    )
)
