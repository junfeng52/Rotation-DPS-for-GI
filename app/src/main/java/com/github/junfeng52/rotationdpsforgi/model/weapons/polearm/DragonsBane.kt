package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Perdición de las llamas y el agua */
class DragonsBane : Weapon(
    iconId = R.drawable.weapon_dragons_bane_icon,
    awakenIconId = R.drawable.weapon_dragons_bane_awaken_icon,
    key = "DragonsBane", name = "Perdición del Dragón", type = WeaponType.Polearm, rarity = 4,
    atkInit = 41.0671f, atkCurve = "GROW_CURVE_ATTACK_204",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.EM, subInit = 48.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Perdición de las llamas y el agua (Bane Of Flame And Water) · Daño", stat = "DmgBonus", values = listOf(20.0f, 24.0f, 28.0f, 32.0f, 36.0f), appliesTo = HitKind.All, defaultOn = false)
    )
)
