package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Balada resonante */
class SkywardHarp : Weapon(
    iconId = R.drawable.weapon_skyward_harp_icon,
    awakenIconId = R.drawable.weapon_skyward_harp_awaken_icon,
    key = "SkywardHarp", name = "Alas Celestiales", type = WeaponType.Bow, rarity = 5,
    atkInit = 47.537f, atkCurve = "GROW_CURVE_ATTACK_302",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritRate, subInit = 4.8f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Balada resonante · Daño crít.", stat = "CritDMG", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f))
    )
)
