package com.github.junfeng52.rotationdpsforgi.chat

import com.github.junfeng52.rotationdpsforgi.calc.DamageCalculator
import com.github.junfeng52.rotationdpsforgi.calc.RotationBuilder
import com.github.junfeng52.rotationdpsforgi.calc.RotationTiming
import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.globalConfig
import androidx.compose.runtime.mutableStateMapOf
import com.github.junfeng52.rotationdpsforgi.model.Artifact
import com.github.junfeng52.rotationdpsforgi.model.ArtifactMain
import com.github.junfeng52.rotationdpsforgi.model.ArtifactTables
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.model.Stats
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.HitSnapshot
import com.github.junfeng52.rotationdpsforgi.model.Reaction
import com.github.junfeng52.rotationdpsforgi.model.SavedRotation
import com.github.junfeng52.rotationdpsforgi.model.snapshot
import com.github.junfeng52.rotationdpsforgi.model.toHit
import com.github.junfeng52.rotationdpsforgi.model.weapons.WeaponCatalog
import com.github.junfeng52.rotationdpsforgi.model.weapons.WeaponEntry
import com.github.junfeng52.rotationdpsforgi.ui.component.damageBonusStat
import com.github.junfeng52.rotationdpsforgi.ui.component.format
import com.github.junfeng52.rotationdpsforgi.ui.component.label
import java.text.SimpleDateFormat
import kotlin.math.roundToInt
import java.util.Date
import java.util.Locale

/**
 * Miembro ya validado contra los datos de la app. [weapon] = null significa que conserva su arma actual.
 * Los niveles a null no se tocan; [weaponLevel] null con arma nueva = nivel máximo.
 */
class ResolvedMember(
    val character: Character,
    val weapon: WeaponEntry?,
    val refinement: Int,
    val role: String,
    val reason: String,
    val normalLevel: Int? = null,
    val skillLevel: Int? = null,
    val burstLevel: Int? = null,
    val weaponLevel: Int? = null,
    val artifacts: ResolvedArtifacts? = null
)

/** Build de artefactos ya validada: las 5 piezas listas para equipar y un resumen para mostrar en la tarjeta. */
class ResolvedArtifacts(val pieces: List<Artifact>, val setText: String, val mainsText: String, val subsText: String)

/** Paso de rotación ya enlazado a un golpe real del talento del personaje. */
class ResolvedStep(val character: Character, val hitName: String, val count: Float, val reaction: Reaction, val snapshot: HitSnapshot)

class ResolvedProposal(
    val title: String,
    val summary: String,
    val members: List<ResolvedMember>,
    val warnings: List<String>,
    val steps: List<ResolvedStep> = emptyList(),
    val seconds: Float = 20f
)

/**
 * Gemini puede equivocarse con un nombre o una clave. Aquí se comprueba todo contra el catálogo real y
 * nunca se aplica nada que no exista o que no pueda equipar el personaje (por tipo de arma).
 */
object TeamResolver {
    private const val MAX_STEPS = 60
    private val kinds = listOf(HitKind.Normal, HitKind.Charged, HitKind.Plunge, HitKind.Skill, HitKind.Burst, HitKind.Other)

    private fun norm(s: String) = s.lowercase().filter { it.isLetterOrDigit() }

    fun findCharacter(name: String): Character? {
        val n = norm(name)
        if (n.isEmpty()) return null
        val all = globalConfig.listCharacters
        all.firstOrNull { norm(it.name) == n }?.let { return it }
        // «Raiden Shogun», «Yae Miko», «Kaedehara Kazuha»…: coincidencia parcial, prefiriendo el nombre más largo.
        return all.filter {
            val nm = norm(it.name)
            n.startsWith(nm) && nm.length >= 3 || (nm.length >= 4 && n.contains(nm)) || (n.length >= 4 && nm.contains(n))
        }.maxByOrNull { it.name.length }
    }

    private fun matches(e: WeaponEntry, n: String) = norm(e.key) == n || norm(e.name) == n

    fun findWeapon(type: WeaponType, query: String): WeaponEntry? {
        val n = norm(query)
        if (n.isEmpty()) return null
        return WeaponCatalog.ofType(type).firstOrNull { matches(it, n) }
    }

