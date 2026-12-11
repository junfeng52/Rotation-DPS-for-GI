package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Esencia de la falsedad */
class ReliquaryOfTruth : Weapon(
    iconId = R.drawable.weapon_reliquary_of_truth_icon,
    awakenIconId = R.drawable.weapon_reliquary_of_truth_awaken_icon,
    key = "ReliquaryOfTruth", name = "Relicario de la Verdad", type = WeaponType.Catalyst, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 19.2f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Esencia de la falsedad · Prob. crít.", stat = "CritRate", values = listOf(8.0f, 10.0f, 12.0f, 14.0f, 16.0f))
    )
)
