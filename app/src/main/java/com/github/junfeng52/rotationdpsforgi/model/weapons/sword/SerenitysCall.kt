package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Silencio profundo */
class SerenitysCall : Weapon(
    iconId = R.drawable.weapon_serenitys_call_icon,
    awakenIconId = R.drawable.weapon_serenitys_call_awaken_icon,
    key = "SerenitysCall", name = "Silbido Melifluo", type = WeaponType.Sword, rarity = 4,
    atkInit = 41.0671f, atkCurve = "GROW_CURVE_ATTACK_204",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.ER, subInit = 13.3333f, subCurve = "GROW_CURVE_CRITICAL_201"
)
