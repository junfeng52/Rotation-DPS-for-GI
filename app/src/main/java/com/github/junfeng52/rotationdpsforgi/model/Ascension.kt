package com.github.junfeng52.rotationdpsforgi.model

/** Ascensión automática a partir del nivel. En los niveles límite (20, 40, 50, 60, 70, 80) el jugador indica si está ascendido. */
object Ascension {
    private val caps = intArrayOf(20, 40, 50, 60, 70, 80)

    /** True si, a este nivel, puede estar con o sin ascender. */
    fun isAmbiguous(level: Int, max: Int = 90): Boolean = level < max && level in caps

    fun of(level: Int, promoted: Boolean, max: Int = 90): Int {
        var asc = caps.count { level > it }
        if (isAmbiguous(level, max) && promoted) asc++
        return asc
    }
}
