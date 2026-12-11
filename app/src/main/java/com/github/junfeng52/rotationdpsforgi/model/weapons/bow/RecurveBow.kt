package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Cosecha */
class RecurveBow : Weapon(
    iconId = R.drawable.weapon_recurve_bow_icon,
    awakenIconId = R.drawable.weapon_recurve_bow_awaken_icon,
    key = "RecurveBow", name = "Arco Recurvo", type = WeaponType.Bow, rarity = 3,
    atkInit = 37.6075f, atkCurve = "GROW_CURVE_ATTACK_104",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.HpPer, subInit = 10.2133f, subCurve = "GROW_CURVE_CRITICAL_101"
)
