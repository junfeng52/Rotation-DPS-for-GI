package com.github.junfeng52.rotationdpsforgi.persistence

import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.ArtifactItem
import com.github.junfeng52.rotationdpsforgi.model.ArtifactTables
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Inventory
import com.github.junfeng52.rotationdpsforgi.model.SubStat
import org.json.JSONArray
import org.json.JSONObject

/** Importación y exportación en formato GOOD (Genshin Open Object Description). */
object GoodIO {
    class Report(val artifacts: Int, val weapons: Int, val characters: Int, val skipped: Int)

    private fun norm(s: String) = s.filter { it.isLetterOrDigit() }.lowercase()
    private val slotByKey = mapOf(
        "flower" to ArtifactType.Flower, "plume" to ArtifactType.Feather, "sands" to ArtifactType.Timepiece,
        "goblet" to ArtifactType.Goblet, "circlet" to ArtifactType.Headgear
    )
    private val keyBySlot = slotByKey.entries.associate { it.value to it.key }

    private fun byName(name: String): Character? = globalConfig.listCharacters.firstOrNull { it.name == name }

    fun findCharacter(key: String): Character? {
        val n = norm(key)
        if (n.isEmpty()) return null
        return globalConfig.listCharacters.firstOrNull { GameData.character(it.name)?.goodKey?.let(::norm) == n }
            ?: globalConfig.listCharacters.firstOrNull { norm(it.name) == n }
    }

    private fun setName(key: String): String =
        GameData.sets.firstOrNull { norm(it.name) == norm(key) }?.name
            ?: key.replace(Regex("(?<=[a-z])(?=[A-Z])"), " ")

    fun import(text: String, replaceInventory: Boolean): Report {
        val root = JSONObject(text)
        require(root.optString("format") == "GOOD") { "El archivo no es GOOD" }
        var nArt = 0; var nWeap = 0; var nChar = 0; var skipped = 0

        root.optJSONArray("characters")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val c = findCharacter(o.optString("key")) ?: run { skipped++; null } ?: continue
                c.level = o.optInt("level", c.level).coerceIn(1, 100)
                c.ascension = o.optInt("ascension", c.ascension).coerceIn(0, 6)
                c.constelacion = o.optInt("constellation", c.constelacion).coerceIn(0, 6)
                o.optJSONObject("talent")?.let { t ->
                    c.talentLevels[HitKind.Normal] = t.optInt("auto", 1).coerceIn(1, 15)
                    c.talentLevels[HitKind.Skill] = t.optInt("skill", 1).coerceIn(1, 15)
                    c.talentLevels[HitKind.Burst] = t.optInt("burst", 1).coerceIn(1, 15)
                }
                nChar++
            }
        }

        root.optJSONArray("weapons")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val c = findCharacter(o.optString("location")) ?: continue
                val wd = GameData.weapons.firstOrNull { norm(it.name) == norm(o.optString("key")) } ?: run { skipped++; null } ?: continue
                val w = c.currentWeapon
                w.catalogName = wd.name; w.name = wd.name
                w.level = o.optInt("level", 1).coerceIn(1, 100)
                w.ascension = o.optInt("ascension", 0).coerceIn(0, 6)
                w.refinement = o.optInt("refinement", 1).coerceIn(1, 5)
                nWeap++
            }
        }

        if (replaceInventory) { Inventory.items.clear(); Inventory.nextId = 1 }
        root.optJSONArray("artifacts")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val slot = slotByKey[o.optString("slotKey")]
                val main = ArtifactTables.statOf(o.optString("mainStatKey"))
                if (slot == null || main == null) { skipped++; continue }
                val subsArr = o.optJSONArray("substats")
                val subs = if (subsArr == null) emptyList() else (0 until subsArr.length()).mapNotNull {
                    val s = subsArr.getJSONObject(it)
                    val st = ArtifactTables.statOf(s.optString("key")) ?: return@mapNotNull null
                    val v = s.optDouble("value", 0.0).toFloat()
                    if (v > 0f) SubStat(st, v) else null
                }
                val added = Inventory.add(
                    ArtifactItem(0, setName(o.optString("setKey")), slot, o.optInt("rarity", 5), o.optInt("level", 0).coerceIn(0, 20),
                        main, subs, lock = o.optBoolean("lock", false))
                )
                nArt++
                findCharacter(o.optString("location"))?.let { Inventory.equip(added, it) { n -> byName(n) } }
            }
        }
        return Report(nArt, nWeap, nChar, skipped)
    }

    fun export(): String {
        val root = JSONObject().put("format", "GOOD").put("source", "Rotation DPS for GI").put("version", 2)
        fun goodKey(name: String) = GameData.character(name)?.goodKey ?: ""
        root.put("artifacts", JSONArray(Inventory.items.map { a ->
            JSONObject().put("setKey", a.set.filter { it.isLetterOrDigit() }).put("slotKey", keyBySlot[a.slot])
                .put("level", a.level).put("rarity", a.rarity).put("mainStatKey", ArtifactTables.keyOf(a.main))
                .put("location", goodKey(a.location)).put("lock", a.lock)
                .put("substats", JSONArray(a.subs.map { s ->
                    JSONObject().put("key", ArtifactTables.keyOf(s.stat)).put("value", s.value.toDouble())
                }))
        }))
        val chars = (globalConfig.currentTeam.filterNotNull() + Inventory.items.mapNotNull { byName(it.location) }).distinct()
            .filter { goodKey(it.name).isNotEmpty() }
        root.put("characters", JSONArray(chars.map { c ->
            JSONObject().put("key", goodKey(c.name)).put("level", c.level).put("ascension", c.ascension)
                .put("constellation", c.constelacion)
                .put("talent", JSONObject().put("auto", c.talentLevels[HitKind.Normal] ?: 1)
                    .put("skill", c.talentLevels[HitKind.Skill] ?: 1).put("burst", c.talentLevels[HitKind.Burst] ?: 1))
        }))
//        root.put("weapons", JSONArray(chars.mapNotNull { c ->
//            val wd = c.currentWeapon.catalogName?.let { GameData.weapon[it] } ?: return@mapNotNull null
//            JSONObject().put("key", wd.name.filter { it.isLetterOrDigit() }).put("level", c.currentWeapon.level)
//                .put("ascension", c.currentWeapon.ascension).put("refinement", c.currentWeapon.refinement)
//                .put("location", goodKey(c.name))
//        }))
        return root.toString(1)
    }
}
