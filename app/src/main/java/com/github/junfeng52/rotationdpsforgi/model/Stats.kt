package com.github.junfeng52.rotationdpsforgi.model

import androidx.compose.runtime.mutableStateMapOf
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType

/** Conjunto de estadísticas. Por defecto usa un mapa observable por Compose. */
data class Stats(val values: MutableMap<StatType, Float> = mutableStateMapOf()) {
    operator fun get(type: StatType): Float = values[type] ?: 0.0F
    operator fun set(type: StatType, value: Float) {
        values[type] = value
    }

    /** Suma sin modificar ninguno de los dos operandos. */
    operator fun plus(other: Stats): Stats {
        val result = Stats(HashMap(values))
        for ((type, value) in other.values) result[type] = result[type] + value
        return result
    }
}
