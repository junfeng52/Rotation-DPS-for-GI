package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Libertad de la mariposa cinabrio */
class StaffOfHoma : Weapon(
    iconId = R.drawable.weapon_staff_of_homa_icon,
    awakenIconId = R.drawable.weapon_staff_of_homa_awaken_icon,
    key = "StaffOfHoma", name = "Báculo de Homa", type = WeaponType.Polearm, rarity = 5,
    atkInit = 45.9364f, atkCurve = "GROW_CURVE_ATTACK_301",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 14.4f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Libertad de la mariposa cinabrio · PV%", stat = "HpPer", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f)),
        Effect(name = "Libertad de la mariposa cinabrio · ATQ", stat = "Atk", values = listOf(0.008f, 0.01f, 0.012f, 0.014f, 0.016f), from = "Hp"),
        Effect(name = "Libertad de la mariposa cinabrio (Reckless Cinnabar) · ATQ", stat = "Atk", values = listOf(0.01f, 0.012f, 0.014f, 0.016f, 0.018f), defaultOn = false, from = "Hp")
    )
)
