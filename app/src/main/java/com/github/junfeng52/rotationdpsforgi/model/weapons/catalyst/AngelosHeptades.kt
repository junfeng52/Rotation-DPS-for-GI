package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Corona del advenimiento final */
class AngelosHeptades : Weapon(
    iconId = R.drawable.weapon_angelos_heptades_icon,
    awakenIconId = R.drawable.weapon_angelos_heptades_awaken_icon,
    key = "AngelosHeptades", name = "Heptadas de los Ángeles", type = WeaponType.Catalyst, rarity = 5,
    atkInit = 49.1377f, atkCurve = "GROW_CURVE_ATTACK_303",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.AtkPer, subInit = 3.6f, subCurve = "GROW_CURVE_CRITICAL_301"
)
