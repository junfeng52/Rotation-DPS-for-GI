package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Ley de la aniquilación */
class CalamityQueller : Weapon(
    iconId = R.drawable.weapon_calamity_queller_icon,
    awakenIconId = R.drawable.weapon_calamity_queller_awaken_icon,
    key = "CalamityQueller", name = "Pacificadora del Desastre", type = WeaponType.Polearm, rarity = 5,
    atkInit = 49.1377f, atkCurve = "GROW_CURVE_ATTACK_303",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.AtkPer, subInit = 3.6f, subCurve = "GROW_CURVE_CRITICAL_301"
)
