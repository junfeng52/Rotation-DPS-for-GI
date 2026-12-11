package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Balada de la encrucijada */
class NocturnesCurtainCall : Weapon(
    iconId = R.drawable.weapon_nocturnes_curtain_call_icon,
    awakenIconId = R.drawable.weapon_nocturnes_curtain_call_awaken_icon,
    key = "NocturnesCurtainCall", name = "Nocturno tras el Velo", type = WeaponType.Catalyst, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 19.2f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Balada de la encrucijada · PV%", stat = "HpPer", values = listOf(10.0f, 12.0f, 14.0f, 16.0f, 18.0f)),
        Effect(name = "Balada de la encrucijada (passive) · PV%", stat = "HpPer", values = listOf(14.0f, 16.0f, 18.0f, 20.0f, 22.0f), defaultOn = false)
    )
)
