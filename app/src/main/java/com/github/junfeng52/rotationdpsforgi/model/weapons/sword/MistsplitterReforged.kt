package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Vaina cortatinieblas */
class MistsplitterReforged : Weapon(
    iconId = R.drawable.weapon_mistsplitter_reforged_icon,
    awakenIconId = R.drawable.weapon_mistsplitter_reforged_awaken_icon,
    key = "MistsplitterReforged", name = "Reflejo de las Tinieblas", type = WeaponType.Sword, rarity = 5,
    atkInit = 47.537f, atkCurve = "GROW_CURVE_ATTACK_302",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 9.6f, subCurve = "GROW_CURVE_CRITICAL_301"
)
