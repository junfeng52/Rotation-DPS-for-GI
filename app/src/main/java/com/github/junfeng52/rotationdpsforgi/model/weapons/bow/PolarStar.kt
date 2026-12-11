package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Augurio diurno */
class PolarStar : Weapon(
    iconId = R.drawable.weapon_polar_star_icon,
    awakenIconId = R.drawable.weapon_polar_star_awaken_icon,
    key = "PolarStar", name = "Estrella Invernal", type = WeaponType.Bow, rarity = 5,
    atkInit = 45.9364f, atkCurve = "GROW_CURVE_ATTACK_301",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritRate, subInit = 7.2f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Augurio diurno · Daño", stat = "DmgBonus", values = listOf(12.0f, 15.0f, 18.0f, 21.0f, 24.0f), appliesTo = HitKind.Skill),
        Effect(name = "Augurio diurno · Daño", stat = "DmgBonus", values = listOf(12.0f, 15.0f, 18.0f, 21.0f, 24.0f), appliesTo = HitKind.Burst),
        Effect(name = "Augurio diurno (Golden Majesty) · ATQ%", stat = "AtkPer", values = listOf(48.0f, 60.0f, 72.0f, 84.0f, 96.0f), defaultOn = false)
    )
)
