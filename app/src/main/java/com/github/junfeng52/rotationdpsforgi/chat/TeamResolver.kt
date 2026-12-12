package com.github.junfeng52.rotationdpsforgi.chat

import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.weapons.WeaponCatalog
import com.github.junfeng52.rotationdpsforgi.model.weapons.WeaponEntry

/** Miembro ya validado contra los datos de la app. [weapon] = null significa que conserva su arma actual. */
class ResolvedMember(
    val character: Character,
    val weapon: WeaponEntry?,
    val refinement: Int,
    val role: String,
    val reason: String
)

class ResolvedProposal(
    val title: String,
    val summary: String,
    val members: List<ResolvedMember>,
    val warnings: List<String>
)

/**
 * Gemini puede equivocarse con un nombre o una clave. Aquí se comprueba todo contra el catálogo real y
 * nunca se aplica nada que no exista o que no pueda equipar el personaje (por tipo de arma).
 */
object TeamResolver {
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
            members += ResolvedMember(ch, weapon, refinement, m.role, m.reason)
        }
        return ResolvedProposal(p.title, p.summary, members, warnings)
    }

    /** Coloca el equipo (el primero pasa a ser el principal) y equipa las armas. Hilo principal. */
    fun apply(p: ResolvedProposal) {
        if (p.members.isEmpty()) return
        // Primero se vacían los huecos 1..3 para que setCharacterTeam no intercambie personajes al colocar los nuevos.
        for (slot in 1..3) globalConfig.setCharacterTeam(slot, null)
        p.members.forEachIndexed { slot, m -> globalConfig.setCharacterTeam(slot, m.character) }
        p.members.forEach { m ->
            val entry = m.weapon ?: return@forEach
            m.character.currentWeapon = entry.create().also { it.refinement = m.refinement }
        }
    }
}
