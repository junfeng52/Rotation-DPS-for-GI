package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Amanecer del crepúsculo */
class AThousandBlazingSuns : Weapon(
    iconId = R.drawable.weapon_athousand_blazing_suns_icon,
    awakenIconId = R.drawable.weapon_athousand_blazing_suns_awaken_icon,
    key = "AThousandBlazingSuns", name = "Mil Soles Abrasadores", type = WeaponType.Claymore, rarity = 5,
    atkInit = 49.1377f, atkCurve = "GROW_CURVE_ATTACK_303",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritRate, subInit = 2.4f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Amanecer del crepúsculo (passive) · Daño crít.", stat = "CritDMG", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f), defaultOn = false),
        Effect(name = "Amanecer del crepúsculo (nightsoul, passive) · Daño crít.", stat = "CritDMG", values = listOf(15.0f, 18.75f, 22.5f, 26.25f, 30.0f), defaultOn = false),
        Effect(name = "Amanecer del crepúsculo (passive) · ATQ%", stat = "AtkPer", values = listOf(28.0f, 35.0f, 42.0f, 49.0f, 56.0f), defaultOn = false),
        Effect(name = "Amanecer del crepúsculo (nightsoul, passive) · ATQ%", stat = "AtkPer", values = listOf(21.0f, 26.25f, 31.5f, 36.75f, 42.0f), defaultOn = false)
    )
)
