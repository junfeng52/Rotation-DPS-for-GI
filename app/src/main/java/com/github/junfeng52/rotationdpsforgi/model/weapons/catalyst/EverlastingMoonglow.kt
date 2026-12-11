package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Noche de luna */
class EverlastingMoonglow : Weapon(
    iconId = R.drawable.weapon_everlasting_moonglow_icon,
    awakenIconId = R.drawable.weapon_everlasting_moonglow_awaken_icon,
    key = "EverlastingMoonglow", name = "Luna Inalterable", type = WeaponType.Catalyst, rarity = 5,
    atkInit = 45.9364f, atkCurve = "GROW_CURVE_ATTACK_301",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.HpPer, subInit = 10.8f, subCurve = "GROW_CURVE_CRITICAL_301"
)
