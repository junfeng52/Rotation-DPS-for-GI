package com.github.junfeng52.rotationdpsforgi.model.weapons.catalyst

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

class ApprenticesNotes : Weapon(
    iconId = R.drawable.weapon_apprentices_notes_icon,
    awakenIconId = R.drawable.weapon_apprentices_notes_awaken_icon,
    key = "ApprenticesNotes", name = "Apuntes del Aprendiz", type = WeaponType.Catalyst, rarity = 1,
    atkInit = 23.245f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 11.7f, 23.3f, 35.0f, 46.7f)
)
