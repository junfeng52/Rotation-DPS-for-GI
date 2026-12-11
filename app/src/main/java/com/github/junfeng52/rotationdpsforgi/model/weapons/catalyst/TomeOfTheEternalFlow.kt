package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Oleada sempiterna */
class TomeOfTheEternalFlow : Weapon(
    iconId = R.drawable.weapon_tome_of_the_eternal_flow_icon,
    awakenIconId = R.drawable.weapon_tome_of_the_eternal_flow_awaken_icon,
    key = "TomeOfTheEternalFlow", name = "Escrituras del Fluir Sempiterno", type = WeaponType.Catalyst, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 19.2f, subCurve = "GROW_CURVE_CRITICAL_301"
)
