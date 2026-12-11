package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Colmillos por doquier */
class WaveridingWhirl : Weapon(
    iconId = R.drawable.weapon_waveriding_whirl_icon,
    awakenIconId = R.drawable.weapon_waveriding_whirl_awaken_icon,
    key = "WaveridingWhirl", name = "Volver de las Olas", type = WeaponType.Catalyst, rarity = 4,
    atkInit = 41.0671f, atkCurve = "GROW_CURVE_ATTACK_204",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.ER, subInit = 13.3333f, subCurve = "GROW_CURVE_CRITICAL_201"
)
