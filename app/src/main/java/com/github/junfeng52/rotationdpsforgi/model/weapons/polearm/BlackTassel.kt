package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Antipegajoso */
class BlackTassel : Weapon(
    iconId = R.drawable.weapon_black_tassel_icon,
    awakenIconId = R.drawable.weapon_black_tassel_awaken_icon,
    key = "BlackTassel", name = "Borla Negra", type = WeaponType.Polearm, rarity = 3,
    atkInit = 37.6075f, atkCurve = "GROW_CURVE_ATTACK_104",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.HpPer, subInit = 10.2133f, subCurve = "GROW_CURVE_CRITICAL_101",
    effects = listOf(
        Effect(name = "Antipegajoso (Press The Advantage) · Daño", stat = "DmgBonus", values = listOf(40.0f, 50.0f, 60.0f, 70.0f, 80.0f), appliesTo = HitKind.All, defaultOn = false)
    )
)
