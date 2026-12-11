package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Sinfonía de sabores */
class SymphonistOfScents : Weapon(
    iconId = R.drawable.weapon_symphonist_of_scents_icon,
    awakenIconId = R.drawable.weapon_symphonist_of_scents_awaken_icon,
    key = "SymphonistOfScents", name = "Sinfonista de Aromas", type = WeaponType.Polearm, rarity = 5,
    atkInit = 45.9364f, atkCurve = "GROW_CURVE_ATTACK_301",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 14.4f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Sinfonía de sabores (healing) · ATQ%", stat = "AtkPer", values = listOf(32.0f, 40.0f, 48.0f, 56.0f, 64.0f), defaultOn = false)
    )
)
