package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Chispa ardiente de las llanuras nevadas */
class Emberwell : Weapon(
    iconId = R.drawable.weapon_emberwell_icon,
    awakenIconId = R.drawable.weapon_emberwell_awaken_icon,
    key = "Emberwell", name = "Fuente de Ignición", type = WeaponType.Sword, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.EM, subInit = 36.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Chispa ardiente de las llanuras nevadas (react) · ATQ%", stat = "AtkPer", values = listOf(16.0f, 20.0f, 24.0f, 28.0f, 32.0f), defaultOn = false)
    )
)
