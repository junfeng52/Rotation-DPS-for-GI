package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Olas albugíneas */
class TidalShadow : Weapon(
    iconId = R.drawable.weapon_tidal_shadow_icon,
    awakenIconId = R.drawable.weapon_tidal_shadow_awaken_icon,
    key = "TidalShadow", name = "Sombra de la Marea", type = WeaponType.Claymore, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 9.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Olas albugíneas (after Heal) · ATQ%", stat = "AtkPer", values = listOf(24.0f, 30.0f, 36.0f, 42.0f, 48.0f), defaultOn = false)
    )
)
