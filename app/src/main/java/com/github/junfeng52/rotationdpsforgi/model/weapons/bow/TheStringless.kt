package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Canción sin flechas */
class TheStringless : Weapon(
    iconId = R.drawable.weapon_the_stringless_icon,
    awakenIconId = R.drawable.weapon_the_stringless_awaken_icon,
    key = "TheStringless", name = "Último Acorde", type = WeaponType.Bow, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.EM, subInit = 36.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Canción sin flechas · Daño", stat = "DmgBonus", values = listOf(24.0f, 30.0f, 36.0f, 42.0f, 48.0f), appliesTo = HitKind.Skill),
        Effect(name = "Canción sin flechas · Daño", stat = "DmgBonus", values = listOf(24.0f, 30.0f, 36.0f, 42.0f, 48.0f), appliesTo = HitKind.Burst)
    )
)
