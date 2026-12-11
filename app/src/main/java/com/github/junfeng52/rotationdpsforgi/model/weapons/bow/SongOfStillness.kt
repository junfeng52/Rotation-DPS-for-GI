package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Tañido de las profundidades */
class SongOfStillness : Weapon(
    iconId = R.drawable.weapon_song_of_stillness_icon,
    awakenIconId = R.drawable.weapon_song_of_stillness_awaken_icon,
    key = "SongOfStillness", name = "Serenata del Sosiego", type = WeaponType.Bow, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 9.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Tañido de las profundidades (after Heal) · Daño", stat = "DmgBonus", values = listOf(16.0f, 20.0f, 24.0f, 28.0f, 32.0f), appliesTo = HitKind.All, defaultOn = false)
    )
)
