package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Legado */
class ThrillingTalesOfDragonSlayers : Weapon(
    iconId = R.drawable.weapon_thrilling_tales_of_dragon_slayers_icon,
    awakenIconId = R.drawable.weapon_thrilling_tales_of_dragon_slayers_awaken_icon,
    key = "ThrillingTalesOfDragonSlayers", name = "Cuentos de Cazadores de Dragones", type = WeaponType.Catalyst, rarity = 3,
    atkInit = 38.7413f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.HpPer, subInit = 7.66f, subCurve = "GROW_CURVE_CRITICAL_101"
)
