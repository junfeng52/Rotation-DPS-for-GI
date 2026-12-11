package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

class DullBlade : Weapon(
    iconId = R.drawable.weapon_dull_blade_icon,
    awakenIconId = R.drawable.weapon_dull_blade_awaken_icon,
    key = "DullBlade", name = "Hoja Desafilada", type = WeaponType.Sword, rarity = 1,
    atkInit = 23.245f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 11.7f, 23.3f, 35.0f, 46.7f)
)
