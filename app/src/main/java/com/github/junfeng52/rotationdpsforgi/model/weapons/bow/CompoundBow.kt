package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Flecha de infusión */
class CompoundBow : Weapon(
    iconId = R.drawable.weapon_compound_bow_icon,
    awakenIconId = R.drawable.weapon_compound_bow_awaken_icon,
    key = "CompoundBow", name = "Arco Compuesto", type = WeaponType.Bow, rarity = 4,
    atkInit = 41.0671f, atkCurve = "GROW_CURVE_ATTACK_204",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.PhysicalDMG, subInit = 15.0133f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Flecha de infusión (Infusion Arrow) · ATQ%", stat = "AtkPer", values = listOf(16.0f, 20.0f, 24.0f, 28.0f, 32.0f), defaultOn = false)
    )
)
