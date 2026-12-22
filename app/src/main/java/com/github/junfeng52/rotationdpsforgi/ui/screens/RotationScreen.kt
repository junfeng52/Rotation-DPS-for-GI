package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.border
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.junfeng52.rotationdpsforgi.calc.DamageCalculator
import com.github.junfeng52.rotationdpsforgi.calc.HitResult
import com.github.junfeng52.rotationdpsforgi.calc.RotationBuilder
import com.github.junfeng52.rotationdpsforgi.calc.RotationResult
import com.github.junfeng52.rotationdpsforgi.calc.RotationActions
import com.github.junfeng52.rotationdpsforgi.calc.RotationTiming
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.EnemyConfig
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Reaction
import com.github.junfeng52.rotationdpsforgi.model.RotationHit
import com.github.junfeng52.rotationdpsforgi.model.SavedRotation
import com.github.junfeng52.rotationdpsforgi.model.ScalingStat
import com.github.junfeng52.rotationdpsforgi.model.snapshot
import com.github.junfeng52.rotationdpsforgi.model.toHit
import com.github.junfeng52.rotationdpsforgi.ui.component.CheckRow
import com.github.junfeng52.rotationdpsforgi.ui.component.CollapsibleCard
import com.github.junfeng52.rotationdpsforgi.ui.component.CharacterIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.DropdownField
import com.github.junfeng52.rotationdpsforgi.ui.component.KindBadge
import com.github.junfeng52.rotationdpsforgi.ui.component.MenuCard
import com.github.junfeng52.rotationdpsforgi.ui.component.NumberField
import com.github.junfeng52.rotationdpsforgi.ui.component.color
import com.github.junfeng52.rotationdpsforgi.ui.component.fmtNum
import com.github.junfeng52.rotationdpsforgi.ui.component.formatDamage
import com.github.junfeng52.rotationdpsforgi.ui.component.formatDps
import com.github.junfeng52.rotationdpsforgi.ui.component.glyph
import com.github.junfeng52.rotationdpsforgi.ui.component.shortName
import com.github.junfeng52.rotationdpsforgi.ui.component.title

private val gray = Color(0xFF9CA3AF)

