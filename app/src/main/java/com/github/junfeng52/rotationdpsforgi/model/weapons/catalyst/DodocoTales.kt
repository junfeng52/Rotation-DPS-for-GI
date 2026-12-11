package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** ¡Dodo-aventura! */
class DodocoTales : Weapon(
    iconId = R.drawable.weapon_dodoco_tales_icon,
    awakenIconId = R.drawable.weapon_dodoco_tales_awaken_icon,
    key = "DodocoTales", name = "Cuentos de Dodoco", type = WeaponType.Catalyst, rarity = 4,
    atkInit = 41.0671f, atkCurve = "GROW_CURVE_ATTACK_204",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.AtkPer, subInit = 12.0f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "¡Dodo-aventura! (Dodoventure Normal) · Daño", stat = "DmgBonus", values = listOf(16.0f, 20.0f, 24.0f, 28.0f, 32.0f), appliesTo = HitKind.Charged, defaultOn = false),
        Effect(name = "¡Dodo-aventura! (Dodoventure Charged) · ATQ%", stat = "AtkPer", values = listOf(8.0f, 10.0f, 12.0f, 14.0f, 16.0f), defaultOn = false)
    )
)
