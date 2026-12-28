package com.github.junfeng52.rotationdpsforgi.persistence

import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import androidx.compose.runtime.snapshots.Snapshot
import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.platform.LocalContext
import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.Artifact
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.EnemyConfig
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.HitSnapshot
import com.github.junfeng52.rotationdpsforgi.model.Reaction
import com.github.junfeng52.rotationdpsforgi.model.RotationHit
import com.github.junfeng52.rotationdpsforgi.model.SavedRotation
import com.github.junfeng52.rotationdpsforgi.model.ScalingStat
import com.github.junfeng52.rotationdpsforgi.model.Stats
import com.github.junfeng52.rotationdpsforgi.model.weapons.WeaponCatalog
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.drop
import org.json.JSONArray
import org.json.JSONObject

/** Replace: borra los datos actuales y deja los del archivo. Merge: actualiza solo los personajes del archivo. */
enum class ImportMode { Replace, Merge }

class ImportResult(val ok: Boolean, val message: String)

/** Guarda y restaura todo el estado en SharedPreferences como JSON. */
object Persistence {
    private const val PREFS = "rotation_dps"
    private const val KEY = "state"
    private var loaded = false

    fun loadOnce(ctx: Context) {
        if (loaded) return
        loaded = true
        val text = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, null) ?: return
        runCatching { decode(JSONObject(text)) }
    }

    fun write(ctx: Context, json: String) {
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString(KEY, json).apply()
    }

    private fun Character.isPristine() = level == 90 && !promoted && constelacion == 0 && rotationSeconds == 20f &&
        rotation.isEmpty() && artifacts.artifactsMap.isEmpty() && buffs.isDefault() &&
        currentWeapon.rarity == 1 && currentWeapon.level == currentWeapon.maxLevel && !currentWeapon.promoted &&
        currentWeapon.refinement == 1 && talentLevels.isEmpty() && toggledEffects.isEmpty() && savedRotations.isEmpty()

    // ---------- exportar / importar ----------
    private const val FORMAT = "rotation-dps-for-gi"
    private const val FORMAT_VERSION = 1

    /** Todo el estado en un JSON legible, con marca de formato y versión para poder validarlo al importar. */
    fun exportJson(): String {
        val root = JSONObject(encode())
        root.put("format", FORMAT).put("version", FORMAT_VERSION).put("exportedAt", System.currentTimeMillis())
        return root.toString(2)
    }

    /** Devuelve a un personaje a su estado inicial (el mismo que [isPristine]). */
    private fun resetChar(c: Character) {
        c.level = 90
        c.promoted = false
        c.constelacion = 0
        c.rotationSeconds = 20f
        c.talentLevels.clear()
        c.toggledEffects.clear()
        c.savedRotations.clear()
        c.rotation.clear()
        c.artifacts.artifactsMap.clear()
        c.currentWeapon = WeaponCatalog.default(c.weaponType)
        c.buffs.atkPct = 0f; c.buffs.atkFlat = 0f; c.buffs.dmgBonus = 0f; c.buffs.critRate = 0f
        c.buffs.critDmg = 0f; c.buffs.reactionBonus = 0f; c.buffs.defReduction = 0f; c.buffs.defIgnore = 0f; c.buffs.resShred = 0f
    }

    private fun applyState(root: JSONObject, mode: ImportMode) {
        if (mode == ImportMode.Replace) {
            globalConfig.listCharacters.forEach { resetChar(it) }
            for (i in 1..3) globalConfig.currentTeam[i] = null
        }
        decode(root, includeGlobals = mode == ImportMode.Replace)
    }

    /**
     * Importa un JSON exportado con [exportJson] (también acepta el guardado interno antiguo, sin marca de formato).
     * Se valida antes de tocar nada; si algo falla a mitad, se restaura el estado anterior.
     */
    fun importFrom(ctx: Context, text: String, mode: ImportMode): ImportResult {
        val root = runCatching { JSONObject(text) }.getOrNull()
            ?: return ImportResult(false, "El archivo no es un JSON válido.")
        if (root.has("format") && root.optString("format") != FORMAT)
            return ImportResult(false, "El archivo no pertenece a esta aplicación.")
        if (root.optInt("version", FORMAT_VERSION) > FORMAT_VERSION)
            return ImportResult(false, "El archivo se creó con una versión más nueva de la app.")
        val chars = root.optJSONObject("characters")
            ?: return ImportResult(false, "El archivo no contiene datos de personajes.")

        val total = chars.length()
        val known = chars.keys().asSequence().count { globalConfig.getCharacterByName(it) != null }
        val backup = encode()
        return try {
            applyState(root, mode)
            write(ctx, encode())
            val skipped = total - known
            ImportResult(
                true,
                "Importación completada: $known personaje(s)" +
                    if (skipped > 0) " (se ignoraron $skipped que ya no existen en la app)." else "."
            )
        } catch (e: Exception) {
            runCatching { applyState(JSONObject(backup), ImportMode.Replace) }
            ImportResult(false, "El archivo está dañado; no se ha aplicado ningún cambio.")
        }
    }

    // ---------- encode ----------
    fun encode(): String {
        val root = JSONObject()
        root.put("current", globalConfig.currentCharacter.name)
        root.put("team", JSONArray(globalConfig.currentTeam.map { it?.name ?: "" }))
        root.put("enemyLevel", EnemyConfig.level.toDouble())
        root.put("enemyRes", EnemyConfig.res.toDouble())
        val chars = JSONObject()
        globalConfig.listCharacters.filterNot { it.isPristine() }.forEach { chars.put(it.name, encodeChar(it)) }
        root.put("characters", chars)
        return root.toString()
    }

    private fun statsJson(s: Stats) = JSONObject().also { o -> s.values.forEach { (k, v) -> o.put(k.name, v.toDouble()) } }

    private fun snapshotJson(h: HitSnapshot) = JSONObject().put("name", h.name).put("mult", h.multiplier.toDouble())
        .put("scaling", h.scaling.name).put("element", h.element.name).put("reaction", h.reaction.name)
        .put("count", h.count.toDouble()).put("flat", h.flat.toDouble()).put("kind", h.kind.name)
        .put("ref", h.ref ?: "").put("owner", h.owner)

    private fun encodeChar(c: Character): JSONObject {
        val w = c.currentWeapon
        val b = c.buffs
        return JSONObject()
            .put("level", c.level).put("promoted", c.promoted).put("constelacion", c.constelacion)
            .put("seconds", c.rotationSeconds.toDouble())
            .put("talents", JSONObject().also { o -> c.talentLevels.forEach { (k, v) -> o.put(k.name, v) } })
            .put("toggled", JSONArray(c.toggledEffects.toList()))
            .put("saved", JSONArray(c.savedRotations.map { s ->
                JSONObject().put("name", s.name).put("seconds", s.seconds.toDouble())
                    .put("hits", JSONArray(s.hits.map { snapshotJson(it) }))
            }))
            .put("weapon", JSONObject().put("key", w.key).put("level", w.level).put("promoted", w.promoted).put("refine", w.refinement))
            .put("buffs", JSONObject().put("atkPct", b.atkPct.toDouble()).put("atkFlat", b.atkFlat.toDouble())
                .put("dmgBonus", b.dmgBonus.toDouble()).put("critRate", b.critRate.toDouble())
                .put("critDmg", b.critDmg.toDouble()).put("reactionBonus", b.reactionBonus.toDouble())
                .put("defReduction", b.defReduction.toDouble()).put("defIgnore", b.defIgnore.toDouble()).put("resShred", b.resShred.toDouble()))
            .put("hits", JSONArray(c.rotation.map { snapshotJson(HitSnapshot(it.name, it.multiplier, it.scaling, it.element, it.reaction, it.count, it.flat, it.kind, it.ref, it.owner)) }))
            .put("artifacts", JSONArray(c.artifacts.artifactsMap.values.map { a ->
                JSONObject().put("type", a.type.name).put("set", a.set).put("main", statsJson(a.mainStats)).put("sub", statsJson(a.subStats)).put("level", a.level)
            }))
    }

    // ---------- decode ----------
    private inline fun <reified T : Enum<T>> enumOrNull(s: String?): T? =
        s?.takeIf { it.isNotEmpty() }?.let { runCatching { enumValueOf<T>(it) }.getOrNull() }

    private fun statsFrom(o: JSONObject?): Stats {
        val m = mutableStateMapOf<StatType, Float>()
        o?.keys()?.forEach { k -> enumOrNull<StatType>(k)?.let { m[it] = o.optDouble(k, 0.0).toFloat() } }
        return Stats(m)
    }

    private fun snapshotFrom(h: JSONObject, c: Character) = HitSnapshot(
        h.optString("name", "Golpe"), h.optDouble("mult", 100.0).toFloat(),
        enumOrNull<ScalingStat>(h.optString("scaling")) ?: ScalingStat.Atk,
        enumOrNull<ElementType>(h.optString("element")) ?: c.element,
        enumOrNull<Reaction>(h.optString("reaction")) ?: Reaction.None,
        h.optDouble("count", 1.0).toFloat(), h.optDouble("flat", 0.0).toFloat(),
        enumOrNull<HitKind>(h.optString("kind")) ?: HitKind.Other,
        h.optString("ref").takeIf { it.isNotEmpty() }, h.optString("owner")
    )

    /** [includeGlobals] = false aplica solo los personajes (no el enemigo, ni el principal, ni el equipo). */
    private fun decode(root: JSONObject, includeGlobals: Boolean = true) {
        if (includeGlobals) {
            EnemyConfig.level = root.optDouble("enemyLevel", 90.0).toFloat()
            EnemyConfig.res = root.optDouble("enemyRes", 10.0).toFloat()
        }
        val chars = root.optJSONObject("characters")
        chars?.keys()?.forEach { name -> globalConfig.getCharacterByName(name)?.let { decodeChar(it, chars.getJSONObject(name)) } }
        if (!includeGlobals) return
        globalConfig.getCharacterByName(root.optString("current"))?.let { globalConfig.currentCharacter = it }
        root.optJSONArray("team")?.let { arr ->
            for (i in 1..3) {
                val c = if (i < arr.length()) globalConfig.getCharacterByName(arr.optString(i)) else null
                // sin repetidos
                globalConfig.currentTeam[i] = c?.takeIf { cand -> (0 until i).none { globalConfig.getCharacterTeam(it) == cand } }
            }
        }
    }

    private fun decodeChar(c: Character, o: JSONObject) {
        c.level = o.optInt("level", 90).coerceIn(1, 90)
        c.promoted = o.optBoolean("promoted", false)
        c.constelacion = o.optInt("constelacion", c.constelacion).coerceIn(0, 6)
        c.rotationSeconds = o.optDouble("seconds", 20.0).toFloat()
        c.talentLevels.clear()
        o.optJSONObject("talents")?.let { t ->
            t.keys().forEach { k -> enumOrNull<HitKind>(k)?.let { c.talentLevels[it] = t.optInt(k, 1) } }
        }
        c.toggledEffects.clear()
        o.optJSONArray("toggled")?.let { arr -> for (i in 0 until arr.length()) c.toggledEffects.add(arr.getString(i)) }
        c.savedRotations.clear()
        o.optJSONArray("saved")?.let { arr ->
            for (i in 0 until arr.length()) {
                val s = arr.getJSONObject(i)
                val hs = s.optJSONArray("hits")
                val hits = if (hs == null) emptyList() else (0 until hs.length()).map { snapshotFrom(hs.getJSONObject(it), c) }
                c.savedRotations.add(SavedRotation(s.optString("name", "Rotación"), s.optDouble("seconds", 20.0).toFloat(), hits))
            }
        }
        o.optJSONObject("weapon")?.let { w ->
            WeaponCatalog.byKey(w.optString("key"))?.create()?.let { weapon ->
                weapon.level = w.optInt("level", weapon.maxLevel).coerceIn(1, weapon.maxLevel)
                weapon.promoted = w.optBoolean("promoted", false)
                weapon.refinement = w.optInt("refine", 1).coerceIn(1, 5)
                c.currentWeapon = weapon
            }
        }
        o.optJSONObject("buffs")?.let { b ->
            c.buffs.atkPct = b.optDouble("atkPct", 0.0).toFloat()
            c.buffs.atkFlat = b.optDouble("atkFlat", 0.0).toFloat()
            c.buffs.dmgBonus = b.optDouble("dmgBonus", 0.0).toFloat()
            c.buffs.critRate = b.optDouble("critRate", 0.0).toFloat()
            c.buffs.critDmg = b.optDouble("critDmg", 0.0).toFloat()
            c.buffs.reactionBonus = b.optDouble("reactionBonus", 0.0).toFloat()
            c.buffs.defReduction = b.optDouble("defReduction", 0.0).toFloat()
            c.buffs.defIgnore = b.optDouble("defIgnore", 0.0).toFloat()
            c.buffs.resShred = b.optDouble("resShred", 0.0).toFloat()
        }
        c.rotation.clear()
        o.optJSONArray("hits")?.let { arr ->
            for (i in 0 until arr.length()) {
                val s = snapshotFrom(arr.getJSONObject(i), c)
                c.rotation.add(RotationHit(s.name, s.multiplier, s.scaling, s.element, s.reaction, s.count, s.flat, s.kind, s.ref, s.owner))
            }
        }
        c.artifacts.artifactsMap.clear()
        o.optJSONArray("artifacts")?.let { arr ->
            for (i in 0 until arr.length()) {
                val a = arr.getJSONObject(i)
                val type = enumOrNull<ArtifactType>(a.optString("type")) ?: continue
                c.artifacts.add(Artifact(type, statsFrom(a.optJSONObject("main")), statsFrom(a.optJSONObject("sub")), a.optString("set"), a.optInt("level", 20).coerceIn(0, 20)))
            }
        }
    }
}

