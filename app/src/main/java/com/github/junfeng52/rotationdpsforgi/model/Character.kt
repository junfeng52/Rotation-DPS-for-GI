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
import com.github.junfeng52.rotationdpsforgi.model.weapons.WeaponCatalog

abstract class Character(
    val name: String,
    val gender: Gender,
    element: ElementType,
    val weaponType: WeaponType,
    val imageId: Int,
    val splashArtId: Int = imageId
) {
    /** Nombre oficial para mostrar; [name] es el identificador interno (corto) que se guarda y se busca. */
    val displayName: String get() = CharacterNames.displayName(name)

    /** Clave de sus iconos de habilidades, constelaciones y pasivas (res-char-icon). */
    val iconKey: String get() = CharacterNames.iconKey(name)

    var element by mutableStateOf(element)

    /** Todo personaje empieza con el arma de 1 estrella de su tipo. */
    var currentWeapon: Weapon by mutableStateOf(WeaponCatalog.default(weaponType))
    val artifacts: Artifacts = Artifacts()

    var level by mutableStateOf(90)

    /** Solo importa en los niveles límite (20, 40, 50, 60, 70, 80): indica si ya ascendió. */
    var promoted by mutableStateOf(false)
    val ascension: Int get() = Ascension.of(level, promoted)
    var constelacion by mutableStateOf(0)

    // Valores de reserva si no hubiera datos del personaje en characters.json.
    var baseHp by mutableFloatStateOf(DEFAULT_HP)
    var baseAtk by mutableFloatStateOf(DEFAULT_ATK)
    var baseDef by mutableFloatStateOf(DEFAULT_DEF)

    /** Duración de respaldo (20 s) cuando la rotación está vacía. La duración real siempre se calcula con los frames de animación de KQM. */
    var rotationSeconds by mutableFloatStateOf(20f)

    /** Rotación del equipo (cuando este personaje es el principal). Cada golpe indica quién lo realiza. */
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
