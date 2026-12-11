package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Perdición del fuego y el trueno */
class BloodtaintedGreatsword : Weapon(
    iconId = R.drawable.weapon_bloodtainted_greatsword_icon,
    awakenIconId = R.drawable.weapon_bloodtainted_greatsword_awaken_icon,
    key = "BloodtaintedGreatsword", name = "Gran Espada Sangrienta", type = WeaponType.Claymore, rarity = 3,
    atkInit = 37.6075f, atkCurve = "GROW_CURVE_ATTACK_104",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.EM, subInit = 40.8f, subCurve = "GROW_CURVE_CRITICAL_101",
    effects = listOf(
        Effect(name = "Perdición del fuego y el trueno (Bane Of Fire And Thunder) · Daño", stat = "DmgBonus", values = listOf(12.0f, 15.0f, 18.0f, 21.0f, 24.0f), appliesTo = HitKind.All, defaultOn = false)
    )
)
