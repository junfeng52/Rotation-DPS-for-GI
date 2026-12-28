package com.github.junfeng52.rotationdpsforgi.calc

import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Reaction
import com.github.junfeng52.rotationdpsforgi.model.RotationHit
import com.github.junfeng52.rotationdpsforgi.model.Talent
import com.github.junfeng52.rotationdpsforgi.model.TalentHit
import com.github.junfeng52.rotationdpsforgi.model.snapshot
import com.github.junfeng52.rotationdpsforgi.model.toHit

/**
 * La rotación vista como una lista de acciones (`NA5 ×2`, `Skill`, `Burst`…), agrupada por personaje,
 * y las operaciones para editarla con botones. Por debajo sigue siendo la lista plana de golpes de la rotación.
 *
 * - Ataque normal: `NAk ×r` = r veces la cadena de ataques normales hasta el golpe k. Siempre empieza en el golpe 1
 *   (como en gcsim, solo se puede avanzar desde el primero hasta el último) y al repetir vuelve al golpe 1:
 *   `NA5 ×2` son los golpes 1-2-3-4-5-1-2-3-4-5 y `NA2 ×3` son 1-2-1-2-1-2.
 * - El resto de acciones se repiten con `×r` (`Skill ×2` = 2 lanzamientos).
 */
object RotationActions {
    enum class Type(val kind: HitKind) {
        ATTACK(HitKind.Normal), CHARGE(HitKind.Charged), PLUNGE(HitKind.Plunge),
        SKILL(HitKind.Skill), BURST(HitKind.Burst), OTHER(HitKind.Other)
    }

    /**
     * Una acción de la lista. En un ataque normal, [k] son los golpes de cada cadena y [reps] las veces que se repite;
     * en el resto, [reps] son las repeticiones. [hitIndices] son las posiciones de sus golpes en la rotación (contiguas).
     */
    class Action(
        val ownerName: String, val key: String, val type: Type, val k: Int, val reps: Int, val enhanced: Boolean,
        val label: String, val detail: String?, val hitIndices: List<Int>,
        /** Aviso del modo mejorado: «mejorados por E · 9.0 s» (ataques normales) o «activa el modo · 9 s» (habilidad/definitiva). */
        val mode: String? = null
    ) {
        val start: Int get() = hitIndices.first()
        val length: Int get() = hitIndices.size
    }

    private fun norm(s: String) = s.lowercase().filter { it.isLetterOrDigit() }
    private fun talentOf(h: RotationHit) = h.ref?.substringBefore("||").orEmpty()
    private fun num(f: Float) = if (f % 1f == 0f) f.toInt().toString() else f.toString()

    /** Nombre del personaje en la lista (la clave de gcsim: «hutao», «raiden»…). */
    fun keyOf(name: String): String = GcsimFrames.keyOf(name) ?: norm(name)

    /** Golpes que se pueden elegir para un tipo de acción (sin los de cadena de ataque normal). */
    fun options(c: Character, type: Type): List<Pair<Talent, TalentHit>> =
        RotationBuilder.options(c, type.kind).filter { RotationBuilder.chainIndex(it.second.name) == null }

    private fun typeOf(kind: HitKind) = when (kind) {
        HitKind.Normal -> Type.ATTACK
        HitKind.Charged -> Type.CHARGE
        HitKind.Plunge -> Type.PLUNGE
        HitKind.Skill -> Type.SKILL
        HitKind.Burst -> Type.BURST
        else -> Type.OTHER
    }

    // ---------------------------------------------------------------- rotación → acciones

    private fun isChainHit(h: RotationHit, owner: String, talent: String, index: Int) =
        RotationBuilder.chainIndex(h.name) == index && h.owner == owner && talentOf(h) == talent

    private fun times(reps: Int) = if (reps > 1) " ×$reps" else ""

