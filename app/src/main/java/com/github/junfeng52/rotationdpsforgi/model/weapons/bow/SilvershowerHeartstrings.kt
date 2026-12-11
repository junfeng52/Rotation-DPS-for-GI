package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Nocturno de Dryas */
class SilvershowerHeartstrings : Weapon(
    iconId = R.drawable.weapon_silvershower_heartstrings_icon,
    awakenIconId = R.drawable.weapon_silvershower_heartstrings_awaken_icon,
    key = "SilvershowerHeartstrings", name = "Corazón de la Lluvia", type = WeaponType.Bow, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.HpPer, subInit = 14.4f, subCurve = "GROW_CURVE_CRITICAL_301"
)
