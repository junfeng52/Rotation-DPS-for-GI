package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Coronación del hada blanca */
class ATeaspoonOfTranscendence : Weapon(
    iconId = R.drawable.weapon_ateaspoon_of_transcendence_icon,
    awakenIconId = R.drawable.weapon_ateaspoon_of_transcendence_awaken_icon,
    key = "ATeaspoonOfTranscendence", name = "Llave de la Trascendencia", type = WeaponType.Claymore, rarity = 5,
    atkInit = 47.537f, atkCurve = "GROW_CURVE_ATTACK_302",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.CritDMG, subInit = 9.6f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Coronación del hada blanca · ATQ%", stat = "AtkPer", values = listOf(28.0f, 35.0f, 42.0f, 49.0f, 56.0f))
    )
)
