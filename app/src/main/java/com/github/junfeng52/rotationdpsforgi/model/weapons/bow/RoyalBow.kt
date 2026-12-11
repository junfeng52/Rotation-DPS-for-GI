package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Concentración */
class RoyalBow : Weapon(
    iconId = R.drawable.weapon_royal_bow_icon,
    awakenIconId = R.drawable.weapon_royal_bow_awaken_icon,
    key = "RoyalBow", name = "Arco Real", type = WeaponType.Bow, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 9.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Concentración (Focus) · Prob. crít.", stat = "CritRate", values = listOf(40.0f, 50.0f, 60.0f, 70.0f, 80.0f), defaultOn = false)
    )
)
