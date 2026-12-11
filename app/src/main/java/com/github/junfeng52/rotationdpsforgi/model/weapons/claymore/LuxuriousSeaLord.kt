package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Victoria oceánica */
class LuxuriousSeaLord : Weapon(
    iconId = R.drawable.weapon_luxurious_sea_lord_icon,
    awakenIconId = R.drawable.weapon_luxurious_sea_lord_awaken_icon,
    key = "LuxuriousSeaLord", name = "Rey de los Mares", type = WeaponType.Claymore, rarity = 4,
    atkInit = 41.0671f, atkCurve = "GROW_CURVE_ATTACK_204",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 12.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Victoria oceánica · Daño", stat = "DmgBonus", values = listOf(12.0f, 15.0f, 18.0f, 21.0f, 24.0f), appliesTo = HitKind.Burst)
    )
)
