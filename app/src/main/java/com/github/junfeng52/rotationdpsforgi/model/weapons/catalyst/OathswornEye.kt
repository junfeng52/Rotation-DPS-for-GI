package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Resplandor de las profundidades */
class OathswornEye : Weapon(
    iconId = R.drawable.weapon_oathsworn_eye_icon,
    awakenIconId = R.drawable.weapon_oathsworn_eye_awaken_icon,
    key = "OathswornEye", name = "Ojo del Juramento", type = WeaponType.Catalyst, rarity = 4,
    atkInit = 43.7349f, atkCurve = "GROW_CURVE_ATTACK_202",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 6.0f, subCurve = "GROW_CURVE_CRITICAL_201"
)
