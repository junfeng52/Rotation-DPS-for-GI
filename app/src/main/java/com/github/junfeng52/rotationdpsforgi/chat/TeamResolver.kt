package com.github.junfeng52.rotationdpsforgi.chat

import com.github.junfeng52.rotationdpsforgi.calc.RotationBuilder
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.HitSnapshot
import com.github.junfeng52.rotationdpsforgi.model.Reaction
import com.github.junfeng52.rotationdpsforgi.model.SavedRotation
import com.github.junfeng52.rotationdpsforgi.model.snapshot
import com.github.junfeng52.rotationdpsforgi.model.toHit
import com.github.junfeng52.rotationdpsforgi.model.weapons.WeaponCatalog
import com.github.junfeng52.rotationdpsforgi.model.weapons.WeaponEntry
import java.text.SimpleDateFormat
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
    val weaponLevel: Int? = null
)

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
                weaponLevel = if (m.weaponLevel > 0) m.weaponLevel else null
            )
        }
        val steps = resolveSteps(p, members, warnings)
        val seconds = if (p.seconds > 0f) p.seconds.coerceIn(1f, 120f) else 20f
        return ResolvedProposal(p.title, p.summary, members, warnings, steps, seconds)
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
        return out
    }

    // ---------------------------------------------------------------- aplicar

    /**
     * Coloca el equipo (el primero pasa a ser el principal), equipa las armas y asigna niveles de talento y de arma.
     * Si hay rotación: guarda antes la rotación actual, pone la nueva como actual y la guarda con el nombre del equipo.
     * Hilo principal.
     */
    fun apply(p: ResolvedProposal) {
        if (p.members.isEmpty()) return
        val previousMain = globalConfig.currentCharacter
        val previousRotation = previousMain.rotation.map { it.snapshot() }
        val previousSeconds = previousMain.rotationSeconds

        // Primero se vacían los huecos 1..3 para que setCharacterTeam no intercambie personajes al colocar los nuevos.
        for (slot in 1..3) globalConfig.setCharacterTeam(slot, null)
        p.members.forEachIndexed { slot, m -> globalConfig.setCharacterTeam(slot, m.character) }

        p.members.forEach { m ->
            val c = m.character
            m.normalLevel?.let { c.talentLevels[HitKind.Normal] = it }
            m.skillLevel?.let { c.talentLevels[HitKind.Skill] = it }
            m.burstLevel?.let { c.talentLevels[HitKind.Burst] = it }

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

        // 3) …y se guarda con el nombre del equipo.
        val name = p.title.trim().take(40).ifEmpty { "Rotación del chat" }
        main.savedRotations.removeAll { it.name == name }
        main.savedRotations.add(SavedRotation(name, p.seconds, snapshots))
    }
}
