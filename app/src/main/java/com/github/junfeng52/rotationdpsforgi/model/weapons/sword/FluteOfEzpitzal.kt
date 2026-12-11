package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Enigma del espejo y el humo */
class FluteOfEzpitzal : Weapon(
    iconId = R.drawable.weapon_flute_of_ezpitzal_icon,
    awakenIconId = R.drawable.weapon_flute_of_ezpitzal_awaken_icon,
    key = "FluteOfEzpitzal", name = "Flauta de Ezpitzal", type = WeaponType.Sword, rarity = 4,
    atkInit = 41.0671f, atkCurve = "GROW_CURVE_ATTACK_204",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.DefPer, subInit = 15.0133f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Enigma del espejo y el humo (after Skill) · DEF%", stat = "DefPer", values = listOf(16.0f, 20.0f, 24.0f, 28.0f, 32.0f), defaultOn = false)
    )
)
