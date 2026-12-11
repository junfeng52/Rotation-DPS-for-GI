package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Eco de la tierra de la fertilidad */
class RingOfYaxche : Weapon(
    iconId = R.drawable.weapon_ring_of_yaxche_icon,
    awakenIconId = R.drawable.weapon_ring_of_yaxche_awaken_icon,
    key = "RingOfYaxche", name = "Anillo del Yaxché", type = WeaponType.Catalyst, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.HpPer, subInit = 9.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Eco de la tierra de la fertilidad (after Skill) · Daño", stat = "DmgBonus", values = listOf(6e-06f, 7e-06f, 8e-06f, 9e-06f, 1e-05f), appliesTo = HitKind.Normal, defaultOn = false, from = "Hp", cap = listOf(0.16f, 0.2f, 0.24f, 0.28f, 0.32f))
    )
)
