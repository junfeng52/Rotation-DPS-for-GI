package com.github.junfeng52.rotationdpsforgi.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.HojaDesafilada

abstract class Character(
    val name: String,
    val gender: Gender,
    element: ElementType,
    val weaponType: WeaponType,
    val imageId: Int,
    val splashArtId: Int = imageId
) {
    var element by mutableStateOf(element)
    var currentWeapon: Weapon by mutableStateOf(
        when (weaponType) {
            WeaponType.Sword -> HojaDesafilada()
            WeaponType.Claymore -> HojaDesafilada()
            WeaponType.Catalyst -> HojaDesafilada()
            WeaponType.Bow -> HojaDesafilada()
            WeaponType.Polearm -> HojaDesafilada()
        }
    )
    val artifacts: Artifacts = Artifacts()

    var level by mutableStateOf(1)
    var ascension by mutableStateOf(1)
    var constelacion by mutableStateOf(0)

    // Estadísticas base: no hay base de datos del juego, se introducen a mano.
    var baseHp by mutableFloatStateOf(DEFAULT_HP)
    var baseAtk by mutableFloatStateOf(DEFAULT_ATK)
    var baseDef by mutableFloatStateOf(DEFAULT_DEF)

    var rotationSeconds by mutableFloatStateOf(20f)
    val rotation = mutableStateListOf<RotationHit>()
    val buffs = Buffs()

    /** Nivel de talento por grupo (Normal, Skill, Burst). Por defecto 1. */
    val talentLevels = mutableStateMapOf<HitKind, Int>()
    fun talentLevel(kind: HitKind): Int = talentLevels[kind.talentGroup] ?: 1

    /** Efectos cuyo estado se ha invertido respecto a su valor por defecto. */
    val toggledEffects = mutableStateListOf<String>()

    /** Rotaciones guardadas con nombre. */
    val savedRotations = mutableStateListOf<SavedRotation>()

    companion object {
        const val DEFAULT_HP = 12000f
        const val DEFAULT_ATK = 300f
        const val DEFAULT_DEF = 700f
    }
}