/**
 * Guarda automáticamente. Antes se serializaba TODA la partida en el hilo principal cada vez que cambiaba cualquier estado
 * (y eso pasa muchas veces por segundo al escribir, arrastrar o desplazar). Ahora solo se anota que ha habido un cambio,
 * se espera a que pasen 500 ms sin más cambios y se serializa en segundo plano sobre una copia consistente del estado.
 */
@Composable
fun PersistenceEffect() {
    val ctx = LocalContext.current.applicationContext
    LaunchedEffect(Unit) {
        val changes = Channel<Unit>(Channel.CONFLATED)
        val handle = Snapshot.registerGlobalWriteObserver { changes.trySend(Unit) }
        var last: String? = withContext(Dispatchers.Default) { snapshotEncode() }
        try {
            for (signal in changes) {
                delay(500)
                while (changes.tryReceive().isSuccess) { /* cambios durante la espera: se guardan todos juntos */ }
                val json = withContext(Dispatchers.Default) { snapshotEncode() }
                if (json != last) {
                    last = json
                    withContext(Dispatchers.IO) { Persistence.write(ctx, json) }
                }
            }
        } finally {
            handle.dispose()
        }
    }
}

/** Serializa la partida leyendo un instante consistente del estado (permite hacerlo fuera del hilo principal). */
private fun snapshotEncode(): String {
    val snap = Snapshot.takeSnapshot()
    try {
        return snap.enter { Persistence.encode() }
    } finally {
        snap.dispose()
    }
}