@Composable
fun RotationScreen() {
    val main = globalConfig.currentCharacter
    val team = globalConfig.teamMembers()
    val result = DamageCalculator.calculateTeam(main, team)
    var actorName by remember { mutableStateOf(main.name) }
    val actor = team.firstOrNull { it.name == actorName } ?: main
    var editing by remember { mutableStateOf<Int?>(null) }
    var notice by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(12.dp)
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SummaryCard(main, team, result)

        MenuCard("Añadir acción") {
            Text("¿Quién actúa?", fontSize = 12.sp, color = gray)
            Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                team.forEach { m ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clickable { actorName = m.name; notice = null }
                            .alpha(if (m.name == actor.name) 1f else 0.45f)
                    ) {
                        CharacterIcon(m, Modifier.size(52.dp))
                        Text(m.name, fontSize = 10.sp, maxLines = 1, fontWeight = if (m.name == actor.name) FontWeight.Bold else FontWeight.Normal)
                    }
                }
            }
            Text("Acción de ${actor.name}:", fontSize = 12.sp, color = gray)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                RotationActions.Type.entries.forEach { type ->
                    PaletteButton(type.kind, Modifier.weight(1f)) {
                        val ok = RotationActions.add(main, team, actor, type)
                        notice = if (ok) null else "${actor.name} no tiene datos para esa acción."
                    }
                }
            }
            notice?.let { Text(it, fontSize = 12.sp, color = MaterialTheme.colorScheme.error) }
            Text(
                "Normal suma golpes a la cadena de ataques normales (siempre desde el golpe 1) y, al llegar al último, suma repeticiones: " +
                    "NA5 ×2, NA2 ×3… Las demás acciones se repiten con ×. Toca un icono de la rotación para editarlo.",
                fontSize = 11.sp, color = gray
            )
        }

        ActionListCard(main, team, result.seconds) { editing = it }

        TimelineCard(main, team, result)

        CollapsibleCard(
            "Editar golpes (avanzado)",
            summary = {
                Text(
                    "${main.rotation.size} golpes · multiplicadores, reacciones, orden y repeticiones de cada golpe",
                    fontSize = 12.sp, color = gray
                )
            }
        ) {
            if (main.rotation.isEmpty()) {
                Text("La rotación está vacía. Escribe la lista de acciones o usa «Añadir a la rotación».", fontSize = 12.sp, color = gray)
            }
            val steps = groupSteps(main.rotation.toList())
            steps.forEachIndexed { si, step ->
                key(main.rotation.getOrNull(step.start)) {
                    val first = main.rotation[step.start]
                    val owner = team.firstOrNull { it.name == first.owner.ifEmpty { main.name } }
                    val onUp = if (si > 0) ({ moveStep(main, steps, si, -1) }) else null
                    val onDown = if (si < steps.size - 1) ({ moveStep(main, steps, si, 1) }) else null
                    when (step) {
                        is ChainStep -> ChainCard(main, owner, step, si + 1, result, onUp, onDown)
                        is Single -> StepCard(main, owner, first, si + 1, result.hits.getOrNull(step.start), result.total, onUp, onDown)
                    }
                }
            }
            if (main.rotation.isNotEmpty()) {
                TextButton(onClick = { main.rotation.clear() }) {
                    Text("Vaciar rotación", color = MaterialTheme.colorScheme.error)
                }
            }
        }

        SavedRotationsCard(main)

        val b = actor.buffs
        CollapsibleCard(
            "Buffs manuales · ${actor.name}",
            summary = {
                val chips = buildList {
                    if (b.atkPct != 0f) add("ATQ ${fmtNum(b.atkPct)}%")
                    if (b.atkFlat != 0f) add("ATQ +${fmtNum(b.atkFlat)}")
                    if (b.dmgBonus != 0f) add("Daño ${fmtNum(b.dmgBonus)}%")
                    if (b.reactionBonus != 0f) add("Reacción ${fmtNum(b.reactionBonus)}%")
                    if (b.critRate != 0f) add("Prob. crit. ${fmtNum(b.critRate)}%")
                    if (b.critDmg != 0f) add("Daño crit. ${fmtNum(b.critDmg)}%")
                    if (b.defReduction != 0f) add("Reducc. DEF ${fmtNum(b.defReduction)}%")
                    if (b.defIgnore != 0f) add("Ignorar DEF ${fmtNum(b.defIgnore)}%")
                    if (b.resShred != 0f) add("Reducc. RES ${fmtNum(b.resShred)}%")
                }
                if (chips.isEmpty()) Text("Sin buffs manuales", fontSize = 12.sp, color = gray)
                else Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    chips.forEach { InfoChip(it) }
                }
            }
        ) {
            PairRow("ATQ %", b.atkPct, { b.atkPct = it }, "ATQ plano", b.atkFlat, { b.atkFlat = it })
            PairRow("Bono daño %", b.dmgBonus, { b.dmgBonus = it }, "Bono reacción %", b.reactionBonus, { b.reactionBonus = it })
            PairRow("Prob. crit. %", b.critRate, { b.critRate = it }, "Daño crit. %", b.critDmg, { b.critDmg = it })
            PairRow("Reducc. DEF % (máx. 90)", b.defReduction, { b.defReduction = it }, "Ignorar DEF %", b.defIgnore, { b.defIgnore = it })
            NumberField("Reducc. RES %", b.resShred, Modifier.fillMaxWidth()) { b.resShred = it }
        }

        CollapsibleCard(
            "Enemigo",
            summary = {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    InfoChip("Nv. ${fmtNum(EnemyConfig.level)}")
                    InfoChip("RES ${fmtNum(EnemyConfig.res)}%")
                }
            }
        ) {
            PairRow("Nivel", EnemyConfig.level, { EnemyConfig.level = it.coerceAtLeast(1f) }, "RES %", EnemyConfig.res, { EnemyConfig.res = it })
        }
    }

    editing?.let { ActionEditDialog(main, team, it) { editing = null } }
}

// ---------------- resumen ----------------
@Composable
private fun SummaryCard(main: Character, team: List<Character>, result: RotationResult) {
    MenuCard("Rotation · equipo de ${main.name}") {
        Row(verticalAlignment = Alignment.Bottom) {
            Text(formatDps(result.dps), fontSize = 34.sp, fontWeight = FontWeight.Bold)
            Text("  DPS · total ${formatDamage(result.total)}", fontSize = 12.sp, color = gray, modifier = Modifier.padding(bottom = 6.dp))
        }
        val kinds = result.byKind.filter { it.value > 0f }.toList().sortedByDescending { it.second }
        if (kinds.isNotEmpty() && result.total > 0f) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(5.dp))
            ) {
                kinds.forEach { (k, v) ->
                    Box(
                        Modifier
                            .weight(v)
                            .fillMaxHeight()
                            .background(k.color())
                    )
                }
            }
            Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                kinds.forEach { (k, v) ->
                    Text("${k.glyph()} ${(v / result.total * 100).toInt()}%", fontSize = 12.sp, color = k.color(), fontWeight = FontWeight.Bold)
                }
            }
            val owners = result.byOwner.filter { it.value > 0f && team.any { m -> m.name == it.key } }
            if (owners.size > 1) {
                Text(
                    owners.entries.sortedByDescending { it.value }.joinToString(" · ") { "${it.key} ${(it.value / result.total * 100).toInt()}%" },
                    fontSize = 12.sp, color = gray
                )
            }
        }
        CheckRow("Duración automática (tiempos de gcsim)", main.rotationAuto) { main.rotationAuto = it }
        if (main.rotationAuto) {
            Text(
                "Duración: ${fmtNum(Math.round(result.seconds * 10f) / 10f)} s · suma de lo que tarda cada ataque, habilidad y definitiva en poder encadenar la siguiente acción (datos de gcsim), incluidos los cambios de personaje.",
                fontSize = 12.sp, color = gray
            )
        } else {
            NumberField("Duración (s)", main.rotationSeconds, Modifier.fillMaxWidth()) { main.rotationSeconds = it.coerceAtLeast(0.1f) }
        }
    }
}

