package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Imperio del trueno */
class ThunderingPulse : Weapon(
    iconId = R.drawable.weapon_thundering_pulse_icon,
    awakenIconId = R.drawable.weapon_thundering_pulse_awaken_icon,
    key = "ThunderingPulse", name = "Agitador del Relámpago", type = WeaponType.Bow, rarity = 5,
    atkInit = 45.9364f, atkCurve = "GROW_CURVE_ATTACK_301",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 14.4f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Imperio del trueno · ATQ%", stat = "AtkPer", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f)),
        Effect(name = "Imperio del trueno (Rule By Thunder) · Daño", stat = "DmgBonus", values = listOf(40.0f, 50.0f, 60.0f, 70.0f, 80.0f), appliesTo = HitKind.Normal, defaultOn = false)
    )
)
