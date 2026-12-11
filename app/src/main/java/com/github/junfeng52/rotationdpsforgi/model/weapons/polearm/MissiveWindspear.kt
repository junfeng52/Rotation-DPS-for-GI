package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Viento inalcanzable */
class MissiveWindspear : Weapon(
    iconId = R.drawable.weapon_missive_windspear_icon,
    awakenIconId = R.drawable.weapon_missive_windspear_awaken_icon,
    key = "MissiveWindspear", name = "Alabarda del Viento Epistolar", type = WeaponType.Polearm, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 9.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Viento inalcanzable (passive) · ATQ%", stat = "AtkPer", values = listOf(12.0f, 15.0f, 18.0f, 21.0f, 24.0f), defaultOn = false),
        Effect(name = "Viento inalcanzable (passive) · Maestría", stat = "EM", values = listOf(48.0f, 60.0f, 72.0f, 84.0f, 96.0f), defaultOn = false)
    )
)
