package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Justicia */
class TheBlackSword : Weapon(
    iconId = R.drawable.weapon_the_black_sword_icon,
    awakenIconId = R.drawable.weapon_the_black_sword_awaken_icon,
    key = "TheBlackSword", name = "Espada Negra", type = WeaponType.Sword, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.CritRate, subInit = 6.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Justicia · Daño", stat = "DmgBonus", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f), appliesTo = HitKind.Normal),
        Effect(name = "Justicia · Daño", stat = "DmgBonus", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f), appliesTo = HitKind.Charged)
    )
)
