package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Corazón inmaculado */
class CinnabarSpindle : Weapon(
    iconId = R.drawable.weapon_cinnabar_spindle_icon,
    awakenIconId = R.drawable.weapon_cinnabar_spindle_awaken_icon,
    key = "CinnabarSpindle", name = "Huso de Cinabrio", type = WeaponType.Sword, rarity = 4,
    atkInit = 41.0671f, atkCurve = "GROW_CURVE_ATTACK_204",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.DefPer, subInit = 15.0133f, subCurve = "GROW_CURVE_CRITICAL_201"
)
