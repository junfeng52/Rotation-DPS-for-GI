package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Protector de la rebelión */
class TheBell : Weapon(
    iconId = R.drawable.weapon_the_bell_icon,
    awakenIconId = R.drawable.weapon_the_bell_awaken_icon,
    key = "TheBell", name = "Espada del Tiempo", type = WeaponType.Claymore, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.HpPer, subInit = 9.0f, subCurve = "GROW_CURVE_CRITICAL_201"
)
