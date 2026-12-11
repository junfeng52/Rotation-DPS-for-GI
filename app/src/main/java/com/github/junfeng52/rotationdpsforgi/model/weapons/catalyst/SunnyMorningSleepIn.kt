package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Balneario, halcón, Narukami */
class SunnyMorningSleepIn : Weapon(
    iconId = R.drawable.weapon_sunny_morning_sleep_in_icon,
    awakenIconId = R.drawable.weapon_sunny_morning_sleep_in_awaken_icon,
    key = "SunnyMorningSleepIn", name = "Hibernación Matutina de Año Nuevo", type = WeaponType.Catalyst, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.EM, subInit = 57.6f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Balneario, halcón, Narukami (swirl) · Maestría", stat = "EM", values = listOf(120.0f, 150.0f, 180.0f, 210.0f, 240.0f), defaultOn = false),
        Effect(name = "Balneario, halcón, Narukami (after Skill) · Maestría", stat = "EM", values = listOf(96.0f, 120.0f, 144.0f, 168.0f, 192.0f), defaultOn = false),
        Effect(name = "Balneario, halcón, Narukami (after Burst) · Maestría", stat = "EM", values = listOf(32.0f, 40.0f, 48.0f, 56.0f, 64.0f), defaultOn = false)
    )
)