    /** Nivel de talento válido (1–15) o null si Gemini no lo indicó. */
    private fun talent(v: Int): Int? = if (v > 0) v.coerceIn(1, 15) else null

    fun resolve(p: TeamProposal): ResolvedProposal {
        val warnings = ArrayList<String>()
        val members = ArrayList<ResolvedMember>()
        for (m in p.members) {
            if (members.size >= ChatPrompt.MAX_TEAM) {
                warnings += "Ignoré a «${m.character}»: un equipo admite ${ChatPrompt.MAX_TEAM} personajes."
                continue
            }
            val ch = findCharacter(m.character)
            if (ch == null) {
                warnings += "«${m.character}» no está en la app; lo omití."
                continue
            }
            if (members.any { it.character === ch }) continue

            val weapon = findWeapon(ch.weaponType, m.weaponKey)
            if (weapon == null) {
                val n = norm(m.weaponKey)
                val other = if (n.isEmpty()) null else WeaponCatalog.all.firstOrNull { matches(it, n) }
                warnings += if (other != null) "${ch.name} no puede usar ${other.name} (usa ${ch.weaponType.name}); conserva su arma actual."
                else "No encontré el arma «${m.weaponKey}» para ${ch.name}; conserva su arma actual."
            }
            val refinement = if (m.refinement in 1..5) m.refinement else ChatPrompt.defaultRefinement(weapon?.rarity ?: 4)
            members += ResolvedMember(
                ch, weapon, refinement, m.role, m.reason,
                normalLevel = talent(m.normalLevel), skillLevel = talent(m.skillLevel), burstLevel = talent(m.burstLevel),
                weaponLevel = if (m.weaponLevel > 0) m.weaponLevel else null,
                artifacts = m.artifacts?.let { resolveArtifacts(ch, it, warnings) }
            )
        }
        val steps = resolveSteps(p, members, warnings)
        // La duración sale de los frames de gcsim de los golpes elegidos, no de lo que diga Gemini.
        val seconds = if (steps.isEmpty()) 20f else {
            val first = members.firstOrNull()?.character?.name.orEmpty()
            RotationTiming.seconds(steps.map { RotationTiming.timed(it.snapshot) }, first) { n ->
                members.firstOrNull { it.character.name == n }?.character?.element?.name
            }.takeIf { it > 0f } ?: 20f
        }
        return ResolvedProposal(p.title, p.summary, members, warnings, steps, seconds)
    }

    // ---------------------------------------------------------------- artefactos

    private fun findSet(name: String): String? {
        val n = norm(name)
        if (n.isEmpty()) return null
        val names = GameData.sets.map { it.name }
        return names.firstOrNull { norm(it) == n } ?: names.firstOrNull { norm(it).contains(n) || n.contains(norm(it)) }
    }

    private fun statOf(name: String): StatType? = StatType.entries.firstOrNull { norm(it.name) == norm(name) }

    /** Atributo principal válido para la pieza, o el [fallback] (con aviso) si Gemini eligió uno imposible. */
    private fun mainFor(slot: ArtifactType, raw: String, fallback: StatType, who: String, warnings: MutableList<String>): StatType {
        val st = statOf(raw)
        if (st != null && st in ArtifactTables.mainOptions(slot)) return st
        warnings += "$who: el atributo principal «$raw» no es válido para esa pieza; usé ${fallback.label()}."
        return fallback
    }

    /** Estadísticas de relleno (de menos a más importantes) por si hacen falta para completar las 4 de una pieza. */
    private val fillerSubs = listOf(
        StatType.Def, StatType.Hp, StatType.Atk, StatType.DefPer, StatType.HpPer,
        StatType.AtkPer, StatType.EM, StatType.ER, StatType.CritRate, StatType.CritDMG
    )

