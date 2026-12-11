package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Precepto del sol */
class ScionOfTheBlazingSun : Weapon(
    iconId = R.drawable.weapon_scion_of_the_blazing_sun_icon,
    awakenIconId = R.drawable.weapon_scion_of_the_blazing_sun_awaken_icon,
    key = "ScionOfTheBlazingSun", name = "Descendientes del Sol Abrasador", type = WeaponType.Bow, rarity = 4,
    atkInit = 43.7349f, atkCurve = "GROW_CURVE_ATTACK_202",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.CritRate, subInit = 4.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Precepto del sol (after Hit) · Daño", stat = "DmgBonus", values = listOf(28.0f, 35.0f, 42.0f, 49.0f, 56.0f), appliesTo = HitKind.Charged, defaultOn = false)
    )
)
