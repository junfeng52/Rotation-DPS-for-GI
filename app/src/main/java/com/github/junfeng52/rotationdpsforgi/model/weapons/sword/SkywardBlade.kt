package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Colmillo perforacielos */
class SkywardBlade : Weapon(
    iconId = R.drawable.weapon_skyward_blade_icon,
    awakenIconId = R.drawable.weapon_skyward_blade_awaken_icon,
    key = "SkywardBlade", name = "Hoja Afilada Celestial", type = WeaponType.Sword, rarity = 5,
    atkInit = 45.9364f, atkCurve = "GROW_CURVE_ATTACK_301",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.ER, subInit = 12.0f, subCurve = "GROW_CURVE_CRITICAL_301"
)
