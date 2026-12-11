package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Canción de despedida */
class ElegyForTheEnd : Weapon(
    iconId = R.drawable.weapon_elegy_for_the_end_icon,
    awakenIconId = R.drawable.weapon_elegy_for_the_end_awaken_icon,
    key = "ElegyForTheEnd", name = "Elegía del Fin", type = WeaponType.Bow, rarity = 5,
    atkInit = 45.9364f, atkCurve = "GROW_CURVE_ATTACK_301",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.ER, subInit = 12.0f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Canción de despedida · Maestría", stat = "EM", values = listOf(60.0f, 75.0f, 90.0f, 105.0f, 120.0f))
    )
)
