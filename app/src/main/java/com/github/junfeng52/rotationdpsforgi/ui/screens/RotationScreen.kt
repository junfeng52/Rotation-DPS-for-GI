package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.junfeng52.rotationdpsforgi.calc.DamageCalculator
import com.github.junfeng52.rotationdpsforgi.calc.HitResult
import com.github.junfeng52.rotationdpsforgi.calc.RotationBuilder
import com.github.junfeng52.rotationdpsforgi.calc.RotationResult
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
    var picker by remember { mutableStateOf<HitKind?>(null) }
    var expanded by remember { mutableStateOf<RotationHit?>(null) }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(12.dp)
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SummaryCard(main, team, result)

        MenuCard("Añadir a la rotación") {
            Text("¿Quién ataca?", fontSize = 12.sp, color = gray)
            Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                team.forEach { m ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clickable { actorName = m.name }
                            .alpha(if (m.name == actor.name) 1f else 0.45f)
                    ) {
                        CharacterIcon(m, Modifier.size(52.dp))
                        Text(m.name, fontSize = 10.sp, maxLines = 1, fontWeight = if (m.name == actor.name) FontWeight.Bold else FontWeight.Normal)
                    }
                }
            }
            Text("Ataque de ${actor.name}:", fontSize = 12.sp, color = gray)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(HitKind.Normal, HitKind.Charged, HitKind.Plunge, HitKind.Skill, HitKind.Burst, HitKind.Other).forEach { kind ->
                    PaletteButton(kind, Modifier.weight(1f)) {
                        if (kind == HitKind.Other) {
                            val h = RotationHit(name = "Pasiva", element = actor.element, kind = HitKind.Other, owner = actor.name)
                            main.rotation.add(h)
                            expanded = h
                        } else picker = kind
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { main.rotation.addAll(RotationBuilder.quick(actor)) }, modifier = Modifier.weight(1f)) {
                    Text("+ Plantilla E → Q → N", maxLines = 1, fontSize = 12.sp)
                }
                OutlinedButton(
                    onClick = { main.rotation.add(RotationHit(element = actor.element, owner = actor.name)) },
                    modifier = Modifier.weight(1f)
                ) { Text("+ Golpe manual", maxLines = 1, fontSize = 12.sp) }
            }
        }

        MenuCard("Secuencia (${main.rotation.size})") {
            if (main.rotation.isEmpty()) {
                Text("La rotación está vacía. Elige quién ataca y pulsa un tipo de ataque.", fontSize = 12.sp, color = gray)
            }
            main.rotation.toList().forEachIndexed { index, hit ->
                key(hit) {
                    val owner = team.firstOrNull { it.name == hit.owner.ifEmpty { main.name } }
                    StepRow(main, owner, hit, result.hits.getOrNull(index), result.total, expanded == hit) {
                        expanded = if (expanded == hit) null else hit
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

        MenuCard("Buffs manuales · ${actor.name}") {
            val b = actor.buffs
            PairRow("ATQ %", b.atkPct, { b.atkPct = it }, "ATQ plano", b.atkFlat, { b.atkFlat = it })
            PairRow("Bono daño %", b.dmgBonus, { b.dmgBonus = it }, "Bono reacción %", b.reactionBonus, { b.reactionBonus = it })
            PairRow("Prob. crit. %", b.critRate, { b.critRate = it }, "Daño crit. %", b.critDmg, { b.critDmg = it })
            PairRow("Reducc. DEF % (máx. 90)", b.defReduction, { b.defReduction = it }, "Ignorar DEF %", b.defIgnore, { b.defIgnore = it })
            NumberField("Reducc. RES %", b.resShred, Modifier.fillMaxWidth()) { b.resShred = it }
        }

        MenuCard("Enemigo") {
            PairRow("Nivel", EnemyConfig.level, { EnemyConfig.level = it.coerceAtLeast(1f) }, "RES %", EnemyConfig.res, { EnemyConfig.res = it })
        }
    }

    picker?.let { kind -> HitPickerDialog(main, actor, kind, onDismiss = { picker = null }) }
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

// ---------------- selector de ataques ----------------
@Composable
private fun HitPickerDialog(main: Character, actor: Character, kind: HitKind, onDismiss: () -> Unit) {
    val options = RotationBuilder.options(actor, kind)
    val level = actor.talentLevel(kind)
    var added by remember { mutableIntStateOf(0) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text((if (added > 0) "${actor.name} · ${kind.title()} · $added añadidos" else "${actor.name} · ${kind.title()}")) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                if (options.isEmpty()) {
                    Text("No hay datos de talentos para ${actor.name}. Usa «Golpe manual».", fontSize = 13.sp, color = gray)
                } else {
                    Text("Nivel de talento $level", fontSize = 12.sp, color = gray)
                }
                options.forEach { (talent, h) ->
                    Surface(
                        onClick = { main.rotation.add(RotationBuilder.toHit(actor, talent, h)); added++ },
                        shape = RoundedCornerShape(12.dp), color = kind.color().copy(alpha = 0.14f)
                    ) {
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text(h.name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                Text(talent.name, fontSize = 11.sp, color = gray, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            Text("${fmtNum(h.mult(level))} %", fontWeight = FontWeight.Bold, color = kind.color())
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Listo") } },
        dismissButton = if (options.isNotEmpty()) {
            {
                TextButton(onClick = {
                    options.forEach { (t, h) -> main.rotation.add(RotationBuilder.toHit(actor, t, h)) }
                    onDismiss()
                }) { Text("Añadir todos") }
            }
        } else null
    )
}

// ---------------- fila de la secuencia ----------------
@Composable
private fun StepRow(main: Character, owner: Character?, hit: RotationHit, res: HitResult?, total: Float, expanded: Boolean, onToggle: () -> Unit) {
    val index = main.rotation.indexOf(hit)
    Surface(shape = RoundedCornerShape(14.dp), color = hit.kind.color().copy(alpha = 0.10f)) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggle),
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                KindBadge(hit.kind, 34.dp)
                Column(Modifier.weight(1f)) {
                    Text("${index + 1}. ${hit.name.ifBlank { "Golpe" }}", fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(
                        owner?.name ?: "${hit.owner} (fuera del equipo, sin daño)",
                        fontSize = 11.sp, color = if (owner == null) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.secondary
                    )
                    if (res != null && owner != null) {
                        Text("Prom. ${formatDamage(res.damage)} · Crít. ${formatDamage(res.crit)} · Sin crít. ${formatDamage(res.nonCrit)}", fontSize = 11.sp, color = gray)
                    }
                }
            }
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { hit.count = (hit.count - 1f).coerceAtLeast(1f) }, modifier = Modifier.size(40.dp)) { Text("−", fontSize = 20.sp) }
                Text("×${fmtNum(hit.count)}", fontWeight = FontWeight.Bold)
                IconButton(onClick = { hit.count += 1f }, modifier = Modifier.size(40.dp)) { Icon(Icons.Default.Add, "Más") }
                Spacer(Modifier.weight(1f))
                IconButton(onClick = { move(main, hit, -1) }, enabled = index > 0, modifier = Modifier.size(40.dp)) { Icon(Icons.Default.KeyboardArrowUp, "Subir") }
                IconButton(onClick = { move(main, hit, 1) }, enabled = index < main.rotation.size - 1, modifier = Modifier.size(40.dp)) { Icon(Icons.Default.KeyboardArrowDown, "Bajar") }
                IconButton(onClick = onToggle, modifier = Modifier.size(40.dp)) { Icon(Icons.Default.Edit, "Editar") }
                IconButton(onClick = { main.rotation.remove(hit) }, modifier = Modifier.size(40.dp)) {
                    Icon(Icons.Default.Delete, "Eliminar", tint = MaterialTheme.colorScheme.error)
                }
            }
            if (res != null && total > 0f) {
                LinearProgressIndicator(
                    progress = { (res.damage / total).coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = hit.kind.color(), trackColor = hit.kind.color().copy(alpha = 0.2f)
                )
            }
            if (expanded) HitEditor(owner ?: main, hit)
        }
    }
}

private fun move(main: Character, hit: RotationHit, delta: Int) {
    val i = main.rotation.indexOf(hit)
    val j = i + delta
    if (i < 0 || j !in main.rotation.indices) return
    main.rotation.removeAt(i)
    main.rotation.add(j, hit)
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
    MenuCard("Rotaciones guardadas") {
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