    /**
     * Reparte las subestadísticas totales entre las 5 piezas para que CADA pieza tenga 4 distintas (como en el juego),
     * sin repetir su atributo principal. Las más importantes van en más piezas; cada total se divide entre las piezas
     * que la llevan, de modo que la suma se conserva. Si faltan estadísticas para completar una pieza se usa una
     * tirada media de relleno.
     */
    private fun distribute(subs: Map<StatType, Float>, mains: Map<ArtifactType, StatType>): Map<ArtifactType, Map<StatType, Float>> {
        val types = ArtifactType.entries
        if (subs.isEmpty()) return types.associateWith { emptyMap() }

        val ranked = subs.keys.sortedByDescending { subs.getValue(it) / ArtifactMain.maxRoll(it) }
        val rolls = ranked.associateWith { subs.getValue(it) / ArtifactMain.maxRoll(it) }
        val totalRolls = rolls.values.sum().coerceAtLeast(0.1f)

        // Huecos (5 piezas × 4 = 20) repartidos en proporción a las tiradas de cada estadística (1–5 piezas).
        val slots = ranked.associateWith { (20f * rolls.getValue(it) / totalRolls).roundToInt().coerceIn(1, 5) }.toMutableMap()
        var sum = slots.values.sum()
        while (sum > 20) {
            val st = ranked.filter { slots.getValue(it) > 1 }.minByOrNull { rolls.getValue(it) / slots.getValue(it) } ?: break
            slots[st] = slots.getValue(st) - 1; sum--
        }
        while (sum < 20) {
            val st = ranked.filter { slots.getValue(it) < 5 }.maxByOrNull { rolls.getValue(it) / slots.getValue(it) } ?: break
            slots[st] = slots.getValue(st) + 1; sum++
        }

        val onPiece = types.associateWith { mutableListOf<StatType>() }
        ranked.sortedByDescending { slots.getValue(it) }.forEach { st ->
            types.filter { mains[it] != st && onPiece.getValue(it).size < 4 && st !in onPiece.getValue(it) }
                .sortedBy { onPiece.getValue(it).size }
                .take(slots.getValue(st))
                .forEach { onPiece.getValue(it).add(st) }
        }
        // Huecos que aún queden: primero con las estadísticas pedidas por Gemini y después con relleno.
        val pool = ranked + fillerSubs.filter { it !in ranked }
        types.forEach { t ->
            for (st in pool) {
                if (onPiece.getValue(t).size >= 4) break
                if (mains[t] != st && st !in onPiece.getValue(t)) onPiece.getValue(t).add(st)
            }
        }

        val carriers = HashMap<StatType, Int>()
        onPiece.values.forEach { l -> l.forEach { carriers[it] = (carriers[it] ?: 0) + 1 } }
        return types.associateWith { t ->
            onPiece.getValue(t).associateWith { st ->
                val total = subs[st]
                val v = if (total != null) total / carriers.getValue(st) else ArtifactMain.maxRoll(st) * 0.85f
                Math.round(v * 10f) / 10f
            }
        }
    }

