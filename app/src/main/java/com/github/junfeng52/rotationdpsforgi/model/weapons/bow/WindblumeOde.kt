package com.github.junfeng52.rotationdpsforgi.model.weapons.bow

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Anhelo de las flores de viento */
class WindblumeOde : Weapon(
    iconId = R.drawable.weapon_windblume_ode_icon,
    awakenIconId = R.drawable.weapon_windblume_ode_awaken_icon,
    key = "WindblumeOde", name = "Oda a las Flores de Viento", type = WeaponType.Bow, rarity = 4,
    atkInit = 42.401f, atkCurve = "GROW_CURVE_ATTACK_201",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.EM, subInit = 36.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Anhelo de las flores de viento (Windblume Wish) · ATQ%", stat = "AtkPer", values = listOf(16.0f, 20.0f, 24.0f, 28.0f, 32.0f), defaultOn = false)
    )
)
