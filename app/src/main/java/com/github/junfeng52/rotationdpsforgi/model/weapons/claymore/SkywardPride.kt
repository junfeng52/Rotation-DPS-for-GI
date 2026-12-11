package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Espina de dragón rompecielos */
class SkywardPride : Weapon(
    iconId = R.drawable.weapon_skyward_pride_icon,
    awakenIconId = R.drawable.weapon_skyward_pride_awaken_icon,
    key = "SkywardPride", name = "Orgullo Celestial", type = WeaponType.Claymore, rarity = 5,
    atkInit = 47.537f, atkCurve = "GROW_CURVE_ATTACK_302",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.ER, subInit = 8.0f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Espina de dragón rompecielos · Daño", stat = "DmgBonus", values = listOf(8.0f, 10.0f, 12.0f, 14.0f, 16.0f), appliesTo = HitKind.All)
    )
)
