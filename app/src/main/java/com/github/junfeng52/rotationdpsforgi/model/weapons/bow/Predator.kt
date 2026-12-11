package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Golpe contundente */
class Predator : Weapon(
    iconId = R.drawable.weapon_predator_icon,
    awakenIconId = R.drawable.weapon_predator_awaken_icon,
    key = "Predator", name = "Depredador", type = WeaponType.Bow, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 9.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Golpe contundente (Press The Advantage) · Daño", stat = "DmgBonus", values = listOf(20.0f, 20.0f, 20.0f, 20.0f, 20.0f), appliesTo = HitKind.Normal, defaultOn = false),
        Effect(name = "Golpe contundente (Press The Advantage) · Daño", stat = "DmgBonus", values = listOf(20.0f, 20.0f, 20.0f, 20.0f, 20.0f), appliesTo = HitKind.Charged, defaultOn = false)
    )
)
