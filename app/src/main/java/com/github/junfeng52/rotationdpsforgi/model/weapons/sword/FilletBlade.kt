package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Determinación */
class FilletBlade : Weapon(
    iconId = R.drawable.weapon_fillet_blade_icon,
    awakenIconId = R.drawable.weapon_fillet_blade_awaken_icon,
    key = "FilletBlade", name = "Hoja de Filetear", type = WeaponType.Sword, rarity = 3,
    atkInit = 38.7413f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.AtkPer, subInit = 7.66f, subCurve = "GROW_CURVE_CRITICAL_101"
)
