package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Bendición infinita */
class LostPrayerToTheSacredWinds : Weapon(
    iconId = R.drawable.weapon_lost_prayer_to_the_sacred_winds_icon,
    awakenIconId = R.drawable.weapon_lost_prayer_to_the_sacred_winds_awaken_icon,
    key = "LostPrayerToTheSacredWinds", name = "Oración Perdida a los Vientos Sagrados", type = WeaponType.Catalyst, rarity = 5,
    atkInit = 45.9364f, atkCurve = "GROW_CURVE_ATTACK_301",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritRate, subInit = 7.2f, subCurve = "GROW_CURVE_CRITICAL_301"
)
