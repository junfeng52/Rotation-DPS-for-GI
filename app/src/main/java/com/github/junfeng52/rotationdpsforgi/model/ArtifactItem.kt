package com.github.junfeng52.rotationdpsforgi.model

import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import org.json.JSONObject

/** Una subestadística (valor en las unidades de la app: % para porcentajes, número para planos). */
data class SubStat(val stat: StatType, val value: Float)

/** Artefacto del inventario. Inmutable: para editarlo se reemplaza con copy(). */
data class ArtifactItem(
    val id: Int,
    val set: String,
    val slot: ArtifactType,
    val rarity: Int,
    val level: Int,
    val main: StatType,
    val subs: List<SubStat>,
    val location: String = "",
    val lock: Boolean = false
) {
    val mainValue: Float get() = ArtifactTables.mainValue(rarity, main, level)

    /** Imagen de la pieza según su conjunto (null si no existe esa pieza en el conjunto). */
    val imageId: Int? get() = ArtifactSetImages.of(set, slot)

    /** Valor crítico: 2 × prob. crit. + daño crit. */
    val critValue: Float
        get() = subs.sumOf { s ->
            when (s.stat) { StatType.CritRate -> 2.0 * s.value; StatType.CritDMG -> s.value.toDouble(); else -> 0.0 }
        }.toFloat() + when (main) { StatType.CritRate -> 0f; else -> 0f }

    /** Tiradas equivalentes de 5★ (suma de valor / valor máximo de una tirada). */
    val rollEquivalent: Float get() = subs.sumOf { (it.value / ArtifactTables.maxSub(it.stat)).toDouble() }.toFloat()

    /** Vector de estadísticas (principal + subs) para el optimizador. */
    fun statVector(size: Int): FloatArray {
        val v = FloatArray(size)
        v[main.ordinal] += mainValue
        subs.forEach { v[it.stat.ordinal] += it.value }
        return v
    }

    fun toArtifact(): Artifact {
        val sub = mutableStateMapOf<StatType, Float>()
        subs.forEach { sub[it.stat] = (sub[it.stat] ?: 0f) + it.value }
        return Artifact(slot, Stats(mutableStateMapOf(main to mainValue)), Stats(sub), set, level.coerceIn(0, 20))
    }
}

/** Tablas de valores de artefactos (datamine de Genshin Optimizer). */
object ArtifactTables {
    private var mainT: Map<Int, Map<String, List<Float>>> = emptyMap()
    private var subT: Map<Int, Map<String, List<Float>>> = emptyMap()

    private val keyByStat = mapOf(
        StatType.Hp to "hp", StatType.HpPer to "hp_", StatType.Atk to "atk", StatType.AtkPer to "atk_",
        StatType.Def to "def", StatType.DefPer to "def_", StatType.CritRate to "critRate_",
        StatType.CritDMG to "critDMG_", StatType.EM to "eleMas", StatType.ER to "enerRech_",
        StatType.HealingBonus to "heal_", StatType.PhysicalDMG to "physical_dmg_",
        StatType.AnemoDMG to "anemo_dmg_", StatType.CryoDMG to "cryo_dmg_", StatType.ElectroDMG to "electro_dmg_",
        StatType.GeoDMG to "geo_dmg_", StatType.HydroDMG to "hydro_dmg_", StatType.PyroDMG to "pyro_dmg_",
        StatType.DendroDMG to "dendro_dmg_"
    )
    private val statByKey = keyByStat.entries.associate { it.value to it.key }
    private val flat = setOf(StatType.Hp, StatType.Atk, StatType.Def, StatType.EM)

    fun keyOf(stat: StatType): String = keyByStat[stat] ?: stat.name
    fun statOf(key: String): StatType? = statByKey[key]

