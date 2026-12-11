package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Pureza del protector */
class PrimordialJadeCutter : Weapon(
    iconId = R.drawable.weapon_primordial_jade_cutter_icon,
    awakenIconId = R.drawable.weapon_primordial_jade_cutter_awaken_icon,
    key = "PrimordialJadeCutter", name = "Cortador de Jade Primordial", type = WeaponType.Sword, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritRate, subInit = 9.6f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Pureza del protector · PV%", stat = "HpPer", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f)),
        Effect(name = "Pureza del protector · ATQ", stat = "Atk", values = listOf(0.012f, 0.015f, 0.018f, 0.021f, 0.024f), from = "Hp")
    )
)
