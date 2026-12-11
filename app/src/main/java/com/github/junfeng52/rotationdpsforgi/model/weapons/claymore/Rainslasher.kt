package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Perdición de la tormenta y la marea */
class Rainslasher : Weapon(
    iconId = R.drawable.weapon_rainslasher_icon,
    awakenIconId = R.drawable.weapon_rainslasher_awaken_icon,
    key = "Rainslasher", name = "Segadora de la Lluvia", type = WeaponType.Claymore, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.EM, subInit = 36.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Perdición de la tormenta y la marea (Bane Of Storm And Tide) · Daño", stat = "DmgBonus", values = listOf(20.0f, 24.0f, 28.0f, 32.0f, 36.0f), appliesTo = HitKind.All, defaultOn = false)
    )
)
