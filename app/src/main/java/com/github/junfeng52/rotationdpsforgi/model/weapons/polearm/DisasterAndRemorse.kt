package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Golpe de la calamidad */
class DisasterAndRemorse : Weapon(
    iconId = R.drawable.weapon_disaster_and_remorse_icon,
    awakenIconId = R.drawable.weapon_disaster_and_remorse_awaken_icon,
    key = "DisasterAndRemorse", name = "Desastre y Arrepentimiento", type = WeaponType.Polearm, rarity = 5,
    atkInit = 47.537f, atkCurve = "GROW_CURVE_ATTACK_302",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritRate, subInit = 4.8f, subCurve = "GROW_CURVE_CRITICAL_301"
)
