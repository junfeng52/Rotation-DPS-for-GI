package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Purificaformas */
class AquaSimulacra : Weapon(
    iconId = R.drawable.weapon_aqua_simulacra_icon,
    awakenIconId = R.drawable.weapon_aqua_simulacra_awaken_icon,
    key = "AquaSimulacra", name = "Aqua Simulacra", type = WeaponType.Bow, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 19.2f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Purificaformas · PV%", stat = "HpPer", values = listOf(16.0f, 20.0f, 24.0f, 28.0f, 32.0f)),
        Effect(name = "Purificaformas (passive) · Daño", stat = "DmgBonus", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f), appliesTo = HitKind.All, defaultOn = false)
    )
)