    private fun resolveArtifacts(c: Character, a: ProposedArtifacts, warnings: MutableList<String>): ResolvedArtifacts? {
        val primary = findSet(a.set)
        if (primary == null) {
            warnings += "${c.name}: no encontré el conjunto de artefactos «${a.set}»; conserva sus artefactos."
            return null
        }
        val second = a.secondSet.takeIf { it.isNotBlank() }?.let { findSet(it) }?.takeIf { it != primary }

        val mains = mapOf(
            ArtifactType.Flower to StatType.Hp,
            ArtifactType.Feather to StatType.Atk,
            ArtifactType.Timepiece to mainFor(ArtifactType.Timepiece, a.sands, StatType.AtkPer, c.name, warnings),
            ArtifactType.Goblet to mainFor(ArtifactType.Goblet, a.goblet, c.element.damageBonusStat(), c.name, warnings),
            ArtifactType.Headgear to mainFor(ArtifactType.Headgear, a.circlet, StatType.CritRate, c.name, warnings)
        )

        // Subestadísticas válidas, sin duplicados y con un tope realista (~40 tiradas máximas en total).
        val clean = LinkedHashMap<StatType, Float>()
        a.subs.forEach { (name, v) ->
            val st = statOf(name)?.takeIf { it in ArtifactTables.subStatTypes } ?: return@forEach
            if (v > 0f) clean[st] = (clean[st] ?: 0f) + v
        }
        clean.keys.toList().forEach { st -> clean[st] = minOf(clean.getValue(st), ArtifactMain.maxRoll(st) * 25f) }
        val totalRolls = clean.entries.sumOf { (it.value / ArtifactMain.maxRoll(it.key)).toDouble() }.toFloat()
        if (totalRolls > 40f) {
            warnings += "${c.name}: las subestadísticas propuestas eran irreales; las reduje a un máximo realista."
            val k = 40f / totalRolls
            clean.keys.toList().forEach { st -> clean[st] = clean.getValue(st) * k }
        }
        val perPiece = distribute(clean, mains)

        // Con segundo conjunto (2+2): principal en flor, pluma y reloj; segundo en cáliz y tiara. Sin él, las 5 del principal.
        val setOf = ArtifactType.entries.associateWith { type ->
            if (second != null && (type == ArtifactType.Goblet || type == ArtifactType.Headgear)) second else primary
        }
        val pieces = ArtifactType.entries.map { type ->
            val main = mains.getValue(type)
            Artifact(
                type,
                Stats(mutableStateMapOf(main to ArtifactMain.value(main, ArtifactMain.MAX_LEVEL))),
                Stats(mutableStateMapOf<StatType, Float>().apply { putAll(perPiece.getValue(type)) }),
                setOf.getValue(type), ArtifactMain.MAX_LEVEL
            )
        }

        val setText = if (second == null) "$primary (5)" else "$primary (3) + $second (2)"
        val mainsText = "Reloj ${mains.getValue(ArtifactType.Timepiece).label()} · Cáliz ${mains.getValue(ArtifactType.Goblet).label()} · Tiara ${mains.getValue(ArtifactType.Headgear).label()}"
        // Resumen con lo que realmente queda en las piezas (incluye el posible relleno hasta completar 4 por pieza).
        val applied = HashMap<StatType, Float>()
        perPiece.values.forEach { m -> m.forEach { (st, v) -> applied[st] = (applied[st] ?: 0f) + v } }
        val subsText = applied.entries.sortedByDescending { it.value / ArtifactMain.maxRoll(it.key) }
            .joinToString(" · ") { "${it.key.label()} ${it.key.format(Math.round(it.value * 10f) / 10f)}" }
        return ResolvedArtifacts(pieces, setText, mainsText, subsText)
    }

    // ---------------------------------------------------------------- rotación

    private fun hitKindOf(s: String): HitKind? = kinds.firstOrNull { norm(it.name) == norm(s) }

    /** Busca el golpe por nombre dentro del tipo indicado y, si no está, en todos los talentos del personaje. */
    private fun findHit(c: Character, kind: HitKind?, name: String) = run {
        val n = norm(name)
        val ordered = listOfNotNull(kind) + kinds.filter { it != kind }
        ordered.firstNotNullOfOrNull { k -> RotationBuilder.options(c, k).firstOrNull { norm(it.second.name) == n } }
            ?: if (n.isEmpty() && kind != null) RotationBuilder.options(c, kind).firstOrNull() else null
    }

    private fun resolveSteps(p: TeamProposal, members: List<ResolvedMember>, warnings: MutableList<String>): List<ResolvedStep> {
        val out = ArrayList<ResolvedStep>()
        var missing = 0
        for (s in p.steps.take(MAX_STEPS)) {
            val ch = findCharacter(s.character)?.takeIf { c -> members.any { it.character === c } }
            if (ch == null) { missing++; continue }
            val found = findHit(ch, hitKindOf(s.kind), s.hit)
            if (found == null) { missing++; continue }
            val (talent, hit) = found
            val reaction = Reaction.entries.firstOrNull { it != Reaction.None && norm(it.name) == norm(s.reaction) }
            val rh = RotationBuilder.toHit(ch, talent, hit).also {
                it.count = s.count.coerceIn(0.1f, 50f)
                if (reaction != null) it.reaction = reaction
            }
            out += ResolvedStep(ch, hit.name, rh.count, rh.reaction, rh.snapshot())
        }
        if (p.steps.size > MAX_STEPS) warnings += "La rotación tenía más de $MAX_STEPS pasos; recorté el final."
        if (missing > 0) warnings += "Omití $missing paso(s) de la rotación por no encontrar el personaje o el golpe en los datos de la app."
        return enforceChains(out, warnings)
    }

