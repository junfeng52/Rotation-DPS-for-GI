package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Día y noche olvidados */
class ClashOfKings : Weapon(
    iconId = R.drawable.weapon_clash_of_kings_icon,
    awakenIconId = R.drawable.weapon_clash_of_kings_awaken_icon,
    key = "ClashOfKings", name = "Choque de Reyes", type = WeaponType.Catalyst, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.CritRate, subInit = 6.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Día y noche olvidados (skill) · ATQ%", stat = "AtkPer", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f), defaultOn = false),
        Effect(name = "Día y noche olvidados (skill) · Maestría", stat = "EM", values = listOf(100.0f, 125.0f, 150.0f, 175.0f, 200.0f), defaultOn = false)
    )
)
