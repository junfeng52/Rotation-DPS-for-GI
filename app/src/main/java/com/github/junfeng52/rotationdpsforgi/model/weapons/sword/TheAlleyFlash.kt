package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Héroe errante */
class TheAlleyFlash : Weapon(
    iconId = R.drawable.weapon_the_alley_flash_icon,
    awakenIconId = R.drawable.weapon_the_alley_flash_awaken_icon,
    key = "TheAlleyFlash", name = "Destello en la Oscuridad", type = WeaponType.Sword, rarity = 4,
    atkInit = 45.0687f, atkCurve = "GROW_CURVE_ATTACK_203",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.EM, subInit = 12.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Héroe errante (Itinerant Hero) · Daño", stat = "DmgBonus", values = listOf(12.0f, 15.0f, 18.0f, 21.0f, 24.0f), appliesTo = HitKind.All, defaultOn = false)
    )
)
