package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Resentimiento inmaculado */
class SacrificersStaff : Weapon(
    iconId = R.drawable.weapon_sacrificers_staff_icon,
    awakenIconId = R.drawable.weapon_sacrificers_staff_awaken_icon,
    key = "SacrificersStaff", name = "Báculo Rutilante de la Sacerdotisa", type = WeaponType.Polearm, rarity = 4,
    atkInit = 45.0687f, atkCurve = "GROW_CURVE_ATTACK_203",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.CritRate, subInit = 2.0f, subCurve = "GROW_CURVE_CRITICAL_201"
)
