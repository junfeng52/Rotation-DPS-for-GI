package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Rápidos */
class EmeraldOrb : Weapon(
    iconId = R.drawable.weapon_emerald_orb_icon,
    awakenIconId = R.drawable.weapon_emerald_orb_awaken_icon,
    key = "EmeraldOrb", name = "Orbe Esmeralda", type = WeaponType.Catalyst, rarity = 3,
    atkInit = 39.8751f, atkCurve = "GROW_CURVE_ATTACK_102",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.EM, subInit = 20.4f, subCurve = "GROW_CURVE_CRITICAL_101",
    effects = listOf(
        Effect(name = "Rápidos (Rapids) · ATQ%", stat = "AtkPer", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f), defaultOn = false)
    )
)
