package com.github.junfeng52.rotationdpsforgi.model

import android.content.Context
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import org.json.JSONArray
import org.json.JSONObject

class LevelStats(val level: Int, val asc: Int, val hp: Float, val atk: Float, val def: Float)
class WeaponLevel(val level: Int, val asc: Int, val atk: Float, val secondary: Float)

class TalentHit(
    val name: String, val scaling: ScalingStat, val element: ElementType?, val kind: HitKind,
    val multipliers: List<Float>, val reaction: Reaction
) {
    /** Multiplicador (%) para el nivel de talento dado (1..n). */
    fun mult(level: Int): Float = multipliers.getOrElse(level - 1) { multipliers.lastOrNull() ?: 0f }
}

class Talent(val name: String, val hits: List<TalentHit>)

/** Bonificación. [stat] es un StatType o: DmgBonus, ResShred, DefReduction, ReactionBonus. */
class Effect(
    val name: String, val stat: String, val values: List<Float>,
    val appliesTo: HitKind = HitKind.All, val minConst: Int = 0, val minAsc: Int = 0,
    val defaultOn: Boolean = true
) {
    fun valueAt(refine: Int): Float = values.getOrElse(refine - 1) { values.lastOrNull() ?: 0f }
}

/** Multiplicadores por nivel (índice = nivel - 1) compartidos por todos los personajes de una rareza. */
class LevelCurve(val hp: List<Float>, val atk: List<Float>, val def: List<Float>)

class CharacterData(
    val name: String, val rarity: Int, val base: Triple<Float, Float, Float>?,
    val ascHp: List<Float>, val ascAtk: List<Float>, val ascDef: List<Float>,
    val levels: List<LevelStats>, val ascStat: StatType?, val ascValues: List<Float>,
    val talents: List<Talent>, val effects: List<Effect>, val goodKey: String = ""
) {
    /**
     * Estadísticas base al nivel/ascensión dados: una fila explícita de "levels" si existe;
     * si no, base (nivel 1) × curva de la rareza + bono plano de ascensión.
     */
    fun statsFor(level: Int, asc: Int): LevelStats? {
        levels.firstOrNull { it.level == level && it.asc == asc }?.let { return it }
        val b = base ?: return null
        val curve = GameData.curves[rarity] ?: return null
        val hp = curve.hp.getOrNull(level - 1) ?: return null
        val atk = curve.atk.getOrNull(level - 1) ?: return null
        val def = curve.def.getOrNull(level - 1) ?: return null
        return LevelStats(
            level, asc,
            b.first * hp + ascHp.getOrElse(asc) { 0f },
            b.second * atk + ascAtk.getOrElse(asc) { 0f },
            b.third * def + ascDef.getOrElse(asc) { 0f }
        )
    }
}

class WeaponData(
    val name: String, val type: WeaponType?, val baseAtk: Float, val secondaryStat: StatType?,
    val secondaryValue: Float, val levels: List<WeaponLevel>, val effects: List<Effect>,
    val rarity: Int = 0, val atkInit: Float = 0f, val atkCurve: String = "",
    val ascAtk: List<Float> = emptyList(), val statInit: Float = 0f, val statCurve: String = ""
) {
    val maxAsc: Int get() = (ascAtk.size - 1).coerceAtLeast(0)
    val maxLevel: Int get() = listOf(20, 40, 50, 60, 70, 80, 90).getOrElse(maxAsc) { 90 }

    /** Fila explícita de "levels" si existe; si no, valor inicial × curva del nivel + bono de ascensión. */
    fun levelFor(level: Int, asc: Int): WeaponLevel? {
        levels.firstOrNull { it.level == level && it.asc == asc }?.let { return it }
        val m = GameData.weaponCurves[atkCurve]?.getOrNull(level - 1) ?: return null
        val sec = GameData.weaponCurves[statCurve]?.getOrNull(level - 1)?.let { statInit * it } ?: secondaryValue
        return WeaponLevel(level, asc, atkInit * m + ascAtk.getOrElse(asc) { 0f }, sec)
    }
}

class ArtifactSetData(val name: String, val twoPiece: List<Effect>, val fourPiece: List<Effect>)

private inline fun <reified T : Enum<T>> enumOf(s: String?): T? =
    s?.takeIf { it.isNotEmpty() }?.let { runCatching { enumValueOf<T>(it) }.getOrNull() }

private fun JSONObject.floats(key: String): List<Float> = when (val v = opt(key)) {
    is JSONArray -> (0 until v.length()).map { v.optDouble(it, 0.0).toFloat() }
    is Number -> listOf(v.toFloat())
    else -> emptyList()
}

private fun <T> JSONArray?.mapObjects(f: (JSONObject) -> T): List<T> =
    if (this == null) emptyList() else (0 until length()).mapNotNull { runCatching { f(getJSONObject(it)) }.getOrNull() }

