package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Jade fluctuante */
class SacrificialJade : Weapon(
    iconId = R.drawable.weapon_sacrificial_jade_icon,
    awakenIconId = R.drawable.weapon_sacrificial_jade_awaken_icon,
    key = "SacrificialJade", name = "Jade Sacrificial", type = WeaponType.Catalyst, rarity = 4,
    atkInit = 41.0671f, atkCurve = "GROW_CURVE_ATTACK_204",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.CritRate, subInit = 8.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Jade fluctuante (off Field) · Maestría", stat = "EM", values = listOf(40.0f, 50.0f, 60.0f, 70.0f, 80.0f), defaultOn = false),
        Effect(name = "Jade fluctuante (off Field) · PV%", stat = "HpPer", values = listOf(32.0f, 40.0f, 48.0f, 56.0f, 64.0f), defaultOn = false)
    )
)