    fun actions(main: Character, team: List<Character>): List<Action> {
        val list = main.rotation.toList()
        val windows = EnhancedModes.windows(main, team)
        val out = ArrayList<Action>()
        var i = 0
        while (i < list.size) {
            val h = list[i]
            val ownerName = h.owner.ifEmpty { main.name }
            val owner = team.firstOrNull { it.name == ownerName }
            val idx = RotationBuilder.chainIndex(h.name)
            if (idx == 1) {
                // Cadena de ataques normales: golpes 1..k y, a continuación, la misma cadena repetida.
                val talent = talentOf(h)
                val chain = owner?.let { o -> RotationBuilder.chains(o).firstOrNull { it.talent.name == talent } }
                var k = 1
                while (i + k < list.size && isChainHit(list[i + k], h.owner, talent, k + 1)) k++
                var reps = 1
                var pos = i + k
                while (pos + k <= list.size && (0 until k).all { isChainHit(list[pos + it], h.owner, talent, it + 1) }) { reps++; pos += k }
                val enhanced = chain?.enhanced == true
                out += Action(
                    ownerName, keyOf(ownerName), Type.ATTACK, k, reps, enhanced,
                    "NA$k" + times(reps), if (enhanced) "mejorados" else null, (i until pos).toList(),
                    mode = windows.getOrNull(i)?.let { "mejorados por ${it.note}" }
                )
                i = pos
            } else {
                var j = i
                val snap = h.snapshot()
                while (j + 1 < list.size && list[j + 1].snapshot() == snap) j++
                val reps = j - i + 1
                val type = typeOf(h.kind)
                val word = when (type) {
                    Type.ATTACK -> "NA"
                    Type.CHARGE -> "CA"
                    Type.PLUNGE -> "Plunge"
                    Type.SKILL -> "Skill"
                    Type.BURST -> "Burst"
                    Type.OTHER -> "Pasiva"
                }
                val opts = owner?.let { options(it, type) }.orEmpty()
                val defaultName = if (type == Type.OTHER) "Pasiva" else opts.firstOrNull()?.second?.name
                val defaultReaction = opts.firstOrNull { it.second.name == h.name }?.second?.reaction ?: Reaction.None
                val detail = buildList {
                    if (idx != null) add("desde ${idx}-Hit")
                    else if (h.name != defaultName) add(h.name)
                    if (h.count != 1f) add("×${num(h.count)} daño")
                    if (h.reaction != defaultReaction) add(h.reaction.label)
                }.joinToString(" · ").ifEmpty { null }
                val activates = if ((type == Type.SKILL || type == Type.BURST) && owner != null)
                    EnhancedModes.modes(owner).firstOrNull { it.trigger == h.kind }?.let { "activa el modo mejorado · ${"%.1f".format(it.seconds)} s" } else null
                out += Action(ownerName, keyOf(ownerName), type, 1, reps, false, word + times(reps), detail, (i..j).toList(), mode = activates)
                i = j + 1
            }
        }
        return out
    }

    // ---------------------------------------------------------------- edición con botones

    /**
     * Añade una acción al final. Con «Normal», si lo último ya eran ataques normales del mismo personaje, la alarga:
     * primero suma golpes a la cadena (hasta el último) y después suma repeticiones de la cadena.
     */
    fun add(main: Character, team: List<Character>, actor: Character, type: Type): Boolean {
        when (type) {
            Type.ATTACK -> {
                val chains = RotationBuilder.chains(actor)
                val chain = chains.firstOrNull { !it.enhanced } ?: chains.firstOrNull() ?: return false
                val last = actions(main, team).lastOrNull()
                if (last != null && last.type == Type.ATTACK && last.ownerName == actor.name) {
                    val len = if (RotationBuilder.chainIndex(main.rotation[last.start].name) != null) chain.hits.size else 1
                    if (last.reps == 1 && last.k < len) setAttack(main, team, last, last.k + 1, 1)
                    else setAttack(main, team, last, last.k, last.reps + 1)
                    return true
                }
                main.rotation.add(RotationBuilder.toHit(actor, chain.talent, chain.hits[0]))
            }
            Type.OTHER -> main.rotation.add(RotationHit(name = "Pasiva", element = actor.element, kind = HitKind.Other, owner = actor.name))
            else -> {
                val option = options(actor, type).firstOrNull() ?: return false
                main.rotation.add(RotationBuilder.toHit(actor, option.first, option.second))
            }
        }
        return true
    }

    /** Longitud de la cadena de ataques normales de una acción (1 si no es de cadena). */
    fun chainLength(main: Character, team: List<Character>, a: Action): Int {
        val first = main.rotation.getOrNull(a.start) ?: return 1
        if (RotationBuilder.chainIndex(first.name) == null) return 1
        val owner = team.firstOrNull { it.name == a.ownerName } ?: return a.k
        return RotationBuilder.chains(owner).firstOrNull { it.talent.name == talentOf(first) }?.hits?.size ?: a.k
    }

