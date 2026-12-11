package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Esperanza más allá de las cumbres */
class MountainBracingBolt : Weapon(
    iconId = R.drawable.weapon_mountain_bracing_bolt_icon,
    awakenIconId = R.drawable.weapon_mountain_bracing_bolt_awaken_icon,
    key = "MountainBracingBolt", name = "Púa Sustentamontañas", type = WeaponType.Polearm, rarity = 4,
    atkInit = 43.7349f, atkCurve = "GROW_CURVE_ATTACK_202",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.ER, subInit = 6.6667f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Esperanza más allá de las cumbres · Daño", stat = "DmgBonus", values = listOf(12.0f, 15.0f, 18.0f, 21.0f, 24.0f), appliesTo = HitKind.Skill),
        Effect(name = "Esperanza más allá de las cumbres (after Other Skill) · Daño", stat = "DmgBonus", values = listOf(12.0f, 15.0f, 18.0f, 21.0f, 24.0f), appliesTo = HitKind.Skill, defaultOn = false)
    )
)
