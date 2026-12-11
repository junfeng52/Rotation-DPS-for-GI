package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Aro lunar */
class AstralVulturesCrimsonPlumage : Weapon(
    iconId = R.drawable.weapon_astral_vultures_crimson_plumage_icon,
    awakenIconId = R.drawable.weapon_astral_vultures_crimson_plumage_awaken_icon,
    key = "AstralVulturesCrimsonPlumage", name = "Pluma Carmesí Buitreastral", type = WeaponType.Bow, rarity = 5,
    atkInit = 45.9364f, atkCurve = "GROW_CURVE_ATTACK_301",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 14.4f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Aro lunar (passive) · ATQ%", stat = "AtkPer", values = listOf(24.0f, 30.0f, 36.0f, 42.0f, 48.0f), defaultOn = false)
    )
)
