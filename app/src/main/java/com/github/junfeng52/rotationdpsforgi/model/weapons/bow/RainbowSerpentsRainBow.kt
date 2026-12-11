package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Susurros estelares más allá del trono sagrado */
class RainbowSerpentsRainBow : Weapon(
    iconId = R.drawable.weapon_rainbow_serpents_rain_bow_icon,
    awakenIconId = R.drawable.weapon_rainbow_serpents_rain_bow_awaken_icon,
    key = "RainbowSerpentsRainBow", name = "Pluvioarco de la Serpiente Arcoíris", type = WeaponType.Bow, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.ER, subInit = 10.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Susurros estelares más allá del trono sagrado (passive) · ATQ%", stat = "AtkPer", values = listOf(28.0f, 35.0f, 42.0f, 49.0f, 56.0f), defaultOn = false)
    )
)
