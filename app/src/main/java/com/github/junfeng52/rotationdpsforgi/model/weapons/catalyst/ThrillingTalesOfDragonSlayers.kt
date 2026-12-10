package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Legado */
class ThrillingTalesOfDragonSlayers : Weapon(
    key = "ThrillingTalesOfDragonSlayers", name = "Cuentos de Cazadores de Dragones", type = WeaponType.Catalyst, rarity = 3,
    atkInit = 38.7413f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.HpPer, subInit = 7.66f, subCurve = "GROW_CURVE_CRITICAL_101"
)
