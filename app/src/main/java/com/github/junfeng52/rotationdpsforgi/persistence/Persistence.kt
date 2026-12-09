package com.github.junfeng52.rotationdpsforgi.persistence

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
import com.github.junfeng52.rotationdpsforgi.model.ArtifactItem
import com.github.junfeng52.rotationdpsforgi.model.Inventory
import com.github.junfeng52.rotationdpsforgi.model.SubStat
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.HitSnapshot
import com.github.junfeng52.rotationdpsforgi.model.SavedRotation
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.EnemyConfig
import com.github.junfeng52.rotationdpsforgi.model.Reaction
import com.github.junfeng52.rotationdpsforgi.model.RotationHit
import com.github.junfeng52.rotationdpsforgi.model.ScalingStat
import com.github.junfeng52.rotationdpsforgi.model.Stats
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.drop
import org.json.JSONArray
import org.json.JSONObject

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

    private fun Character.isPristine() = level == 1 && ascension == 1 && constelacion == 0 &&
        baseHp == Character.DEFAULT_HP && baseAtk == Character.DEFAULT_ATK && baseDef == Character.DEFAULT_DEF &&
        rotationSeconds == 20f && rotation.isEmpty() && artifacts.artifactsMap.isEmpty() && buffs.isDefault() &&
        currentWeapon.name == currentWeapon.defaultName && currentWeapon.baseAtk == 0f &&
        currentWeapon.secondaryType == null && currentWeapon.secondaryValue == 0f &&
        currentWeapon.catalogName == null && currentWeapon.level == 1 && currentWeapon.ascension == 0 &&
        currentWeapon.refinement == 1 && talentLevels.isEmpty() && toggledEffects.isEmpty() && savedRotations.isEmpty()

    // ---------- encode ----------
    fun encode(): String {
        val root = JSONObject()
        root.put("current", globalConfig.currentCharacter.name)
        root.put("team", JSONArray(globalConfig.currentTeam.map { it?.name ?: "" }))
        root.put("enemyLevel", EnemyConfig.level.toDouble())
        root.put("enemyRes", EnemyConfig.res.toDouble())
        root.put("nextId", Inventory.nextId)
        root.put("inventory", JSONArray(Inventory.items.map { itemJson(it) }))
        val chars = JSONObject()
        globalConfig.listCharacters.filterNot { it.isPristine() }.forEach { chars.put(it.name, encodeChar(it)) }
        root.put("characters", chars)
        return root.toString()
    }

    private fun statsJson(s: Stats) = JSONObject().also { o -> s.values.forEach { (k, v) -> o.put(k.name, v.toDouble()) } }

    private fun encodeChar(c: Character): JSONObject {
        val w = c.currentWeapon
        val b = c.buffs
        return JSONObject()
            .put("level", c.level).put("ascension", c.ascension).put("constelacion", c.constelacion)
            .put("baseHp", c.baseHp.toDouble()).put("baseAtk", c.baseAtk.toDouble()).put("baseDef", c.baseDef.toDouble())
            .put("seconds", c.rotationSeconds.toDouble())
            .put("talents", JSONObject().also { o -> c.talentLevels.forEach { (k, v) -> o.put(k.name, v) } })
            .put("toggled", JSONArray(c.toggledEffects.toList()))
            .put("saved", JSONArray(c.savedRotations.map { s ->
                JSONObject().put("name", s.name).put("seconds", s.seconds.toDouble())
                    .put("hits", JSONArray(s.hits.map { snapshotJson(it) }))
            }))
            .put("weapon", JSONObject().put("name", w.name).put("baseAtk", w.baseAtk.toDouble())
                .put("stat", w.secondaryType?.name ?: "").put("value", w.secondaryValue.toDouble()).put("catalog", w.catalogName ?: "")
                .put("wlevel", w.level).put("wasc", w.ascension).put("refine", w.refinement))
            .put("buffs", JSONObject().put("atkPct", b.atkPct.toDouble()).put("atkFlat", b.atkFlat.toDouble())
                .put("dmgBonus", b.dmgBonus.toDouble()).put("critRate", b.critRate.toDouble())
                .put("critDmg", b.critDmg.toDouble()).put("reactionBonus", b.reactionBonus.toDouble())
                .put("defReduction", b.defReduction.toDouble()).put("resShred", b.resShred.toDouble()))
            .put("hits", JSONArray(c.rotation.map { h ->
                JSONObject().put("name", h.name).put("mult", h.multiplier.toDouble())
                    .put("scaling", h.scaling.name).put("element", h.element.name)
                    .put("reaction", h.reaction.name).put("kind", h.kind.name).put("ref", h.ref ?: "").put("count", h.count.toDouble()).put("flat", h.flat.toDouble())
            }))
            .put("artifacts", JSONArray(c.artifacts.artifactsMap.values.map { a ->
                JSONObject().put("type", a.type.name).put("set", a.set).put("main", statsJson(a.mainStats)).put("sub", statsJson(a.subStats))
            }))
    }

    private fun snapshotJson(h: HitSnapshot) = JSONObject().put("name", h.name).put("mult", h.multiplier.toDouble())
        .put("scaling", h.scaling.name).put("element", h.element.name).put("reaction", h.reaction.name)
        .put("count", h.count.toDouble()).put("flat", h.flat.toDouble()).put("kind", h.kind.name).put("ref", h.ref ?: "")

    private fun itemJson(a: ArtifactItem) = JSONObject().put("id", a.id).put("set", a.set).put("slot", a.slot.name)
        .put("rarity", a.rarity).put("level", a.level).put("main", a.main.name)
        .put("subs", JSONArray(a.subs.map { JSONObject().put("s", it.stat.name).put("v", it.value.toDouble()) }))
        .put("loc", a.location).put("lock", a.lock)

    private fun itemFrom(o: JSONObject): ArtifactItem? {
        val slot = enumOrNull<ArtifactType>(o.optString("slot")) ?: return null
        val main = enumOrNull<StatType>(o.optString("main")) ?: return null
        val sa = o.optJSONArray("subs")
        val subs = if (sa == null) emptyList() else (0 until sa.length()).mapNotNull {
            val s = sa.getJSONObject(it)
            enumOrNull<StatType>(s.optString("s"))?.let { st -> SubStat(st, s.optDouble("v", 0.0).toFloat()) }
        }
        return ArtifactItem(o.optInt("id"), o.optString("set"), slot, o.optInt("rarity", 5), o.optInt("level", 0),
            main, subs, o.optString("loc"), o.optBoolean("lock", false))
    }

    // ---------- decode ----------

    private fun snapshotFrom(h: JSONObject, c: Character) = HitSnapshot(
        h.optString("name", "Golpe"), h.optDouble("mult", 100.0).toFloat(),
        enumOrNull<ScalingStat>(h.optString("scaling")) ?: ScalingStat.Atk,
        enumOrNull<ElementType>(h.optString("element")) ?: c.element,
        enumOrNull<Reaction>(h.optString("reaction")) ?: Reaction.None,
        h.optDouble("count", 1.0).toFloat(), h.optDouble("flat", 0.0).toFloat(),
        enumOrNull<HitKind>(h.optString("kind")) ?: HitKind.Other,
        h.optString("ref").takeIf { it.isNotEmpty() }
    )
    private inline fun <reified T : Enum<T>> enumOrNull(s: String?): T? =
        s?.takeIf { it.isNotEmpty() }?.let { runCatching { enumValueOf<T>(it) }.getOrNull() }

    private fun statsFrom(o: JSONObject?): Stats {
        val m = mutableStateMapOf<StatType, Float>()
        o?.keys()?.forEach { k -> enumOrNull<StatType>(k)?.let { m[it] = o.optDouble(k, 0.0).toFloat() } }
        return Stats(m)
    }

    private fun decode(root: JSONObject) {
        EnemyConfig.level = root.optDouble("enemyLevel", 90.0).toFloat()
        EnemyConfig.res = root.optDouble("enemyRes", 10.0).toFloat()
        Inventory.items.clear()
        root.optJSONArray("inventory")?.let { arr ->
            for (i in 0 until arr.length()) itemFrom(arr.getJSONObject(i))?.let { Inventory.items.add(it) }
        }
        Inventory.nextId = root.optInt("nextId", (Inventory.items.maxOfOrNull { it.id } ?: 0) + 1)
        val chars = root.optJSONObject("characters")
        chars?.keys()?.forEach { name -> globalConfig.getCharacterByName(name)?.let { decodeChar(it, chars.getJSONObject(name)) } }
        globalConfig.getCharacterByName(root.optString("current"))?.let { globalConfig.currentCharacter = it }
        root.optJSONArray("team")?.let { arr ->
            for (i in 1..3) {
                globalConfig.currentTeam[i] = if (i < arr.length()) globalConfig.getCharacterByName(arr.optString(i)) else null
            }
        }
    }

    private fun decodeChar(c: Character, o: JSONObject) {
        c.level = o.optInt("level", c.level)
        c.ascension = o.optInt("ascension", c.ascension)
        c.constelacion = o.optInt("constelacion", c.constelacion)
        c.baseHp = o.optDouble("baseHp", c.baseHp.toDouble()).toFloat()
        c.baseAtk = o.optDouble("baseAtk", c.baseAtk.toDouble()).toFloat()
        c.baseDef = o.optDouble("baseDef", c.baseDef.toDouble()).toFloat()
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
            c.currentWeapon.name = w.optString("name", c.currentWeapon.name)
            c.currentWeapon.baseAtk = w.optDouble("baseAtk", 0.0).toFloat()
            c.currentWeapon.secondaryType = enumOrNull<StatType>(w.optString("stat"))
            c.currentWeapon.secondaryValue = w.optDouble("value", 0.0).toFloat()
            c.currentWeapon.catalogName = w.optString("catalog").takeIf { it.isNotEmpty() }
            c.currentWeapon.level = w.optInt("wlevel", 1)
            c.currentWeapon.ascension = w.optInt("wasc", 0)
            c.currentWeapon.refinement = w.optInt("refine", 1)
        }
        o.optJSONObject("buffs")?.let { b ->
            c.buffs.atkPct = b.optDouble("atkPct", 0.0).toFloat()
            c.buffs.atkFlat = b.optDouble("atkFlat", 0.0).toFloat()
            c.buffs.dmgBonus = b.optDouble("dmgBonus", 0.0).toFloat()
            c.buffs.critRate = b.optDouble("critRate", 0.0).toFloat()
            c.buffs.critDmg = b.optDouble("critDmg", 0.0).toFloat()
            c.buffs.reactionBonus = b.optDouble("reactionBonus", 0.0).toFloat()
            c.buffs.defReduction = b.optDouble("defReduction", 0.0).toFloat()
            c.buffs.resShred = b.optDouble("resShred", 0.0).toFloat()
        }
        c.rotation.clear()
        o.optJSONArray("hits")?.let { arr ->
            for (i in 0 until arr.length()) {
                val h = arr.getJSONObject(i)
                c.rotation.add(RotationHit(
                    name = h.optString("name", "Golpe"),
                    multiplier = h.optDouble("mult", 100.0).toFloat(),
                    scaling = enumOrNull<ScalingStat>(h.optString("scaling")) ?: ScalingStat.Atk,
                    element = enumOrNull<ElementType>(h.optString("element")) ?: c.element,
                    reaction = enumOrNull<Reaction>(h.optString("reaction")) ?: Reaction.None,
                    kind = enumOrNull<HitKind>(h.optString("kind")) ?: HitKind.Other,
                    ref = h.optString("ref").takeIf { it.isNotEmpty() },
                    count = h.optDouble("count", 1.0).toFloat(),
                    flat = h.optDouble("flat", 0.0).toFloat()
                ))
            }
        }
        c.artifacts.artifactsMap.clear()
        o.optJSONArray("artifacts")?.let { arr ->
            for (i in 0 until arr.length()) {
                val a = arr.getJSONObject(i)
                val type = enumOrNull<ArtifactType>(a.optString("type")) ?: continue
                c.artifacts.add(Artifact(type, statsFrom(a.optJSONObject("main")), statsFrom(a.optJSONObject("sub")), a.optString("set")))
            }
        }
    }
}

/** Guarda automáticamente (con 500 ms de espera) cada vez que cambia algo. */
@Composable
fun PersistenceEffect() {
    val ctx = LocalContext.current.applicationContext
    LaunchedEffect(Unit) {
        snapshotFlow { Persistence.encode() }
            .distinctUntilChanged()
            .drop(1)
            .collectLatest { json ->
                delay(500)
                Persistence.write(ctx, json)
            }
    }
}
