package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Amuleto de jade */
class JadefallsSplendor : Weapon(
    key = "JadefallsSplendor", name = "Centelleo Jadecaído", type = WeaponType.Catalyst, rarity = 5,
    atkInit = 45.9364f, atkCurve = "GROW_CURVE_ATTACK_301",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.HpPer, subInit = 10.8f, subCurve = "GROW_CURVE_CRITICAL_301"
)
