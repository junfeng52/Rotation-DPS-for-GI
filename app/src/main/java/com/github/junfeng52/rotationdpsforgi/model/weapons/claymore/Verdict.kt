package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Promesa de mil albas y crepúsculos */
class Verdict : Weapon(
    iconId = R.drawable.weapon_verdict_icon,
    awakenIconId = R.drawable.weapon_verdict_awaken_icon,
    key = "Verdict", name = "Sentenciadora", type = WeaponType.Claymore, rarity = 5,
    atkInit = 47.537f, atkCurve = "GROW_CURVE_ATTACK_302",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritRate, subInit = 4.8f, subCurve = "GROW_CURVE_CRITICAL_301"
)
