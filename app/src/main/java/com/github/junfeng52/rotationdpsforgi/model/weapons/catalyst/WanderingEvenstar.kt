package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Estrella de la selva */
class WanderingEvenstar : Weapon(
    iconId = R.drawable.weapon_wandering_evenstar_icon,
    awakenIconId = R.drawable.weapon_wandering_evenstar_awaken_icon,
    key = "WanderingEvenstar", name = "Estrella Errabunda", type = WeaponType.Catalyst, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.EM, subInit = 36.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Estrella de la selva · ATQ", stat = "Atk", values = listOf(0.24f, 0.3f, 0.36f, 0.42f, 0.48f), from = "EM")
    )
)
