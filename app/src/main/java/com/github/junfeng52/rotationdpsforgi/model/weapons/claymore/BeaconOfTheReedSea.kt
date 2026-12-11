package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Vigía del mar de arena */
class BeaconOfTheReedSea : Weapon(
    iconId = R.drawable.weapon_beacon_of_the_reed_sea_icon,
    awakenIconId = R.drawable.weapon_beacon_of_the_reed_sea_awaken_icon,
    key = "BeaconOfTheReedSea", name = "Emblema del Mar de Juncos", type = WeaponType.Claymore, rarity = 5,
    atkInit = 45.9364f, atkCurve = "GROW_CURVE_ATTACK_301",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritRate, subInit = 7.2f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Vigía del mar de arena (after Skill) · ATQ%", stat = "AtkPer", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f), defaultOn = false),
        Effect(name = "Vigía del mar de arena (after Dmg) · ATQ%", stat = "AtkPer", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f), defaultOn = false),
        Effect(name = "Vigía del mar de arena (no Shield) · PV%", stat = "HpPer", values = listOf(32.0f, 40.0f, 48.0f, 56.0f, 64.0f), defaultOn = false)
    )
)
