package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Resolución */
class SkyriderSword : Weapon(
    iconId = R.drawable.weapon_skyrider_sword_icon,
    awakenIconId = R.drawable.weapon_skyrider_sword_awaken_icon,
    key = "SkyriderSword", name = "Espada Surcacielos", type = WeaponType.Sword, rarity = 3,
    atkInit = 37.6075f, atkCurve = "GROW_CURVE_ATTACK_104",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.ER, subInit = 11.3333f, subCurve = "GROW_CURVE_CRITICAL_101",
    effects = listOf(
        Effect(name = "Resolución (Determination) · ATQ%", stat = "AtkPer", values = listOf(12.0f, 15.0f, 18.0f, 21.0f, 24.0f), defaultOn = false)
    )
)
