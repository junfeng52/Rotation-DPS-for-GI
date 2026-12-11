package com.github.junfeng52.rotationdpsforgi.model.weapons.sword

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Epopeya sepultada en las arenas */
class KeyOfKhajNisut : Weapon(
    iconId = R.drawable.weapon_key_of_khaj_nisut_icon,
    awakenIconId = R.drawable.weapon_key_of_khaj_nisut_awaken_icon,
    key = "KeyOfKhajNisut", name = "Llave de la Coronación", type = WeaponType.Sword, rarity = 5,
    atkInit = 44.3358f, atkCurve = "GROW_CURVE_ATTACK_304",
    ascAtk = listOf(0.0f, 31.1f, 62.2f, 93.4f, 124.5f, 155.6f, 186.7f),
    subStat = StatType.HpPer, subInit = 14.4f, subCurve = "GROW_CURVE_CRITICAL_301",
    effects = listOf(
        Effect(name = "Epopeya sepultada en las arenas · PV%", stat = "HpPer", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f))
    )
)
