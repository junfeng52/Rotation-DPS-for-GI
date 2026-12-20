package com.github.junfeng52.rotationdpsforgi.model

import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import kotlin.math.roundToInt

/**
 * Valor de la estadística principal de un artefacto según su nivel (0–20).
 * Usa las tablas de datos del juego si están cargadas; si no, interpola entre el valor
 * del nivel 0 y el del nivel 20 de un artefacto de 5★ (la subida en Genshin es lineal por nivel).
 */
object ArtifactMain {
    const val MAX_LEVEL = 20

    /** (valor a nivel 0, valor a nivel 20) de un artefacto de 5★. */
    private val range5 = mapOf(
        StatType.Hp to (717f to 4780f),
        StatType.Atk to (47f to 311f),
        StatType.HpPer to (7.0f to 46.6f),
        StatType.AtkPer to (7.0f to 46.6f),
        StatType.DefPer to (8.7f to 58.3f),
        StatType.ER to (7.8f to 51.8f),
        StatType.EM to (28f to 187f),
        StatType.CritRate to (4.7f to 31.1f),
        StatType.CritDMG to (9.3f to 62.2f),
        StatType.HealingBonus to (5.4f to 35.9f),
        StatType.PhysicalDMG to (8.7f to 58.3f),
        StatType.PyroDMG to (7.0f to 46.6f),
        StatType.HydroDMG to (7.0f to 46.6f),
        StatType.ElectroDMG to (7.0f to 46.6f),
        StatType.CryoDMG to (7.0f to 46.6f),
        StatType.DendroDMG to (7.0f to 46.6f),
        StatType.AnemoDMG to (7.0f to 46.6f),
        StatType.GeoDMG to (7.0f to 46.6f)
    )

    /** Valor máximo de una tirada de subestadística de 5★ (por si las tablas de datos no están cargadas). */
    private val maxRoll5 = mapOf(
        StatType.Hp to 298.75f, StatType.Atk to 19.45f, StatType.Def to 23.15f,
        StatType.HpPer to 5.83f, StatType.AtkPer to 5.83f, StatType.DefPer to 7.29f,
        StatType.ER to 6.48f, StatType.EM to 23.31f, StatType.CritRate to 3.89f, StatType.CritDMG to 7.77f
    )

    fun maxRoll(stat: StatType): Float {
        val t = ArtifactTables.maxSub(stat)
        return if (t > 1f) t else maxRoll5[stat] ?: 1f
    }

    private val flat = setOf(StatType.Hp, StatType.Atk, StatType.Def, StatType.EM)

    fun value(stat: StatType, level: Int, rarity: Int = 5): Float {
        val lv = level.coerceIn(0, MAX_LEVEL)
        val table = ArtifactTables.mainValue(rarity, stat, lv)
        val raw = if (table > 0f) table else {
            val (a, b) = range5[stat] ?: return 0f
            a + (b - a) * lv / MAX_LEVEL
        }
        return if (stat in flat) raw.roundToInt().toFloat() else (raw * 10f).roundToInt() / 10f
    }
}