// ---------------- paleta ----------------
@Composable
private fun PaletteButton(kind: HitKind, modifier: Modifier, onClick: () -> Unit) {
    Surface(
        onClick = onClick, modifier = modifier,
        shape = RoundedCornerShape(14.dp), color = kind.color().copy(alpha = 0.16f)
    ) {
        Column(Modifier.padding(vertical = 10.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
            KindBadge(kind, 36.dp)
            Text(
                when (kind) { HitKind.Normal -> "Normal"; HitKind.Charged -> "Carg."; HitKind.Plunge -> "Desc."; HitKind.Skill -> "E"; HitKind.Burst -> "Q"; else -> "Pasiva" },
                fontSize = 11.sp, maxLines = 1
            )
        }
    }
}

/** Etiqueta con botones − / + y límites. */
@Composable
private fun Stepper(label: String, value: Int, min: Int, max: Int, onChange: (Int) -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(label, fontSize = 14.sp, modifier = Modifier.weight(1f))
        IconButton(onClick = { onChange((value - 1).coerceAtLeast(min)) }, enabled = value > min, modifier = Modifier.size(40.dp)) { Text("−", fontSize = 20.sp) }
        Text("$value", fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.padding(horizontal = 6.dp))
        IconButton(onClick = { onChange((value + 1).coerceAtMost(max)) }, enabled = value < max, modifier = Modifier.size(40.dp)) { Icon(Icons.Default.Add, "Más") }
    }
}

// ---------------- agrupación de la secuencia ----------------
private sealed interface Step { val start: Int; val length: Int }
private class Single(override val start: Int) : Step { override val length = 1 }

/** Bloque de ataques normales: [reps] veces los golpes 1 a [k] de una misma cadena, uno tras otro. */
private class ChainStep(override val start: Int, val k: Int, val reps: Int) : Step { override val length get() = k * reps }

private fun talentOf(h: RotationHit) = h.ref?.substringBefore("||").orEmpty()

private fun isChainHit(h: RotationHit, owner: String, talent: String, index: Int) =
    RotationBuilder.chainIndex(h.name) == index && h.owner == owner && talentOf(h) == talent

/** Detecta los bloques de ataques normales en cadena (con sus repeticiones) dentro de la lista plana de golpes. */
private fun groupSteps(list: List<RotationHit>): List<Step> {
    val out = ArrayList<Step>()
    var i = 0
    while (i < list.size) {
        val h = list[i]
        if (RotationBuilder.chainIndex(h.name) == 1) {
            val owner = h.owner
            val talent = talentOf(h)
            var k = 1
            while (i + k < list.size && isChainHit(list[i + k], owner, talent, k + 1)) k++
            var reps = 1
            var pos = i + k
            while (pos + k <= list.size && (0 until k).all { isChainHit(list[pos + it], owner, talent, it + 1) }) { reps++; pos += k }
            out += ChainStep(i, k, reps)
            i = pos
        } else {
            out += Single(i)
            i++
        }
    }
    return out
}

/** Mueve un paso (o un bloque entero de ataques normales) una posición arriba o abajo. */
private fun moveStep(main: Character, steps: List<Step>, index: Int, delta: Int) {
    val other = steps.getOrNull(index + delta) ?: return
    val s = steps[index]
    val list = main.rotation
    val moved = list.subList(s.start, s.start + s.length).toList()
    repeat(s.length) { list.removeAt(s.start) }
    val at = if (delta < 0) other.start else other.start + other.length - s.length
    list.addAll(at, moved)
}

private fun deleteStep(main: Character, step: Step) {
    repeat(step.length) { main.rotation.removeAt(step.start) }
}