    /**
     * Cambia los golpes por cadena ([newK]) y las repeticiones ([newReps]) de un ataque normal. La cadena siempre
     * empieza en el golpe 1; lo que ya se había editado en los golpes se conserva.
     */
    fun setAttack(main: Character, team: List<Character>, a: Action, newK: Int, newReps: Int) {
        val list = main.rotation
        val first = list[a.start]
        if (RotationBuilder.chainIndex(first.name) == null) { setRepeat(main, a, newReps.coerceAtLeast(1) * a.k.coerceAtLeast(1)); return }
        val owner = team.firstOrNull { it.name == a.ownerName }
        val chain = owner?.let { o -> RotationBuilder.chains(o).firstOrNull { it.talent.name == talentOf(first) } }
        val old = (0 until a.reps).map { r -> (0 until a.k).map { list[a.start + r * a.k + it] } }
        val k = newK.coerceIn(1, chain?.hits?.size ?: a.k)
        val reps = newReps.coerceAtLeast(1)
        val built = ArrayList<RotationHit>()
        for (r in 0 until reps) for (i in 0 until k) {
            val h = old.getOrNull(r)?.getOrNull(i)
                ?: old[0].getOrNull(i)?.snapshot()?.toHit()
                ?: if (chain != null && owner != null) RotationBuilder.toHit(owner, chain.talent, chain.hits[i]) else null
            if (h != null) built += h
        }
        repeat(a.length) { list.removeAt(a.start) }
        list.addAll(a.start, built)
    }

    /** Cambia entre los ataques normales y los mejorados por una habilidad (mismos golpes y repeticiones, desde el primero). */
    fun setEnhanced(main: Character, team: List<Character>, a: Action, enhanced: Boolean) {
        val owner = team.firstOrNull { it.name == a.ownerName } ?: return
        val target = RotationBuilder.chains(owner).firstOrNull { it.enhanced == enhanced } ?: return
        if (target.talent.name == talentOf(main.rotation[a.start])) return
        val list = main.rotation
        val k = a.k.coerceAtMost(target.hits.size)
        repeat(a.length) { list.removeAt(a.start) }
        var pos = a.start
        repeat(a.reps) { for (i in 0 until k) list.add(pos++, RotationBuilder.toHit(owner, target.talent, target.hits[i])) }
    }

    /** Número de golpes repetidos de una acción que no es de cadena (`Skill ×2`). */
    fun setRepeat(main: Character, a: Action, newN: Int) {
        val list = main.rotation
        val n = newN.coerceAtLeast(1)
        if (n < a.length) {
            repeat(a.length - n) { list.removeAt(a.start + n) }
        } else if (n > a.length) {
            val src = list[a.start + a.length - 1]
            var pos = a.start + a.length
            repeat(n - a.length) { list.add(pos++, src.snapshot().toHit()) }
        }
    }

    /** Elige otro golpe del mismo tipo (p. ej. el de mantener pulsada la habilidad). */
    fun setHit(main: Character, team: List<Character>, a: Action, option: Pair<Talent, TalentHit>) {
        val owner = team.firstOrNull { it.name == a.ownerName } ?: return
        for (i in a.hitIndices) main.rotation[i] = RotationBuilder.toHit(owner, option.first, option.second)
    }

    fun setReaction(main: Character, a: Action, reaction: Reaction) {
        for (i in a.hitIndices) main.rotation[i].reaction = reaction
    }

    fun remove(main: Character, a: Action) {
        repeat(a.length) { main.rotation.removeAt(a.start) }
    }

    /** Mueve una acción antes (-1) o después (+1) de la vecina. */
    fun move(main: Character, actions: List<Action>, index: Int, delta: Int) {
        if (actions.getOrNull(index + delta) != null) moveTo(main, actions, index, index + delta)
    }

    /** Mueve la acción [from] a la posición que ocupa ahora la acción [to] (arrastrar y soltar). */
    fun moveTo(main: Character, actions: List<Action>, from: Int, to: Int) {
        if (from == to) return
        val s = actions.getOrNull(from) ?: return
        val t = actions.getOrNull(to) ?: return
        val list = main.rotation
        val moved = list.subList(s.start, s.start + s.length).toList()
        repeat(s.length) { list.removeAt(s.start) }
        val at = if (to < from) t.start else t.start + t.length - s.length
        list.addAll(at, moved)
    }
}
