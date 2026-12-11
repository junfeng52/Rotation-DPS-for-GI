package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Eco del juramento */
class EchoesOfTheHeart : Weapon(
    iconId = R.drawable.weapon_echoes_of_the_heart_icon,
    awakenIconId = R.drawable.weapon_echoes_of_the_heart_awaken_icon,
    key = "EchoesOfTheHeart", name = "Eco del Corazón", type = WeaponType.Catalyst, rarity = 4,
    atkInit = 43.7349f, atkCurve = "GROW_CURVE_ATTACK_202",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 6.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Eco del juramento (react) · Maestría", stat = "EM", values = listOf(60.0f, 75.0f, 90.0f, 105.0f, 120.0f), defaultOn = false)
    )
)
