package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Saloma de los barqueros */
class PortablePowerSaw : Weapon(
    iconId = R.drawable.weapon_portable_power_saw_icon,
    awakenIconId = R.drawable.weapon_portable_power_saw_awaken_icon,
    key = "PortablePowerSaw", name = "Motosierra Transportable", type = WeaponType.Claymore, rarity = 4,
    atkInit = 41.0671f, atkCurve = "GROW_CURVE_ATTACK_204",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.HpPer, subInit = 12.0f, subCurve = "GROW_CURVE_CRITICAL_201"
)
