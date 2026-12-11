package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Corona purificahielo */
class FracturedHalo : Weapon(
    iconId = R.drawable.weapon_fractured_halo_icon,
    awakenIconId = R.drawable.weapon_fractured_halo_awaken_icon,
    key = "FracturedHalo", name = "Halo Fracturado", type = WeaponType.Polearm, rarity = 5,
    atkInit = 45.9364f, atkCurve = "GROW_CURVE_ATTACK_301",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 14.4f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Corona purificahielo (after Skill Burst) · ATQ%", stat = "AtkPer", values = listOf(24.0f, 30.0f, 36.0f, 42.0f, 48.0f), defaultOn = false)
    )
)