/** Cambia los golpes por cadena y las repeticiones de un bloque, conservando lo que el usuario ya editó. */
private fun rebuildChain(main: Character, owner: Character?, step: ChainStep, newK: Int, newReps: Int) {
    val list = main.rotation
    val old = (0 until step.reps).map { r -> (0 until step.k).map { list[step.start + r * step.k + it] } }
    val chain = owner?.let { o -> RotationBuilder.chains(o).firstOrNull { it.talent.name == talentOf(old[0][0]) } }
    val k = newK.coerceIn(1, chain?.hits?.size ?: step.k)
    val reps = newReps.coerceAtLeast(1)
    val built = ArrayList<RotationHit>()
    for (r in 0 until reps) for (i in 0 until k) {
        val h = old.getOrNull(r)?.getOrNull(i)
            ?: old[0].getOrNull(i)?.snapshot()?.toHit()
            ?: if (chain != null && owner != null) RotationBuilder.toHit(owner, chain.talent, chain.hits[i]) else null
        if (h != null) built += h
    }
    repeat(step.length) { list.removeAt(step.start) }
    list.addAll(step.start, built)
}

// ---------------- tarjetas de la secuencia (estilo Team) ----------------
@Composable
private fun StepCardFrame(
    expanded: Boolean, color: Color, header: @Composable RowScope.() -> Unit, onToggle: () -> Unit,
    summary: @Composable () -> Unit, content: @Composable () -> Unit
) {
    val primary = MaterialTheme.colorScheme.primary
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.10f).compositeOver(MaterialTheme.colorScheme.surface)),
        border = BorderStroke(1.dp, primary.copy(alpha = if (expanded) 0.9f else 0.35f))
    ) {
        Column(Modifier.fillMaxWidth().animateContentSize()) {
            Row(
                Modifier.fillMaxWidth().clickable(onClick = onToggle).padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                header()
                Icon(
                    if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = if (expanded) "Plegar" else "Desplegar",
                    tint = MaterialTheme.colorScheme.secondary
                )
            }
            Column(Modifier.fillMaxWidth().padding(start = 12.dp, end = 12.dp, bottom = 12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                HorizontalDivider(color = primary.copy(alpha = 0.2f))
                if (expanded) content() else summary()
            }
        }
    }
}

@Composable
private fun ShareBar(share: Float, color: Color) {
    LinearProgressIndicator(
        progress = { share.coerceIn(0f, 1f) },
        modifier = Modifier.fillMaxWidth().height(5.dp).clip(RoundedCornerShape(3.dp)),
        color = color, trackColor = color.copy(alpha = 0.2f)
    )
}

/** Un golpe suelto (habilidad, definitiva, cargado, descendente, pasiva…). */
@Composable
private fun StepCard(
    main: Character, owner: Character?, hit: RotationHit, number: Int, res: HitResult?, total: Float,
    onUp: (() -> Unit)?, onDown: (() -> Unit)?
) {
    var open by remember { mutableStateOf(false) }
    val color = hit.kind.color()
    StepCardFrame(
        expanded = open, color = color, onToggle = { open = !open },
        header = {
            KindBadge(hit.kind, 34.dp)
            Column(Modifier.weight(1f)) {
                Text("$number. ${hit.name.ifBlank { "Golpe" }}", fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(
                    owner?.name ?: "${hit.owner} (fuera del equipo, sin daño)",
                    fontSize = 11.sp, color = if (owner == null) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.secondary
                )
            }
            if (res != null && owner != null) {
                Column(horizontalAlignment = Alignment.End) {
                    Text(formatDamage(res.damage), fontWeight = FontWeight.Bold, fontSize = 15.sp, color = color)
                    if (hit.count != 1f) Text("×${fmtNum(hit.count)}", fontSize = 11.sp, color = gray)
                }
            }
        },
        summary = {
            if (res != null && owner != null) {
                Text("Prom. ${formatDamage(res.damage)} · Crít. ${formatDamage(res.crit)} · Sin crít. ${formatDamage(res.nonCrit)}", fontSize = 11.sp, color = gray)
                if (total > 0f) ShareBar(res.damage / total, color)
            }
        }
    ) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { hit.count = (hit.count - 1f).coerceAtLeast(1f) }, modifier = Modifier.size(40.dp)) { Text("−", fontSize = 20.sp) }
            Text("×${fmtNum(hit.count)}", fontWeight = FontWeight.Bold)
            IconButton(onClick = { hit.count += 1f }, modifier = Modifier.size(40.dp)) { Icon(Icons.Default.Add, "Más") }
            ActionRowInline(onUp, onDown) { main.rotation.remove(hit) }
        }
        if (res != null && owner != null) {
            Text("Prom. ${formatDamage(res.damage)} · Crít. ${formatDamage(res.crit)} · Sin crít. ${formatDamage(res.nonCrit)}", fontSize = 11.sp, color = gray)
        }
        HitEditor(owner ?: main, hit)
    }
}

