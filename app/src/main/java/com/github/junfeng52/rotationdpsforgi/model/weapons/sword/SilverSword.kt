package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

class SilverSword : Weapon(
    iconId = R.drawable.weapon_silver_sword_icon,
    awakenIconId = R.drawable.weapon_silver_sword_awaken_icon,
    key = "SilverSword", name = "Espada Plateada", type = WeaponType.Sword, rarity = 2,
    atkInit = 32.93f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 11.7f, 23.3f, 35.0f, 46.7f)
)
