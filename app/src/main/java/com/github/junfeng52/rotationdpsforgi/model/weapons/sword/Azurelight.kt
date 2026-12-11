package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Gracia de la montaña blanca */
class Azurelight : Weapon(
    iconId = R.drawable.weapon_azurelight_icon,
    awakenIconId = R.drawable.weapon_azurelight_awaken_icon,
    key = "Azurelight", name = "Fulgor Cerúleo", type = WeaponType.Sword, rarity = 5,
    atkInit = 47.537f, atkCurve = "GROW_CURVE_ATTACK_302",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritRate, subInit = 4.8f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Gracia de la montaña blanca (after Skill) · ATQ%", stat = "AtkPer", values = listOf(24.0f, 30.0f, 36.0f, 42.0f, 48.0f), defaultOn = false),
        Effect(name = "Gracia de la montaña blanca (no Energy, after Skill) · ATQ%", stat = "AtkPer", values = listOf(24.0f, 30.0f, 36.0f, 42.0f, 48.0f), defaultOn = false),
        Effect(name = "Gracia de la montaña blanca (no Energy, after Skill) · Daño crít.", stat = "CritDMG", values = listOf(40.0f, 50.0f, 60.0f, 70.0f, 80.0f), defaultOn = false)
    )
)