    private fun read(ctx: Context, file: String): Map<Int, Map<String, List<Float>>> = runCatching {
        val o = JSONObject(ctx.assets.open("data/$file").bufferedReader().use { it.readText() })
        o.keys().asSequence().associate { r ->
            val s = o.getJSONObject(r)
            r.toInt() to s.keys().asSequence().associateWith { k ->
                val a = s.getJSONArray(k); (0 until a.length()).map { a.getDouble(it).toFloat() }
            }
        }
    }.getOrDefault(emptyMap())

    fun load(ctx: Context) {
        mainT = read(ctx, "artifact_main.json")
        subT = read(ctx, "artifact_sub.json")
    }

    private fun scale(stat: StatType, v: Float) = if (stat in flat) v else v * 100f

    fun mainValue(rarity: Int, stat: StatType, level: Int): Float =
        mainT[rarity]?.get(keyOf(stat))?.getOrNull(level)?.let { scale(stat, it) } ?: 0f

    /** Valores posibles de una tirada (de menor a mayor). */
    fun subTiers(rarity: Int, stat: StatType): List<Float> =
        subT[rarity]?.get(keyOf(stat))?.map { scale(stat, it) } ?: emptyList()

    fun maxSub(stat: StatType, rarity: Int = 5): Float = subTiers(rarity, stat).maxOrNull() ?: 1f
    fun avgSub(stat: StatType, rarity: Int = 5): Float = subTiers(rarity, stat).average().toFloat().takeIf { !it.isNaN() } ?: 0f

    val subStatTypes = listOf(
        StatType.Hp, StatType.HpPer, StatType.Atk, StatType.AtkPer, StatType.Def, StatType.DefPer,
        StatType.CritRate, StatType.CritDMG, StatType.EM, StatType.ER
    )

    fun mainOptions(slot: ArtifactType): List<StatType> = when (slot) {
        ArtifactType.Flower -> listOf(StatType.Hp)
        ArtifactType.Feather -> listOf(StatType.Atk)
        ArtifactType.Timepiece -> listOf(StatType.HpPer, StatType.AtkPer, StatType.DefPer, StatType.EM, StatType.ER)
        ArtifactType.Goblet -> listOf(
            StatType.HpPer, StatType.AtkPer, StatType.DefPer, StatType.EM, StatType.PhysicalDMG, StatType.AnemoDMG,
            StatType.GeoDMG, StatType.ElectroDMG, StatType.HydroDMG, StatType.PyroDMG, StatType.CryoDMG, StatType.DendroDMG
        )
        ArtifactType.Headgear -> listOf(
            StatType.HpPer, StatType.AtkPer, StatType.DefPer, StatType.EM,
            StatType.CritRate, StatType.CritDMG, StatType.HealingBonus
        )
    }
}

/** Inventario de artefactos. */
object Inventory {
    val items = mutableStateListOf<ArtifactItem>()
    var nextId = 1

    fun add(item: ArtifactItem): ArtifactItem {
        val withId = item.copy(id = nextId++)
        items.add(withId)
        return withId
    }

    fun replace(item: ArtifactItem) {
        val i = items.indexOfFirst { it.id == item.id }
        if (i >= 0) items[i] = item
    }

    fun remove(item: ArtifactItem) {
        items.removeAll { it.id == item.id }
    }

    /** Equipa un artefacto a un personaje (sustituye la pieza de su hueco y la quita de quien la tuviera). */
    fun equip(item: ArtifactItem, c: Character, others: (String) -> Character?) {
        val prev = items.firstOrNull { it.location == c.name && it.slot == item.slot && it.id != item.id }
        if (prev != null) replace(prev.copy(location = ""))
        if (item.location.isNotEmpty() && item.location != c.name) others(item.location)?.artifacts?.remove(item.slot)
        replace(item.copy(location = c.name))
        c.artifacts.add(item.toArtifact())
    }

    fun unequip(item: ArtifactItem, others: (String) -> Character?) {
        if (item.location.isEmpty()) return
        others(item.location)?.artifacts?.remove(item.slot)
        replace(item.copy(location = ""))
    }
}
