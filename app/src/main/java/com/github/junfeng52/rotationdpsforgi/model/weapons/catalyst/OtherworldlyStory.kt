package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Inmersión energética */
class OtherworldlyStory : Weapon(
    iconId = R.drawable.weapon_otherworldly_story_icon,
    awakenIconId = R.drawable.weapon_otherworldly_story_awaken_icon,
    key = "OtherworldlyStory", name = "Historias de Otros Mundos", type = WeaponType.Catalyst, rarity = 3,
    atkInit = 38.7413f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.ER, subInit = 8.5f, subCurve = "GROW_CURVE_CRITICAL_101"
)
