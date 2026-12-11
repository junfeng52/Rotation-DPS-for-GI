package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Entierro helado */
class DragonspineSpear : Weapon(
    iconId = R.drawable.weapon_dragonspine_spear_icon,
    awakenIconId = R.drawable.weapon_dragonspine_spear_awaken_icon,
    key = "DragonspineSpear", name = "Lanza de Espinadragón", type = WeaponType.Polearm, rarity = 4,
    atkInit = 41.0671f, atkCurve = "GROW_CURVE_ATTACK_204",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.PhysicalDMG, subInit = 15.0133f, subCurve = "GROW_CURVE_CRITICAL_201"
)
