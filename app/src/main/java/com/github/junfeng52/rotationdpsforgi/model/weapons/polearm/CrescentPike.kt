package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Aguja de infusión */
class CrescentPike : Weapon(
    iconId = R.drawable.weapon_crescent_pike_icon,
    awakenIconId = R.drawable.weapon_crescent_pike_awaken_icon,
    key = "CrescentPike", name = "Pica Luna Creciente", type = WeaponType.Polearm, rarity = 4,
    atkInit = 43.7349f, atkCurve = "GROW_CURVE_ATTACK_202",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.PhysicalDMG, subInit = 7.5067f, subCurve = "GROW_CURVE_CRITICAL_201"
)
