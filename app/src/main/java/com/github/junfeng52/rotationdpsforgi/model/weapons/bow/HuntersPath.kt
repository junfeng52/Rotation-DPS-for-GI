package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Destino de las bestias */
class HuntersPath : Weapon(
    iconId = R.drawable.weapon_hunters_path_icon,
    awakenIconId = R.drawable.weapon_hunters_path_awaken_icon,
    key = "HuntersPath", name = "Senda de la Cazadora", type = WeaponType.Bow, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritRate, subInit = 9.6f, subCurve = "GROW_CURVE_CRITICAL_301"
)
