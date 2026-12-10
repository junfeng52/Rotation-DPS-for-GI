package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

class WasterGreatsword : Weapon(
    key = "WasterGreatsword", name = "Gran Espada del Guerrero", type = WeaponType.Claymore, rarity = 1,
    atkInit = 23.245f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 11.7f, 23.3f, 35.0f, 46.7f)
)
