package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Ceremonia de lamentación */
class BloodsoakedRuins : Weapon(
    iconId = R.drawable.weapon_bloodsoaked_ruins_icon,
    awakenIconId = R.drawable.weapon_bloodsoaked_ruins_awaken_icon,
    key = "BloodsoakedRuins", name = "Ruinas Ensangrentadas", type = WeaponType.Polearm, rarity = 5,
    atkInit = 47.537f, atkCurve = "GROW_CURVE_ATTACK_302",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritRate, subInit = 4.8f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Ceremonia de lamentación (after Lc) · Daño crít.", stat = "CritDMG", values = listOf(28.0f, 35.0f, 42.0f, 49.0f, 56.0f), defaultOn = false)
    )
)
