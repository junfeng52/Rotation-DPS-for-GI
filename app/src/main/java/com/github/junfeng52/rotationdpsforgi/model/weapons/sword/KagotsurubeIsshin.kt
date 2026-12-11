package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Claridad de la técnica Isshin */
class KagotsurubeIsshin : Weapon(
    iconId = R.drawable.weapon_kagotsurube_isshin_icon,
    awakenIconId = R.drawable.weapon_kagotsurube_isshin_awaken_icon,
    key = "KagotsurubeIsshin", name = "Kagotsurube Isshin", type = WeaponType.Sword, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 9.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Claridad de la técnica Isshin (passive) · ATQ%", stat = "AtkPer", values = listOf(15.0f, 15.0f, 15.0f, 15.0f, 15.0f), defaultOn = false)
    )
)
