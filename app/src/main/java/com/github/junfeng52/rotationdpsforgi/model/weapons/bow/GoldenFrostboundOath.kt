package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Saludo del amanecer */
class GoldenFrostboundOath : Weapon(
    iconId = R.drawable.weapon_golden_frostbound_oath_icon,
    awakenIconId = R.drawable.weapon_golden_frostbound_oath_awaken_icon,
    key = "GoldenFrostboundOath", name = "Rama del Juramento Escarchado", type = WeaponType.Bow, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 19.2f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Saludo del amanecer · DEF%", stat = "DefPer", values = listOf(16.0f, 20.0f, 24.0f, 28.0f, 32.0f)),
        Effect(name = "Saludo del amanecer (skill Or Lc) · GeoDMG", stat = "GeoDMG", values = listOf(40.0f, 50.0f, 60.0f, 70.0f, 80.0f), defaultOn = false)
    )
)
