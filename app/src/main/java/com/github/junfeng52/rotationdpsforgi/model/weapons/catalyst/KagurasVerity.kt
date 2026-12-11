package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Danza kagura del Cerezo Sagrado */
class KagurasVerity : Weapon(
    iconId = R.drawable.weapon_kaguras_verity_icon,
    awakenIconId = R.drawable.weapon_kaguras_verity_awaken_icon,
    key = "KagurasVerity", name = "Axioma de la Kagura", type = WeaponType.Catalyst, rarity = 5,
    atkInit = 45.9364f, atkCurve = "GROW_CURVE_ATTACK_301",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 14.4f, subCurve = "GROW_CURVE_CRITICAL_301"
)
