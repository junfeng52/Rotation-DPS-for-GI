package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Vigor */
class HarbingerOfDawn : Weapon(
    iconId = R.drawable.weapon_harbinger_of_dawn_icon,
    awakenIconId = R.drawable.weapon_harbinger_of_dawn_awaken_icon,
    key = "HarbingerOfDawn", name = "Espada del Alba", type = WeaponType.Sword, rarity = 3,
    atkInit = 38.7413f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.CritDMG, subInit = 10.2f, subCurve = "GROW_CURVE_CRITICAL_101",
    effects = listOf(
        Effect(name = "Vigor (Sky Piercing Might) · Prob. crít.", stat = "CritRate", values = listOf(14.0f, 17.5f, 21.0f, 24.5f, 28.0f), defaultOn = false)
    )
)
