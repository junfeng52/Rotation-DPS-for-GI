package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

class OldMercsPal : Weapon(
    iconId = R.drawable.weapon_old_mercs_pal_icon,
    awakenIconId = R.drawable.weapon_old_mercs_pal_awaken_icon,
    key = "OldMercsPal", name = "Espada del Mercenario", type = WeaponType.Claymore, rarity = 2,
    atkInit = 32.93f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 11.7f, 23.3f, 35.0f, 46.7f)
)
