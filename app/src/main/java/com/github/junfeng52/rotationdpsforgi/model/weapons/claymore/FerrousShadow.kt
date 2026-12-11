package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Inquebrantable */
class FerrousShadow : Weapon(
    iconId = R.drawable.weapon_ferrous_shadow_icon,
    awakenIconId = R.drawable.weapon_ferrous_shadow_awaken_icon,
    key = "FerrousShadow", name = "Sombra Férrea", type = WeaponType.Claymore, rarity = 3,
    atkInit = 38.7413f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.HpPer, subInit = 7.66f, subCurve = "GROW_CURVE_CRITICAL_101",
    effects = listOf(
        Effect(name = "Inquebrantable (Unbending) · Daño", stat = "DmgBonus", values = listOf(30.0f, 35.0f, 40.0f, 45.0f, 50.0f), appliesTo = HitKind.Charged, defaultOn = false)
    )
)
