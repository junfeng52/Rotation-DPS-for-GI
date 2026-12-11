package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Filo de infusión */
class Whiteblind : Weapon(
    iconId = R.drawable.weapon_whiteblind_icon,
    awakenIconId = R.drawable.weapon_whiteblind_awaken_icon,
    key = "Whiteblind", name = "Sombra Blanca", type = WeaponType.Claymore, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.DefPer, subInit = 11.26f, subCurve = "GROW_CURVE_CRITICAL_201"
)
