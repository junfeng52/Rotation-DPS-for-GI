package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Juramento de la senda esmeralda */
class EarthShaker : Weapon(
    iconId = R.drawable.weapon_earth_shaker_icon,
    awakenIconId = R.drawable.weapon_earth_shaker_awaken_icon,
    key = "EarthShaker", name = "Terragitador", type = WeaponType.Claymore, rarity = 4,
    atkInit = 43.7349f, atkCurve = "GROW_CURVE_ATTACK_202",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 6.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Juramento de la senda esmeralda (pyro Reaction) · Daño", stat = "DmgBonus", values = listOf(16.0f, 20.0f, 24.0f, 28.0f, 32.0f), appliesTo = HitKind.Skill, defaultOn = false)
    )
)
