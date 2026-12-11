package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Cosecha */
class WhiteIronGreatsword : Weapon(
    iconId = R.drawable.weapon_white_iron_greatsword_icon,
    awakenIconId = R.drawable.weapon_white_iron_greatsword_awaken_icon,
    key = "WhiteIronGreatsword", name = "Espada de Hierro Blanco", type = WeaponType.Claymore, rarity = 3,
    atkInit = 38.7413f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.DefPer, subInit = 9.56f, subCurve = "GROW_CURVE_CRITICAL_101"
)
