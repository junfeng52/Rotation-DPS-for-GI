package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Sobrecarga */
class DarkIronSword : Weapon(
    iconId = R.drawable.weapon_dark_iron_sword_icon,
    awakenIconId = R.drawable.weapon_dark_iron_sword_awaken_icon,
    key = "DarkIronSword", name = "Espada de Hierro Oscuro", type = WeaponType.Sword, rarity = 3,
    atkInit = 38.7413f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.EM, subInit = 30.6f, subCurve = "GROW_CURVE_CRITICAL_101",
    effects = listOf(
        Effect(name = "Sobrecarga (Overloaded) · ATQ%", stat = "AtkPer", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 50.0f), defaultOn = false)
    )
)
