package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Flecha imparable */
class AmosBow : Weapon(
    iconId = R.drawable.weapon_amos_bow_icon,
    awakenIconId = R.drawable.weapon_amos_bow_awaken_icon,
    key = "AmosBow", name = "Arco de Amos", type = WeaponType.Bow, rarity = 5,
    atkInit = 45.9364f, atkCurve = "GROW_CURVE_ATTACK_301",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.AtkPer, subInit = 10.8f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Flecha imparable · Daño", stat = "DmgBonus", values = listOf(12.0f, 15.0f, 18.0f, 21.0f, 24.0f), appliesTo = HitKind.Normal),
        Effect(name = "Flecha imparable (Strong Willed) · Daño", stat = "DmgBonus", values = listOf(40.0f, 50.0f, 60.0f, 70.0f, 80.0f), appliesTo = HitKind.Normal, defaultOn = false),
        Effect(name = "Flecha imparable · Daño", stat = "DmgBonus", values = listOf(12.0f, 15.0f, 18.0f, 21.0f, 24.0f), appliesTo = HitKind.Charged),
        Effect(name = "Flecha imparable (Strong Willed) · Daño", stat = "DmgBonus", values = listOf(40.0f, 50.0f, 60.0f, 70.0f, 80.0f), appliesTo = HitKind.Charged, defaultOn = false)
    )
)
