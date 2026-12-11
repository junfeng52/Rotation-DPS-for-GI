package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Caza de la turquesa */
class FangOfTheMountainKing : Weapon(
    key = "FangOfTheMountainKing", name = "Colmillo del Rey de la Montaña", type = WeaponType.Claymore, rarity = 5,
    atkInit = 49.1377f, atkCurve = "GROW_CURVE_ATTACK_303",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritRate, subInit = 2.4f, subCurve = "GROW_CURVE_CRITICAL_301"
)
