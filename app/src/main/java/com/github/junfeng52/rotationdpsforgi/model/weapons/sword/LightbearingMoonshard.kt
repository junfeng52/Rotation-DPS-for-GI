package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Legado de Lang Gan */
class LightbearingMoonshard : Weapon(
    iconId = R.drawable.weapon_lightbearing_moonshard_icon,
    awakenIconId = R.drawable.weapon_lightbearing_moonshard_awaken_icon,
    key = "LightbearingMoonshard", name = "Refulgencia de la Luna", type = WeaponType.Sword, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 19.2f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Legado de Lang Gan · DEF%", stat = "DefPer", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f))
    )
)