    /**
     * Los ataques normales son una cadena que siempre empieza en el primer golpe (como en gcsim). Si Gemini propone un
     * golpe «N-Hit DMG» sin el anterior, se añaden delante los golpes 1 a N-1, y se quitan repeticiones por «count».
     */
    private fun enforceChains(steps: List<ResolvedStep>, warnings: MutableList<String>): List<ResolvedStep> {
        val out = ArrayList<ResolvedStep>()
        var fixed = 0
        for (st in steps) {
            val idx = RotationBuilder.chainIndex(st.hitName)
            if (idx == null) { out += st; continue }
            val talent = st.snapshot.ref?.substringBefore("||").orEmpty()
            val prev = out.lastOrNull()
            val prevIdx = if (prev != null && prev.character === st.character && prev.snapshot.ref?.substringBefore("||") == talent)
                RotationBuilder.chainIndex(prev.hitName) else null
            if (idx > 1 && prevIdx != idx - 1) {
                val chain = RotationBuilder.chains(st.character).firstOrNull { it.talent.name == talent }
                if (chain != null) {
                    for (i in 1 until idx) {
                        val h = chain.hits.getOrNull(i - 1) ?: continue
                        val rh = RotationBuilder.toHit(st.character, chain.talent, h)
                        out += ResolvedStep(st.character, h.name, 1f, rh.reaction, rh.snapshot())
                    }
                    fixed++
                }
            }
            out += ResolvedStep(st.character, st.hitName, 1f, st.reaction, st.snapshot.copy(count = 1f))
        }
        if (fixed > 0) warnings += "Completé $fixed cadena(s) de ataques normales para que empiecen siempre en el primer golpe."
        return out
    }

    // ---------------------------------------------------------------- aplicar

    /**
     * Coloca el equipo (el primero pasa a ser el principal), equipa las armas y los artefactos y asigna niveles de talento y de arma.
     * Si hay rotación: guarda antes la rotación actual, pone la nueva como actual y la guarda con el nombre del equipo.
     * Hilo principal.
     */
    fun apply(p: ResolvedProposal) {
        if (p.members.isEmpty()) return
        val previousMain = globalConfig.currentCharacter
        val previousRotation = previousMain.rotation.map { it.snapshot() }
        val previousSeconds = DamageCalculator.rotationSeconds(previousMain, globalConfig.teamMembers())

        // Primero se vacían los huecos 1..3 para que setCharacterTeam no intercambie personajes al colocar los nuevos.
        for (slot in 1..3) globalConfig.setCharacterTeam(slot, null)
        p.members.forEachIndexed { slot, m -> globalConfig.setCharacterTeam(slot, m.character) }

        p.members.forEach { m ->
            val c = m.character
            m.normalLevel?.let { c.talentLevels[HitKind.Normal] = it }
            m.skillLevel?.let { c.talentLevels[HitKind.Skill] = it }
            m.burstLevel?.let { c.talentLevels[HitKind.Burst] = it }

            m.artifacts?.let { a ->
                c.artifacts.artifactsMap.clear()
                a.pieces.forEach { c.artifacts.add(it) }
            }

            val entry = m.weapon
            if (entry != null) {
                c.currentWeapon = entry.create().also { w ->
                    w.refinement = m.refinement
                    w.level = (m.weaponLevel ?: w.maxLevel).coerceIn(1, w.maxLevel)
                    w.promoted = true
                }
            } else if (m.weaponLevel != null) {
                val w = c.currentWeapon
                w.level = m.weaponLevel.coerceIn(1, w.maxLevel)
                w.promoted = true
            }
        }

        if (p.steps.isEmpty()) return
        val main = p.members.first().character

        // 1) La rotación que había se conserva en «Rotaciones guardadas» antes de sustituirla.
        if (previousRotation.isNotEmpty()) {
            val stamp = SimpleDateFormat("dd/MM HH:mm", Locale.getDefault()).format(Date())
            val backup = "Anterior · $stamp"
            previousMain.savedRotations.removeAll { it.name == backup }
            previousMain.savedRotations.add(SavedRotation(backup, previousSeconds, previousRotation))
        }

        // 2) La nueva rotación pasa a ser la actual…
        val snapshots = p.steps.map { it.snapshot }
        main.rotation.clear()
        main.rotation.addAll(snapshots.map { it.toHit() })
        main.rotationSeconds = p.seconds
        main.rotationAuto = true

        // 3) …y se guarda con el nombre del equipo.
        val name = p.title.trim().take(40).ifEmpty { "Rotación del chat" }
        main.savedRotations.removeAll { it.name == name }
        main.savedRotations.add(SavedRotation(name, p.seconds, snapshots))
    }
}
