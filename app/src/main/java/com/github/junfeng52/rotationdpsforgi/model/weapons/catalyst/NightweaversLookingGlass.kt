package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Letanía milenaria */
class NightweaversLookingGlass : Weapon(
    iconId = R.drawable.weapon_nightweavers_looking_glass_icon,
    awakenIconId = R.drawable.weapon_nightweavers_looking_glass_awaken_icon,
    key = "NightweaversLookingGlass", name = "Espejo Tejenoches", type = WeaponType.Catalyst, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.EM, subInit = 57.6f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Letanía milenaria (after Hydro Or Dendro) · Maestría", stat = "EM", values = listOf(60.0f, 75.0f, 90.0f, 105.0f, 120.0f), defaultOn = false),
        Effect(name = "Letanía milenaria (after Lunar Bloom) · Maestría", stat = "EM", values = listOf(60.0f, 75.0f, 90.0f, 105.0f, 120.0f), defaultOn = false)
    )
)
