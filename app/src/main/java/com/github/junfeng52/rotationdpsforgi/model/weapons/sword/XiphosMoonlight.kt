package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Susurro del genio */
class XiphosMoonlight : Weapon(
    iconId = R.drawable.weapon_xiphos_moonlight_icon,
    awakenIconId = R.drawable.weapon_xiphos_moonlight_awaken_icon,
    key = "XiphosMoonlight", name = "Luz Lunar de Xifos", type = WeaponType.Sword, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.EM, subInit = 36.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Susurro del genio · Recarga", stat = "ER", values = listOf(0.00036f, 0.00045f, 0.00054f, 0.00063f, 0.00072f), from = "EM")
    )
)
