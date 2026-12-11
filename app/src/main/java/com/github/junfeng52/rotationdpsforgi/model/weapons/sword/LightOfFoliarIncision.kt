package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Arista perlada */
class LightOfFoliarIncision : Weapon(
    iconId = R.drawable.weapon_light_of_foliar_incision_icon,
    awakenIconId = R.drawable.weapon_light_of_foliar_incision_awaken_icon,
    key = "LightOfFoliarIncision", name = "Clorofilo Refulgente", type = WeaponType.Sword, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 19.2f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Arista perlada · Prob. crít.", stat = "CritRate", values = listOf(4.0f, 5.0f, 6.0f, 7.0f, 8.0f))
    )
)