@Composable
private fun RowScope.ActionRowInline(onUp: (() -> Unit)?, onDown: (() -> Unit)?, onDelete: () -> Unit) {
    Spacer(Modifier.weight(1f))
    IconButton(onClick = { onUp?.invoke() }, enabled = onUp != null, modifier = Modifier.size(40.dp)) { Icon(Icons.Default.KeyboardArrowUp, "Subir") }
    IconButton(onClick = { onDown?.invoke() }, enabled = onDown != null, modifier = Modifier.size(40.dp)) { Icon(Icons.Default.KeyboardArrowDown, "Bajar") }
    IconButton(onClick = onDelete, modifier = Modifier.size(40.dp)) { Icon(Icons.Default.Delete, "Eliminar", tint = MaterialTheme.colorScheme.error) }
}

/** Bloque de ataques normales en cadena (attack:n). Los golpes no se pueden quitar ni reordenar por separado. */
@Composable
private fun ChainCard(
    main: Character, owner: Character?, step: ChainStep, number: Int, result: RotationResult,
    onUp: (() -> Unit)?, onDown: (() -> Unit)?
) {
    var open by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<RotationHit?>(null) }
    val color = HitKind.Normal.color()
    val hits = (0 until step.length).map { main.rotation[step.start + it] }
    val damage = (0 until step.length).sumOf { (result.hits.getOrNull(step.start + it)?.damage ?: 0f).toDouble() }.toFloat()
    val first = hits.first()
    val chain = owner?.let { o -> RotationBuilder.chains(o).firstOrNull { it.talent.name == talentOf(first) } }
    val label = if (step.reps > 1 && chain?.hits?.size != step.k) "${step.reps}× attack:${step.k}" else "attack:${step.length}"

    StepCardFrame(
        expanded = open, color = color, onToggle = { open = !open },
        header = {
            KindBadge(HitKind.Normal, 34.dp)
            Column(Modifier.weight(1f)) {
                Text("$number. $label", fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1)
                Text(
                    (owner?.name ?: "${first.owner} (fuera del equipo, sin daño)") + (chain?.takeIf { it.enhanced }?.let { " · ${it.label}" } ?: ""),
                    fontSize = 11.sp, color = if (owner == null) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.secondary,
                    maxLines = 1, overflow = TextOverflow.Ellipsis
                )
            }
            if (owner != null) Text(formatDamage(damage), fontWeight = FontWeight.Bold, fontSize = 15.sp, color = color)
        },
        summary = {
            Text("${step.k * step.reps} golpes · 1-Hit → ${step.k}-Hit" + if (step.reps > 1) " ×${step.reps}" else "", fontSize = 11.sp, color = gray)
            if (owner != null && result.total > 0f) ShareBar(damage / result.total, color)
        }
    ) {
        Stepper("Golpes por cadena", step.k, 1, chain?.hits?.size ?: step.k) { rebuildChain(main, owner, step, it, step.reps) }
        Stepper("Repeticiones", step.reps, 1, 20) { rebuildChain(main, owner, step, step.k, it) }
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text("Siempre desde el primer golpe", fontSize = 11.sp, color = gray)
            ActionRowInline(onUp, onDown) { repeat(step.length) { main.rotation.removeAt(step.start) } }
        }
        hits.forEachIndexed { i, h ->
            val r = result.hits.getOrNull(step.start + i)
            Column(Modifier.fillMaxWidth()) {
                Row(Modifier.fillMaxWidth().clickable { editing = if (editing === h) null else h }.padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(h.name, fontSize = 13.sp, modifier = Modifier.weight(1f))
                    if (r != null && owner != null) Text(formatDamage(r.damage), fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = color)
                }
                if (editing === h) HitEditor(owner ?: main, h)
            }
        }
    }
}

