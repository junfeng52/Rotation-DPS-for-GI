package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Afilado */
class WhiteTassel : Weapon(
    iconId = R.drawable.weapon_white_tassel_icon,
    awakenIconId = R.drawable.weapon_white_tassel_awaken_icon,
    key = "WhiteTassel", name = "Borla Blanca", type = WeaponType.Polearm, rarity = 3,
    atkInit = 38.7413f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.CritRate, subInit = 5.1f, subCurve = "GROW_CURVE_CRITICAL_101",
    effects = listOf(
        Effect(name = "Afilado · Daño", stat = "DmgBonus", values = listOf(24.0f, 30.0f, 36.0f, 42.0f, 48.0f), appliesTo = HitKind.Normal)
    )
)
