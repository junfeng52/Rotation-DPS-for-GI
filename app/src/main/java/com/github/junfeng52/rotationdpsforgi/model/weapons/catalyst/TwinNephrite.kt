package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Táctica de asalto */
class TwinNephrite : Weapon(
    iconId = R.drawable.weapon_twin_nephrite_icon,
    awakenIconId = R.drawable.weapon_twin_nephrite_awaken_icon,
    key = "TwinNephrite", name = "Nefrita Gemela", type = WeaponType.Catalyst, rarity = 3,
    atkInit = 39.8751f, atkCurve = "GROW_CURVE_ATTACK_102",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.CritRate, subInit = 3.4f, subCurve = "GROW_CURVE_CRITICAL_101",
    effects = listOf(
        Effect(name = "Táctica de asalto (Guerilla Tactics) · ATQ%", stat = "AtkPer", values = listOf(12.0f, 14.0f, 16.0f, 18.0f, 20.0f), defaultOn = false)
    )
)
