package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** El último cantor */
class EtherlightSpindlelute : Weapon(
    key = "EtherlightSpindlelute", name = "Laúd de la Luz Celestial", type = WeaponType.Catalyst, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.ER, subInit = 10.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "El último cantor (cond Passive) · Maestría", stat = "EM", values = listOf(100.0f, 125.0f, 150.0f, 175.0f, 200.0f), defaultOn = false)
    )
)
