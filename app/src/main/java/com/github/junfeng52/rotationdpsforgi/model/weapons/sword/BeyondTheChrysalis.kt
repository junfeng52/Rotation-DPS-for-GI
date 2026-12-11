package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Danza rompecrisálidas */
class BeyondTheChrysalis : Weapon(
    iconId = R.drawable.weapon_beyond_the_chrysalis_icon,
    awakenIconId = R.drawable.weapon_beyond_the_chrysalis_awaken_icon,
    key = "BeyondTheChrysalis", name = "Allende la Crisálida", type = WeaponType.Sword, rarity = 5,
    atkInit = 47.537f, atkCurve = "GROW_CURVE_ATTACK_302",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 9.6f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Danza rompecrisálidas (devotion) · Daño crít.", stat = "CritDMG", values = listOf(56.0f, 72.0f, 88.0f, 104.0f, 120.0f), defaultOn = false)
    )
)
