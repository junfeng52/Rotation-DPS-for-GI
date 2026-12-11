package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Alba y ocaso en el lago */
class SplendorOfTranquilWaters : Weapon(
    iconId = R.drawable.weapon_splendor_of_tranquil_waters_icon,
    awakenIconId = R.drawable.weapon_splendor_of_tranquil_waters_awaken_icon,
    key = "SplendorOfTranquilWaters", name = "Fulgor de las Aguas Calmas", type = WeaponType.Sword, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 19.2f, subCurve = "GROW_CURVE_CRITICAL_301"
)
