package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Sueño atemporal: Horno eterno */
class EngulfingLightning : Weapon(
    iconId = R.drawable.weapon_engulfing_lightning_icon,
    awakenIconId = R.drawable.weapon_engulfing_lightning_awaken_icon,
    key = "EngulfingLightning", name = "Luz del Segador", type = WeaponType.Polearm, rarity = 5,
    atkInit = 45.9364f, atkCurve = "GROW_CURVE_ATTACK_301",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.ER, subInit = 12.0f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Sueño atemporal: Horno eterno · ATQ%", stat = "AtkPer", values = listOf(0.28f, 0.35f, 0.42f, 0.49f, 0.56f), from = "ER", fromOffset = -1.0f, cap = listOf(0.8f, 0.9f, 1.0f, 1.1f, 1.2f))
    )
)
