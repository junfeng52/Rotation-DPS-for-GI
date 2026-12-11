package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Perdición de las llamas y el agua */
class RavenBow : Weapon(
    iconId = R.drawable.weapon_raven_bow_icon,
    awakenIconId = R.drawable.weapon_raven_bow_awaken_icon,
    key = "RavenBow", name = "Arco de Cuervo", type = WeaponType.Bow, rarity = 3,
    atkInit = 39.8751f, atkCurve = "GROW_CURVE_ATTACK_102",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.EM, subInit = 20.4f, subCurve = "GROW_CURVE_CRITICAL_101",
    effects = listOf(
        Effect(name = "Perdición de las llamas y el agua (Bane Of Flame And Water) · Daño", stat = "DmgBonus", values = listOf(12.0f, 15.0f, 18.0f, 21.0f, 24.0f), appliesTo = HitKind.All, defaultOn = false)
    )
)
