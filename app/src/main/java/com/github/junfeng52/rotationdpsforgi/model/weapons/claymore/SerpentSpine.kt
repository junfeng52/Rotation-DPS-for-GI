package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Rompeolas */
class SerpentSpine : Weapon(
    iconId = R.drawable.weapon_serpent_spine_icon,
    awakenIconId = R.drawable.weapon_serpent_spine_awaken_icon,
    key = "SerpentSpine", name = "Médula de la Serpiente Marina", type = WeaponType.Claymore, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.CritRate, subInit = 6.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Rompeolas (Wavesplitter) · Daño", stat = "DmgBonus", values = listOf(30.0f, 35.0f, 40.0f, 45.0f, 50.0f), appliesTo = HitKind.All, defaultOn = false)
    )
)
