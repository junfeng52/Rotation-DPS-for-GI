package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Código vientoflorido */
class MailedFlower : Weapon(
    iconId = R.drawable.weapon_mailed_flower_icon,
    awakenIconId = R.drawable.weapon_mailed_flower_awaken_icon,
    key = "MailedFlower", name = "Fierro Floriorlado", type = WeaponType.Claymore, rarity = 4,
    atkInit = 43.7349f, atkCurve = "GROW_CURVE_ATTACK_202",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.EM, subInit = 24.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Código vientoflorido (passive) · ATQ%", stat = "AtkPer", values = listOf(12.0f, 15.0f, 18.0f, 21.0f, 24.0f), defaultOn = false),
        Effect(name = "Código vientoflorido (passive) · Maestría", stat = "EM", values = listOf(48.0f, 60.0f, 72.0f, 84.0f, 96.0f), defaultOn = false)
    )
)
