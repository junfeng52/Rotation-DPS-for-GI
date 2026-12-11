package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Cuentos del rey Otogi */
class RedhornStonethresher : Weapon(
    iconId = R.drawable.weapon_redhorn_stonethresher_icon,
    awakenIconId = R.drawable.weapon_redhorn_stonethresher_awaken_icon,
    key = "RedhornStonethresher", name = "Espadón Cornirrojo", type = WeaponType.Claymore, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 19.2f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Cuentos del rey Otogi · DEF%", stat = "DefPer", values = listOf(28.0f, 35.0f, 42.0f, 49.0f, 56.0f))
    )
)
