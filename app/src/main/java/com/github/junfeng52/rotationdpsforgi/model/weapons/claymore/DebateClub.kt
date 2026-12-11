package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Conclusión contundente */
class DebateClub : Weapon(
    iconId = R.drawable.weapon_debate_club_icon,
    awakenIconId = R.drawable.weapon_debate_club_awaken_icon,
    key = "DebateClub", name = "Garrote del Debate", type = WeaponType.Claymore, rarity = 3,
    atkInit = 38.7413f, atkCurve = "GROW_CURVE_ATTACK_101",
    ascAtk = listOf(0.0f, 19.5f, 38.9f, 58.4f, 77.8f, 97.3f, 116.7f),
    subStat = StatType.AtkPer, subInit = 7.66f, subCurve = "GROW_CURVE_CRITICAL_101"
)
