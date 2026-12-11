package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Sin retorno */
class PrototypeCrescent : Weapon(
    iconId = R.drawable.weapon_prototype_crescent_icon,
    awakenIconId = R.drawable.weapon_prototype_crescent_awaken_icon,
    key = "PrototypeCrescent", name = "Prototipo Luz de Luna", type = WeaponType.Bow, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 9.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Sin retorno (Unreturning) · ATQ%", stat = "AtkPer", values = listOf(36.0f, 45.0f, 54.0f, 63.0f, 72.0f), defaultOn = false)
    )
)
