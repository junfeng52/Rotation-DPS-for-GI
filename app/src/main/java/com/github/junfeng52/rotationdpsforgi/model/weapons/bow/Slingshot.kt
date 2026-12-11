package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Tirachinas */
class Slingshot : Weapon(
    iconId = R.drawable.weapon_slingshot_icon,
    awakenIconId = R.drawable.weapon_slingshot_awaken_icon,
    key = "Slingshot", name = "Tirachinas", type = WeaponType.Bow, rarity = 3,
    atkInit = 37.6075f, atkCurve = "GROW_CURVE_ATTACK_104",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.CritRate, subInit = 6.8f, subCurve = "GROW_CURVE_CRITICAL_101"
)
