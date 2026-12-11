package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Descenso */
class SwordOfDescension : Weapon(
    iconId = R.drawable.weapon_sword_of_descension_icon,
    awakenIconId = R.drawable.weapon_sword_of_descension_awaken_icon,
    key = "SwordOfDescension", name = "Espada del Descenso", type = WeaponType.Sword, rarity = 4,
    atkInit = 38.7413f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 7.66f, subCurve = "GROW_CURVE_CRITICAL_101"
)
