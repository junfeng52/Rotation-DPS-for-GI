package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Resistencia del Halcón del Oeste */
class AquilaFavonia : Weapon(
    iconId = R.drawable.weapon_aquila_favonia_icon,
    awakenIconId = R.drawable.weapon_aquila_favonia_awaken_icon,
    key = "AquilaFavonia", name = "Aquila Favonia", type = WeaponType.Sword, rarity = 5,
    atkInit = 47.537f, atkCurve = "GROW_CURVE_ATTACK_302",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.PhysicalDMG, subInit = 9.0f, subCurve = "GROW_CURVE_CRITICAL_301"
)
