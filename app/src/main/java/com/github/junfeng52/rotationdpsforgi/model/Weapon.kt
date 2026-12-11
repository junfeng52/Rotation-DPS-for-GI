package com.github.junfeng52.rotationdpsforgi.model

import androidx.annotation.DrawableRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.weapons.WeaponCurves

/**
 * Arma. Cada arma del juego es una clase hija (ver model/weapons/), generada con tools/gen_weapons.py
 * a partir de Genshin Optimizer: estadísticas base, curvas de nivel y pasivas.
 */
open class Weapon(
    val key: String,
    var name: String,
    val type: WeaponType,
    val rarity: Int,
    /** Icono base del arma (res-weapon-image). */
    @DrawableRes val iconId: Int,
    /** Icono «despertado», que el juego muestra a partir de la ascensión [AWAKEN_ASCENSION]. */
    @DrawableRes val awakenIconId: Int = iconId,
    val atkInit: Float,
    val atkCurve: String,
    val ascAtk: List<Float>,
    val subStat: StatType? = null,
    val subInit: Float = 0f,
    val subCurve: String = "",
    val effects: List<Effect> = emptyList()
) {
    lateinit var catalogName: Any
    val maxLevel: Int = if (rarity <= 2) 70 else 90
    var level by mutableStateOf(maxLevel)
    var promoted by mutableStateOf(false)
    var refinement by mutableStateOf(1)

    var ascension: Int = 0
        get() = Ascension.of(level, promoted, maxLevel)

    /** Icono que corresponde al nivel/ascensión actuales. */
    val currentIconId: Int
        get() = if (ascension >= AWAKEN_ASCENSION) awakenIconId else iconId

    /** ATQ base al nivel y ascensión actuales. */
    val baseAtk: Float
        get() = atkInit * WeaponCurves.value(atkCurve, level) + ascAtk.getOrElse(ascension) { 0f }

    /** Valor de la estadística secundaria al nivel actual (en las unidades de la app). */
    val subValue: Float
        get() = if (subStat == null) 0f else subInit * WeaponCurves.value(subCurve, level)

    companion object {
        const val AWAKEN_ASCENSION = 2
    }
}
