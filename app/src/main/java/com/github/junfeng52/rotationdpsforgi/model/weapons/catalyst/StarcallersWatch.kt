package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Ofrenda para el viento y el sol */
class StarcallersWatch : Weapon(
    iconId = R.drawable.weapon_starcallers_watch_icon,
    awakenIconId = R.drawable.weapon_starcallers_watch_awaken_icon,
    key = "StarcallersWatch", name = "Vigía de las Estrellas", type = WeaponType.Catalyst, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.EM, subInit = 57.6f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Ofrenda para el viento y el sol · Maestría", stat = "EM", values = listOf(100.0f, 125.0f, 150.0f, 175.0f, 200.0f))
    )
)