private fun parseEffects(arr: JSONArray?): List<Effect> = arr.mapObjects { o ->
    Effect(
        name = o.optString("name"), stat = o.optString("stat"), values = o.floats("value"),
        appliesTo = enumOf<HitKind>(o.optString("appliesTo")) ?: HitKind.All,
        minConst = o.optInt("minConst", 0), minAsc = o.optInt("minAsc", 0),
        defaultOn = o.optBoolean("defaultOn", true)
    )
}

// Datos del juego cargados desde assets/data/*.json (ver GUIA_DE_DATOS.md).
object GameData {
    var characters: Map<String, CharacterData> = emptyMap(); private set
    var weapons: List<WeaponData> = emptyList(); private set
    var sets: List<ArtifactSetData> = emptyList(); private set
    var curves: Map<Int, LevelCurve> = emptyMap(); private set
    var weaponCurves: Map<String, List<Float>> = emptyMap(); private set

    fun character(name: String): CharacterData? = characters[name]
    fun weapon(name: String): WeaponData? = weapons.firstOrNull { it.name == name }

    private fun readArray(ctx: Context, file: String): JSONArray? = runCatching {
        JSONArray(ctx.assets.open("data/$file").bufferedReader().use { it.readText() })
    }.getOrNull()

    private fun readObject(ctx: Context, file: String): JSONObject? = runCatching {
        JSONObject(ctx.assets.open("data/$file").bufferedReader().use { it.readText() })
    }.getOrNull()

    fun load(ctx: Context) {
        ArtifactTables.load(ctx)
        readObject(ctx, "weapon_curves.json")?.let { o ->
            weaponCurves = o.keys().asSequence().associateWith { k -> o.floats(k) }
        }
        readObject(ctx, "level_curves.json")?.let { o ->
            curves = listOf(4, 5).mapNotNull { r ->
                o.optJSONObject("$r")?.let { c -> r to LevelCurve(c.floats("hp"), c.floats("atk"), c.floats("def")) }
            }.toMap()
        }
        readArray(ctx, "characters.json")?.let { arr ->
            characters = arr.mapObjects { o ->
                CharacterData(
                    name = o.getString("name"),
                    rarity = o.optInt("rarity", 0),
                    base = o.optDouble("baseHp", 0.0).toFloat().let { bh ->
                        if (bh > 0f) Triple(bh, o.optDouble("baseAtk", 0.0).toFloat(), o.optDouble("baseDef", 0.0).toFloat()) else null
                    },
                    ascHp = o.floats("ascHp"), ascAtk = o.floats("ascAtk"), ascDef = o.floats("ascDef"),
                    levels = o.optJSONArray("levels").mapObjects {
                        LevelStats(it.optInt("level"), it.optInt("asc"), it.optDouble("hp", 0.0).toFloat(),
                            it.optDouble("atk", 0.0).toFloat(), it.optDouble("def", 0.0).toFloat())
                    },
                    ascStat = enumOf<StatType>(o.optString("ascStat")),
                    ascValues = o.floats("ascValues"),
                    talents = o.optJSONArray("talents").mapObjects { t ->
                        Talent(t.optString("name"), t.optJSONArray("hits").mapObjects { h ->
                            TalentHit(
                                name = h.optString("name"),
                                scaling = enumOf<ScalingStat>(h.optString("scaling")) ?: ScalingStat.Atk,
                                element = enumOf<ElementType>(h.optString("element")),
                                kind = enumOf<HitKind>(h.optString("kind")) ?: HitKind.Other,
                                multipliers = h.floats("mult"),
                                reaction = enumOf<Reaction>(h.optString("reaction")) ?: Reaction.None
                            )
                        })
                    },
                    effects = parseEffects(o.optJSONArray("effects")),
                    goodKey = o.optString("goodKey")
                )
            }.associateBy { it.name }
        }
        readArray(ctx, "weapons.json")?.let { arr ->
            weapons = arr.mapObjects { o ->
                WeaponData(
                    name = o.getString("name"), type = enumOf<WeaponType>(o.optString("type")),
                    baseAtk = o.optDouble("baseAtk", 0.0).toFloat(),
                    secondaryStat = enumOf<StatType>(o.optString("stat")),
                    secondaryValue = o.optDouble("value", 0.0).toFloat(),
                    rarity = o.optInt("rarity", 0),
                    atkInit = o.optDouble("atkInit", 0.0).toFloat(), atkCurve = o.optString("atkCurve"),
                    ascAtk = o.floats("ascAtk"),
                    statInit = o.optDouble("statInit", 0.0).toFloat(), statCurve = o.optString("statCurve"),
                    levels = o.optJSONArray("levels").mapObjects {
                        WeaponLevel(it.optInt("level"), it.optInt("asc"), it.optDouble("atk", 0.0).toFloat(),
                            it.optDouble("secondary", 0.0).toFloat())
                    },
                    effects = parseEffects(o.optJSONArray("effects"))
                )
            }
        }
        readArray(ctx, "artifact_sets.json")?.let { arr ->
            sets = arr.mapObjects { o ->
                ArtifactSetData(o.getString("name"), parseEffects(o.optJSONArray("twoPiece")), parseEffects(o.optJSONArray("fourPiece")))
            }
        }
    }
}
