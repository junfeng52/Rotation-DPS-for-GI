package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Bendición de la luz solitaria */
class HereticsMoltenBlade : Weapon(
    iconId = R.drawable.weapon_heretics_molten_blade_icon,
    awakenIconId = R.drawable.weapon_heretics_molten_blade_awaken_icon,
    key = "HereticsMoltenBlade", name = "Filo de la Caza de los Herejes", type = WeaponType.Sword, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.CritRate, subInit = 6.0f, subCurve = "GROW_CURVE_CRITICAL_201"
)
