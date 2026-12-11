package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Himno rebelde */
class SongOfBrokenPines : Weapon(
    iconId = R.drawable.weapon_song_of_broken_pines_icon,
    awakenIconId = R.drawable.weapon_song_of_broken_pines_awaken_icon,
    key = "SongOfBrokenPines", name = "Oda de los Pinos", type = WeaponType.Claymore, rarity = 5,
    atkInit = 49.1377f, atkCurve = "GROW_CURVE_ATTACK_303",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.PhysicalDMG, subInit = 4.5f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Himno rebelde · ATQ%", stat = "AtkPer", values = listOf(16.0f, 20.0f, 24.0f, 28.0f, 32.0f))
    )
)
