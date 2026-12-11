package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Ley del equilibrio */
class DialoguesOfTheDesertSages : Weapon(
    iconId = R.drawable.weapon_dialogues_of_the_desert_sages_icon,
    awakenIconId = R.drawable.weapon_dialogues_of_the_desert_sages_awaken_icon,
    key = "DialoguesOfTheDesertSages", name = "Discusión de los Sabios del Desierto", type = WeaponType.Polearm, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.HpPer, subInit = 9.0f, subCurve = "GROW_CURVE_CRITICAL_201"
)