// ---------------- editor avanzado de un golpe ----------------
@Composable
private fun HitEditor(owner: Character, hit: RotationHit) {
    val linked = hit.ref?.let { DamageCalculator.findTalentHit(owner, it) }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = hit.name, onValueChange = { hit.name = it },
            label = { Text("Nombre") }, singleLine = true, modifier = Modifier.fillMaxWidth()
        )
        if (linked != null) {
            val level = owner.talentLevel(linked.kind)
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text("Multiplicador: ${fmtNum(linked.mult(level))} % (talento Nv. $level)", modifier = Modifier.weight(1f), fontSize = 13.sp)
                TextButton(onClick = { hit.multiplier = linked.mult(level); hit.ref = null }) { Text("Desvincular") }
            }
        } else {
            NumberField("Multiplicador %", hit.multiplier, Modifier.fillMaxWidth()) { hit.multiplier = it }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            DropdownField("Escala", ScalingStat.entries, hit.scaling, { it.label }, Modifier.weight(1f)) { hit.scaling = it }
            DropdownField("Elemento", ElementType.entries, hit.element, { it.name }, Modifier.weight(1f)) { hit.element = it }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            DropdownField("Reacción", Reaction.entries, hit.reaction, { it.label }, Modifier.weight(1f)) { hit.reaction = it }
            DropdownField("Tipo", HitKind.entries.filter { it != HitKind.All }, hit.kind, { it.shortName() }, Modifier.weight(1f)) { hit.kind = it }
        }
        NumberField("Daño plano", hit.flat, Modifier.fillMaxWidth()) { hit.flat = it }
    }
}

