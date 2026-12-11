package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Majestad dorada */
class TheUnforged : Weapon(
    iconId = R.drawable.weapon_the_unforged_icon,
    awakenIconId = R.drawable.weapon_the_unforged_awaken_icon,
    key = "TheUnforged", name = "Espada de la Desidia", type = WeaponType.Claymore, rarity = 5,
    atkInit = 45.9364f, atkCurve = "GROW_CURVE_ATTACK_301",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.AtkPer, subInit = 10.8f, subCurve = "GROW_CURVE_CRITICAL_301"
)
