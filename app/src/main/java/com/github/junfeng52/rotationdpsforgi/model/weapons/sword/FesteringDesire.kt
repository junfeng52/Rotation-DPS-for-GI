package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Anhelo infinito */
class FesteringDesire : Weapon(
    iconId = R.drawable.weapon_festering_desire_icon,
    awakenIconId = R.drawable.weapon_festering_desire_awaken_icon,
    key = "FesteringDesire", name = "Deseo Ponzoñoso", type = WeaponType.Sword, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.ER, subInit = 10.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Anhelo infinito · Daño", stat = "DmgBonus", values = listOf(16.0f, 20.0f, 24.0f, 28.0f, 32.0f), appliesTo = HitKind.Skill)
    )
)
