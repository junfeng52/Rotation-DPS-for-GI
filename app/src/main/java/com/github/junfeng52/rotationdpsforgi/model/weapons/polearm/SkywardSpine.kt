package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Colmillo quebrantador */
class SkywardSpine : Weapon(
    key = "SkywardSpine", name = "Púa Celestial", type = WeaponType.Polearm, rarity = 5,
    atkInit = 47.537f, atkCurve = "GROW_CURVE_ATTACK_302",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.ER, subInit = 8.0f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Colmillo quebrantador · Prob. crít.", stat = "CritRate", values = listOf(8.0f, 10.0f, 12.0f, 14.0f, 16.0f))
    )
)
