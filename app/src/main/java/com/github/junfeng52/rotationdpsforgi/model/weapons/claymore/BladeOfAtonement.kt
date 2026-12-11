package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Redención del pecado */
class BladeOfAtonement : Weapon(
    iconId = R.drawable.weapon_blade_of_atonement_icon,
    awakenIconId = R.drawable.weapon_blade_of_atonement_awaken_icon,
    key = "BladeOfAtonement", name = "Tajo Redentor", type = WeaponType.Claymore, rarity = 4,
    atkInit = 43.7349f, atkCurve = "GROW_CURVE_ATTACK_202",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 6.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Redención del pecado (react) · Maestría", stat = "EM", values = listOf(64.0f, 80.0f, 96.0f, 112.0f, 128.0f), defaultOn = false),
        Effect(name = "Redención del pecado (react) · ATQ%", stat = "AtkPer", values = listOf(16.0f, 20.0f, 24.0f, 28.0f, 32.0f), defaultOn = false)
    )
)
