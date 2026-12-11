package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Rondó del letargo */
class HymnOfTheMaelstrom : Weapon(
    iconId = R.drawable.weapon_hymn_of_the_maelstrom_icon,
    awakenIconId = R.drawable.weapon_hymn_of_the_maelstrom_awaken_icon,
    key = "HymnOfTheMaelstrom", name = "Himno del Vórtice", type = WeaponType.Catalyst, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.HpPer, subInit = 14.4f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Rondó del letargo · Curación", stat = "HealingBonus", values = listOf(4.0f, 5.0f, 6.0f, 7.0f, 8.0f))
    )
)
