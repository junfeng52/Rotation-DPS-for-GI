package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Espada de los héroes */
class SwordOfNarzissenkreuz : Weapon(
    iconId = R.drawable.weapon_sword_of_narzissenkreuz_awaken_icon,
    key = "SwordOfNarzissenkreuz", name = "Espada Cruz de los Narcisos", type = WeaponType.Sword, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 9.0f, subCurve = "GROW_CURVE_CRITICAL_201"
)
