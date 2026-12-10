package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Empuñadura de Túpac */
class AshGravenDrinkingHorn : Weapon(
    key = "AshGravenDrinkingHorn", name = "Cuerno Veteazulado", type = WeaponType.Catalyst, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.HpPer, subInit = 9.0f, subCurve = "GROW_CURVE_CRITICAL_201"
)
