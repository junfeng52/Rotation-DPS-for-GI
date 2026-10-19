package com.github.junfeng52.rotationdpsforgi.model

import com.github.junfeng52.rotationdpsforgi.attribute.StatType
import java.util.EnumMap

data class Stats(val values: MutableMap<StatType, Float> = mutableMapOf()) {
    operator fun get(type: StatType): Float = values[type] ?: 0.0F
    operator fun set(type: StatType, value: Float) {
        values[type] = value
    }

    operator fun plus(other: Stats): Stats {
        for (type in this.values.keys) {
            this[type] += other[type]
        }
        for (type in other.values.keys) {
            this[type] += other[type]
        }
        return this
    }

    fun add() {

    }

}