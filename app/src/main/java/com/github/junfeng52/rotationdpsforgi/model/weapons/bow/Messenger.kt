package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Mensaje del arquero */
class Messenger : Weapon(
    iconId = R.drawable.weapon_messenger_icon,
    awakenIconId = R.drawable.weapon_messenger_awaken_icon,
    key = "Messenger", name = "Mensajero", type = WeaponType.Bow, rarity = 3,
    atkInit = 39.8751f, atkCurve = "GROW_CURVE_ATTACK_102",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.CritDMG, subInit = 6.8f, subCurve = "GROW_CURVE_CRITICAL_101"
)
