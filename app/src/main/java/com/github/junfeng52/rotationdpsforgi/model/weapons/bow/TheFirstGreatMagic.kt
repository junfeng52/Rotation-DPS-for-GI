package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Parsifal la Grande */
class TheFirstGreatMagic : Weapon(
    iconId = R.drawable.weapon_the_first_great_magic_icon,
    awakenIconId = R.drawable.weapon_the_first_great_magic_awaken_icon,
    key = "TheFirstGreatMagic", name = "El Primer Gran Número de Magia", type = WeaponType.Bow, rarity = 5,
    atkInit = 45.9364f, atkCurve = "GROW_CURVE_ATTACK_301",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 14.4f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Parsifal la Grande · Daño", stat = "DmgBonus", values = listOf(16.0f, 20.0f, 24.0f, 28.0f, 32.0f), appliesTo = HitKind.Charged)
    )
)
