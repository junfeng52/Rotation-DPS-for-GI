package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Serenidad */
class SacrificialBow : Weapon(
    iconId = R.drawable.weapon_sacrificial_bow_icon,
    awakenIconId = R.drawable.weapon_sacrificial_bow_awaken_icon,
    key = "SacrificialBow", name = "Arco del Sacrificio", type = WeaponType.Bow, rarity = 4,
    atkInit = 43.7349f, atkCurve = "GROW_CURVE_ATTACK_202",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.ER, subInit = 6.6667f, subCurve = "GROW_CURVE_CRITICAL_201"
)
