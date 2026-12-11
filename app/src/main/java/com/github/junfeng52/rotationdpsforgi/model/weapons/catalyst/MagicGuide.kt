package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Perdición de la tormenta y la marea */
class MagicGuide : Weapon(
    iconId = R.drawable.weapon_magic_guide_icon,
    awakenIconId = R.drawable.weapon_magic_guide_awaken_icon,
    key = "MagicGuide", name = "Guía Mágica", type = WeaponType.Catalyst, rarity = 3,
    atkInit = 37.6075f, atkCurve = "GROW_CURVE_ATTACK_104",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.EM, subInit = 40.8f, subCurve = "GROW_CURVE_CRITICAL_101",
    effects = listOf(
        Effect(name = "Perdición de la tormenta y la marea (Bane Of Storm And Tide) · Daño", stat = "DmgBonus", values = listOf(12.0f, 15.0f, 18.0f, 21.0f, 24.0f), appliesTo = HitKind.All, defaultOn = false)
    )
)
