package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

class HuntersBow : Weapon(
    iconId = R.drawable.weapon_hunters_bow_icon,
    awakenIconId = R.drawable.weapon_hunters_bow_awaken_icon,
    key = "HuntersBow", name = "Arco del Cazador", type = WeaponType.Bow, rarity = 1,
    atkInit = 23.245f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 11.7f, 23.3f, 35.0f, 46.7f)
)
