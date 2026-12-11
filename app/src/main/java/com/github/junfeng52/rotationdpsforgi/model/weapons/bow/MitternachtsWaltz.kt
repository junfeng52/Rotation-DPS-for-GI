package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Dueto de la noche */
class MitternachtsWaltz : Weapon(
    iconId = R.drawable.weapon_mitternachts_waltz_icon,
    awakenIconId = R.drawable.weapon_mitternachts_waltz_awaken_icon,
    key = "MitternachtsWaltz", name = "Vals Nocturno", type = WeaponType.Bow, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.PhysicalDMG, subInit = 11.26f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Dueto de la noche (Evernight Duet Skill) · Daño", stat = "DmgBonus", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f), appliesTo = HitKind.Skill, defaultOn = false),
        Effect(name = "Dueto de la noche (Evernight Duet Normal) · Daño", stat = "DmgBonus", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f), appliesTo = HitKind.Normal, defaultOn = false)
    )
)
