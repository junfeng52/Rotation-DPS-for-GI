package com.github.junfeng52.rotationdpsforgi.model.weapons.polearm

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Effect
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Luz verde del fisgón */
class TamayurateiNoOhanashi : Weapon(
    iconId = R.drawable.weapon_tamayuratei_no_ohanashi_icon,
    awakenIconId = R.drawable.weapon_tamayuratei_no_ohanashi_awaken_icon,
    key = "TamayurateiNoOhanashi", name = "Charla en el Pabellón", type = WeaponType.Polearm, rarity = 4,
    atkInit = 43.7349f, atkCurve = "GROW_CURVE_ATTACK_202",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.ER, subInit = 6.6667f, subCurve = "GROW_CURVE_CRITICAL_201",
    effects = listOf(
        Effect(name = "Luz verde del fisgón (after Skill) · ATQ%", stat = "AtkPer", values = listOf(20.0f, 25.0f, 30.0f, 35.0f, 40.0f), defaultOn = false)
    )
)
