package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Pensamiento floreciente */
class FlameForgedInsight : Weapon(
    iconId = R.drawable.weapon_flame_forged_insight_icon,
    awakenIconId = R.drawable.weapon_flame_forged_insight_awaken_icon,
    key = "FlameForgedInsight", name = "Sabiduría Fraguada", type = WeaponType.Claymore, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.EM, subInit = 36.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Pensamiento floreciente (passive) · Maestría", stat = "EM", values = listOf(60.0f, 75.0f, 90.0f, 105.0f, 120.0f), defaultOn = false)
    )
)
