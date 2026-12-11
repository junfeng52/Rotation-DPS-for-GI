package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Frontera difusa */
class CalamityOfEshu : Weapon(
    iconId = R.drawable.weapon_calamity_of_eshu_icon,
    awakenIconId = R.drawable.weapon_calamity_of_eshu_awaken_icon,
    key = "CalamityOfEshu", name = "Calamidad de Eshu", type = WeaponType.Sword, rarity = 4,
    atkInit = 43.7349f, atkCurve = "GROW_CURVE_ATTACK_202",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 6.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Frontera difusa (passive) · Daño", stat = "DmgBonus", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f), appliesTo = HitKind.Normal, defaultOn = false)
    )
)
