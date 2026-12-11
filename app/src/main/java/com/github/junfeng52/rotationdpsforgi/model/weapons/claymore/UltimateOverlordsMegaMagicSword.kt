package com.github.junfeng52.rotationdpsforgi.model.weapons.claymore

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** ¡Tú puedes! */
class UltimateOverlordsMegaMagicSword : Weapon(
    iconId = R.drawable.weapon_ultimate_overlords_mega_magic_sword_icon,
    awakenIconId = R.drawable.weapon_ultimate_overlords_mega_magic_sword_awaken_icon,
    key = "UltimateOverlordsMegaMagicSword", name = "Superespada Mágica Suprema", type = WeaponType.Claymore, rarity = 4,
    atkInit = 43.7349f, atkCurve = "GROW_CURVE_ATTACK_202",
    ascAtk = listOf(0.0f, 25.9f, 51.9f, 77.8f, 103.7f, 129.7f, 155.6f),
    subStat = StatType.ER, subInit = 6.6667f, subCurve = "GROW_CURVE_CRITICAL_201"
)
