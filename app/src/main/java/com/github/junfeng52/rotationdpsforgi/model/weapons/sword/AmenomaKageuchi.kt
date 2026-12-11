package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Legado Iwakura */
class AmenomaKageuchi : Weapon(
    iconId = R.drawable.weapon_amenoma_kageuchi_icon,
    awakenIconId = R.drawable.weapon_amenoma_kageuchi_awaken_icon,
    key = "AmenomaKageuchi", name = "Espada Amenoma Gemela", type = WeaponType.Sword, rarity = 4,
    atkInit = 41.0671f, atkCurve = "GROW_CURVE_ATTACK_204",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 12.0f, subCurve = "GROW_CURVE_CRITICAL_201"
)
