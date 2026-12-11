package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Viaje */
class TravelersHandySword : Weapon(
    iconId = R.drawable.weapon_travelers_handy_sword_icon,
    awakenIconId = R.drawable.weapon_travelers_handy_sword_awaken_icon,
    key = "TravelersHandySword", name = "Espada del Viajero", type = WeaponType.Sword, rarity = 3,
    atkInit = 39.8751f, atkCurve = "GROW_CURVE_ATTACK_102",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.DefPer, subInit = 6.3733f, subCurve = "GROW_CURVE_CRITICAL_101"
)
