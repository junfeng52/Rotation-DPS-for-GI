package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Alba de las mil noches */
class AThousandFloatingDreams : Weapon(
    iconId = R.drawable.weapon_athousand_floating_dreams_icon,
    awakenIconId = R.drawable.weapon_athousand_floating_dreams_awaken_icon,
    key = "AThousandFloatingDreams", name = "Sueños de las Mil Noches", type = WeaponType.Catalyst, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.EM, subInit = 57.6f, subCurve = "GROW_CURVE_CRITICAL_301"
)
