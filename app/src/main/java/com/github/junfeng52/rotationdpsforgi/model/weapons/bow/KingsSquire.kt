package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Enseñanzas del Rey del Laberinto */
class KingsSquire : Weapon(
    iconId = R.drawable.weapon_kings_squire_icon,
    awakenIconId = R.drawable.weapon_kings_squire_awaken_icon,
    key = "KingsSquire", name = "Vasalla del Rey", type = WeaponType.Bow, rarity = 4,
    atkInit = 41.0671f, atkCurve = "GROW_CURVE_ATTACK_204",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 12.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Enseñanzas del Rey del Laberinto (passive) · Maestría", stat = "EM", values = listOf(60.0f, 80.0f, 100.0f, 120.0f, 140.0f), defaultOn = false)
    )
)
