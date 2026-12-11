package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Era dorada interminable */
class PeakPatrolSong : Weapon(
    iconId = R.drawable.weapon_peak_patrol_song_icon,
    awakenIconId = R.drawable.weapon_peak_patrol_song_awaken_icon,
    key = "PeakPatrolSong", name = "Himno de las Cumbres", type = WeaponType.Sword, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.DefPer, subInit = 18.0f, subCurve = "GROW_CURVE_CRITICAL_301"
)
