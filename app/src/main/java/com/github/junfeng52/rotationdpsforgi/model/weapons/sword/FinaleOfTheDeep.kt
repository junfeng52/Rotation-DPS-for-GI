package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Sublime final */
class FinaleOfTheDeep : Weapon(
    iconId = R.drawable.weapon_finale_of_the_deep_icon,
    awakenIconId = R.drawable.weapon_finale_of_the_deep_awaken_icon,
    key = "FinaleOfTheDeep", name = "Réquiem Abisal", type = WeaponType.Sword, rarity = 4,
    atkInit = 43.7349f, atkCurve = "GROW_CURVE_ATTACK_202",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 6.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Sublime final (after Skill) · ATQ%", stat = "AtkPer", values = listOf(12.0f, 15.0f, 18.0f, 21.0f, 24.0f), defaultOn = false)
    )
)
