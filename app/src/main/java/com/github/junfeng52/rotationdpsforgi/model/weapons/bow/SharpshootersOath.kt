package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Precisión */
class SharpshootersOath : Weapon(
    iconId = R.drawable.weapon_sharpshooters_oath_icon,
    awakenIconId = R.drawable.weapon_sharpshooters_oath_awaken_icon,
    key = "SharpshootersOath", name = "Juramento del Arquero", type = WeaponType.Bow, rarity = 3,
    atkInit = 38.7413f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.CritDMG, subInit = 10.2f, subCurve = "GROW_CURVE_CRITICAL_101"
)