// ---------------- rotaciones guardadas ----------------
@Composable
private fun SavedRotationsCard(main: Character) {
    var name by remember { mutableStateOf("") }
    CollapsibleCard(
        "Rotaciones guardadas",
        summary = {
            if (main.savedRotations.isEmpty()) {
                Text("Guarda la rotación actual para cargarla más tarde.", fontSize = 12.sp, color = gray)
            } else {
                Text("${main.savedRotations.size} guardada(s): " + main.savedRotations.joinToString(" · ") { it.name }, fontSize = 12.sp, color = gray, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
        }
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = name, onValueChange = { name = it }, label = { Text("Nombre") },
                singleLine = true, modifier = Modifier.weight(1f)
            )
            Button(
                enabled = name.isNotBlank() && main.rotation.isNotEmpty(),
                onClick = {
                    main.savedRotations.removeAll { it.name == name.trim() }
                    main.savedRotations.add(SavedRotation(name.trim(), DamageCalculator.rotationSeconds(main, globalConfig.teamMembers()), main.rotation.map { it.snapshot() }))
                    name = ""
                }
            ) { Text("Guardar") }
        }
        if (main.savedRotations.isEmpty()) {
            Text("Guarda la rotación actual para cargarla más tarde.", fontSize = 12.sp, color = gray)
        }
        main.savedRotations.toList().forEach { saved ->
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(saved.name, fontWeight = FontWeight.Bold)
                    Text("${saved.hits.size} golpes · ${fmtNum(saved.seconds)} s", fontSize = 11.sp, color = gray)
                }
                TextButton(onClick = {
                    main.rotation.clear()
                    main.rotation.addAll(saved.hits.map { it.toHit() })
                    main.rotationSeconds = saved.seconds
                }) { Text("Cargar") }
                IconButton(onClick = { main.savedRotations.remove(saved) }) {
                    Icon(Icons.Default.Close, "Borrar", tint = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

@Composable
private fun PairRow(l1: String, v1: Float, s1: (Float) -> Unit, l2: String, v2: Float, s2: (Float) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        NumberField(l1, v1, Modifier.weight(1f), s1)
        NumberField(l2, v2, Modifier.weight(1f), s2)
    }
}


// ---------------- lista de acciones (filas con iconos, estilo «National Team Rotation») ----------------
/**
 * La rotación como una guía visual: una fila por personaje (con su arte de fondo) y, en ella, los iconos de sus
 * acciones en orden (ataque normal NAk ×r, ataque cargado, habilidad, definitiva…). Se toca un icono para editarlo.
 */
@Composable
private fun ActionListCard(main: Character, team: List<Character>, seconds: Float, onEdit: (Int) -> Unit) {
    val actions = RotationActions.actions(main, team)
    MenuCard("Rotación del equipo") {
        Text("Duración: ${"%.1f".format(seconds)} s", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.secondary)
        if (actions.isEmpty()) {
            Text("Vacía. Elige quién actúa y pulsa una acción en «Añadir acción».", fontSize = 12.sp, color = gray)
        }
        var i = 0
        while (i < actions.size) {
            val owner = actions[i].ownerName
            var j = i
            while (j + 1 < actions.size && actions[j + 1].ownerName == owner) j++
            ActionStrip(team.firstOrNull { it.name == owner }, owner, actions.subList(i, j + 1), i, onEdit)
            i = j + 1
        }
        if (actions.isNotEmpty()) {
            Text("Toca un icono para editar la acción.", fontSize = 11.sp, color = gray)
            TextButton(onClick = { main.rotation.clear() }) { Text("Vaciar rotación", color = MaterialTheme.colorScheme.error) }
        }
    }
}

/** Fila de un personaje: arte de fondo, iconos de sus acciones unidos por «+» y su nombre con las acciones. */
@Composable
private fun ActionStrip(character: Character?, ownerName: String, block: List<RotationActions.Action>, firstIndex: Int, onEdit: (Int) -> Unit) {
    val base = character?.element?.backgroundColor ?: Color(0xFF2A2A33)
    Box(Modifier.fillMaxWidth().height(96.dp).clip(RoundedCornerShape(18.dp)).background(base)) {
        if (character != null) {
            Image(
                painter = painterResource(character.splashArtId), contentDescription = null,
                modifier = Modifier.fillMaxSize().alpha(0.55f), contentScale = ContentScale.Crop, alignment = Alignment.TopCenter
            )
        }
        Box(Modifier.matchParentSize().background(Brush.horizontalGradient(listOf(base.copy(alpha = 0.92f), base.copy(alpha = 0.35f)))))
        Row(
            Modifier.fillMaxSize().padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                Modifier.weight(0.62f, fill = false).horizontalScroll(rememberScrollState()),
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                block.forEachIndexed { k, a ->
                    if (k > 0) Text("+", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        AbilityIcon(character, a, 58.dp) { onEdit(firstIndex + k) }
                        val times = if (a.reps > 1) "×${a.reps}" else null
                        if (a.type == RotationActions.Type.ATTACK) {
                            Column {
                                Text("NA${a.k}", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                if (times != null) Text(times, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            }
                        } else if (times != null) {
                            Text(times, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
            Column(Modifier.weight(0.38f)) {
                Text(
                    (character?.name ?: ownerName) + " " + block.joinToString(" > ") { it.label },
                    color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold, maxLines = 3, overflow = TextOverflow.Ellipsis
                )
                if (character == null) Text("fuera del equipo", color = Color(0xFFFFB4AB), fontSize = 10.sp)
            }
        }
    }
}

/**
 * Icono de una acción. Los ataques normales, cargados y descendentes usan el icono del tipo de arma; la habilidad y la
 * definitiva usan el retrato del personaje con una E o una Q. Si en res/drawable existen `talent_<clave>_skill` o
 * `talent_<clave>_burst` (clave de gcsim: hutao, raiden…), se usan esos iconos reales.
 */
@Composable
private fun AbilityIcon(character: Character?, a: RotationActions.Action, size: Dp, onClick: () -> Unit) {
    val ctx = LocalContext.current
    val kind = a.type.kind
    val ring = character?.element?.secondaryColor ?: kind.color()
    val slot = when (a.type) {
        RotationActions.Type.SKILL -> "skill"
        RotationActions.Type.BURST -> "burst"
        else -> null
    }
    val custom = remember(a.key, slot) {
        if (slot == null) 0 else ctx.resources.getIdentifier("talent_${a.key}_$slot", "drawable", ctx.packageName)
    }
    Box(Modifier.size(size).clickable(onClick = onClick)) {
        Box(
            Modifier.matchParentSize().clip(CircleShape)
                .background(Brush.verticalGradient(listOf((character?.element?.primaryColor ?: ring).copy(alpha = 0.9f), Color(0xFF2B1B1B))))
                .border(2.dp, ring, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            when {
                custom != 0 -> Image(painterResource(custom), null, Modifier.fillMaxSize().padding(size * 0.06f))
                character != null && slot == null -> Image(painterResource(character.weaponType.iconId), null, Modifier.fillMaxSize().padding(size * 0.2f))
                character != null -> Image(painterResource(character.imageId), null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                else -> Text(kind.glyph(), color = Color.White, fontWeight = FontWeight.Bold, fontSize = (size.value * 0.4f).sp)
            }
        }
        if (a.type != RotationActions.Type.ATTACK) {
            Box(
                Modifier.align(Alignment.BottomEnd).size(size * 0.38f).clip(CircleShape).background(kind.color()).border(1.dp, Color(0xFF111827), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(kind.glyph(), color = Color(0xFF111827), fontWeight = FontWeight.Bold, fontSize = (size.value * 0.22f).sp)
            }
        }
    }
}

/** Editor de una acción de la lista. */
@Composable
private fun ActionEditDialog(main: Character, team: List<Character>, index: Int, onDismiss: () -> Unit) {
    val actions = RotationActions.actions(main, team)
    val a = actions.getOrNull(index)
    if (a == null) {
        LaunchedEffect(Unit) { onDismiss() }
        return
    }
    val owner = team.firstOrNull { it.name == a.ownerName }
    val firstHit = main.rotation.getOrNull(a.start)
    val color = a.type.kind.color()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                AbilityIcon(owner, a, 44.dp) {}
                Column {
                    Text(a.label, fontWeight = FontWeight.Bold, color = color)
                    Text(a.ownerName, fontSize = 12.sp, color = gray)
                }
            }
        },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                when (a.type) {
                    RotationActions.Type.ATTACK -> {
                        val len = RotationActions.chainLength(main, team, a)
                        if (len > 1) {
                            Stepper("Golpes por cadena", a.k, 1, len) { RotationActions.setAttack(main, team, a, it, a.reps) }
                        }
                        Stepper("Repeticiones", a.reps, 1, 30) { RotationActions.setAttack(main, team, a, a.k, it) }
                        Text(
                            "Los ataques normales siempre empiezan en el golpe 1: NA${a.k} ×${a.reps} = " +
                                (if (a.reps > 1) "${a.reps} veces " else "") + "los golpes 1 a ${a.k}.",
                            fontSize = 11.sp, color = gray
                        )
                        if (owner != null && RotationBuilder.chains(owner).any { it.enhanced }) {
                            CheckRow("Ataques normales mejorados", a.enhanced) { RotationActions.setEnhanced(main, team, a, it) }
                        }
                    }
                    else -> {
                        Stepper("Repeticiones", a.reps, 1, 30) { RotationActions.setRepeat(main, a, it) }
                        val options = if (a.type == RotationActions.Type.OTHER) emptyList() else owner?.let { RotationActions.options(it, a.type) }.orEmpty()
                        if (options.size > 1) {
                            DropdownField(
                                label = "Golpe", options = options,
                                selected = options.firstOrNull { it.second.name == firstHit?.name } ?: options.first(),
                                text = { it.second.name }, modifier = Modifier.fillMaxWidth()
                            ) { RotationActions.setHit(main, team, a, it) }
                        }
                    }
                }
                if (a.type != RotationActions.Type.OTHER && firstHit != null) {
                    DropdownField(
                        label = "Reacción", options = Reaction.entries.toList(), selected = firstHit.reaction,
                        text = { it.label }, modifier = Modifier.fillMaxWidth()
                    ) { RotationActions.setReaction(main, a, it) }
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = { RotationActions.move(main, actions, index, -1) },
                        enabled = index > 0, modifier = Modifier.weight(1f)
                    ) { Text("◀ Antes") }
                    OutlinedButton(
                        onClick = { RotationActions.move(main, actions, index, 1) },
                        enabled = index < actions.size - 1, modifier = Modifier.weight(1f)
                    ) { Text("Después ▶") }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Listo") } },
        dismissButton = {
            TextButton(onClick = { RotationActions.remove(main, a); onDismiss() }) {
                Text("Eliminar", color = MaterialTheme.colorScheme.error)
            }
        }
    )
}

/** Registro de acciones: cuándo empieza cada acción de la lista, cuánto daño hace y qué personaje la realiza. */
@Composable
private fun TimelineCard(main: Character, team: List<Character>, result: RotationResult) {
    val actions = RotationActions.actions(main, team)
    val spans = RotationTiming.schedule(main.rotation.map { RotationTiming.timed(it) }, main.name) { n -> team.firstOrNull { it.name == n }?.element?.name }
    val startOf = HashMap<Int, Float>()
    spans.forEach { sp -> sp.hitIndices.forEach { startOf[it] = sp.startFrame } }
    val seconds = (spans.lastOrNull()?.endFrame ?: 0f) / 60f

    MenuCard("Línea de tiempo · ${"%.1f".format(seconds)} s") {
        if (actions.isEmpty()) {
            Text("Cuando la rotación tenga acciones verás aquí cuándo empieza cada una.", fontSize = 12.sp, color = gray)
        }
        var lastT = 0f
        actions.forEach { a ->
            val t = startOf[a.hitIndices.first()] ?: lastT
            lastT = t
            val damage = a.hitIndices.sumOf { (result.hits.getOrNull(it)?.damage ?: 0f).toDouble() }.toFloat()
            val owner = team.firstOrNull { it.name == a.ownerName }
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("%5.2fs".format(t / 60f), fontFamily = FontFamily.Monospace, fontSize = 12.sp, color = gray)
                if (owner != null) CharacterIcon(owner, Modifier.size(26.dp))
                Column(Modifier.weight(1f)) {
                    Text(a.key, fontFamily = FontFamily.Monospace, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Text(a.label + (a.detail?.let { " · $it" } ?: ""), fontFamily = FontFamily.Monospace, fontSize = 12.sp, color = MaterialTheme.colorScheme.secondary, maxLines = 2, overflow = TextOverflow.Ellipsis)
                }
                if (owner != null) {
                    Column(horizontalAlignment = Alignment.End) {
                        Text(formatDamage(damage), fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                        if (result.total > 0f) Text("${(damage / result.total * 100).toInt()}%", fontSize = 10.sp, color = gray)
                    }
                }
            }
        }
    }
}
