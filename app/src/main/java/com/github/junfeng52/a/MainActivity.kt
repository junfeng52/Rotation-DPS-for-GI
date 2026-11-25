package com.example.genshincalc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val vm: CalcViewModel = viewModel()
            // El fondo y los colores cambian con el elemento del personaje
            GenshinTheme(vm.state.character.element) {
                CalculatorScreen(vm)
            }
        }
    }
}

@Composable
fun CalculatorScreen(vm: CalcViewModel) {
    val s = vm.state
    val result = vm.compute()
    val plan = remember(s) { vm.optimize() }

    LazyColumn(
        Modifier.fillMaxSize().systemBarsPadding(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Genshin Damage Calculator", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("Fórmulas KQM · tema: ${s.character.element.label}", color = MaterialTheme.colorScheme.secondary)
        }

        // ---------- Resultado ----------
        item { ResultCard(result) }

        // ---------- Personaje ----------
        item {
            Section("Personaje") {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(GameData.characters) { c ->
                        FilterChip(
                            selected = c == s.character,
                            onClick = { vm.selectCharacter(c) },
                            label = { Text(c.name) },
                            leadingIcon = {
                                Box(Modifier.size(12.dp).clip(CircleShape).background(c.element.palette().primary))
                            }
                        )
                    }
                }
                Text("Nivel del personaje: ${s.charLevel}")
                Slider(
                    value = s.charLevel.toFloat(), valueRange = 1f..100f,
                    onValueChange = { v -> vm.update { copy(charLevel = v.toInt()) } }
                )
                Text(
                    "Stats base a nivel 90 (el nivel solo afecta DEF enemiga y reacciones).",
                    fontSize = 11.sp, color = Color.White.copy(alpha = 0.6f)
                )
                Picker("Arma", GameData.weapons, s.weapon, { it.name }) { w -> vm.update { copy(weapon = w) } }
            }
        }

        // ---------- Habilidad ----------
        item {
            Section("Habilidad y reacción") {
                Picker("Habilidad", s.character.abilities, s.ability, { it.name }) { vm.selectAbility(it) }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumField("Mult. % (${s.ability.scaling.label})", s.multiplier, Modifier.weight(1f), s.ability) {
                        vm.update { copy(multiplier = it) }
                    }
                    NumField("2º mult. % (${s.ability.secondScaling.label})", s.secondMultiplier, Modifier.weight(1f), s.ability) {
                        vm.update { copy(secondMultiplier = it) }
                    }
                }
                NumField("Daño plano extra", s.flatAdd, Modifier.fillMaxWidth()) { vm.update { copy(flatAdd = it) } }
                Picker("Reacción", Reaction.values().toList(), s.reaction, { it.label }) { r ->
                    vm.update { copy(reaction = r) }
                }
            }
        }

        // ---------- Artefactos ----------
        item {
            Section("Artefactos (totales sumados)") {
                GameData.editableStats.chunked(2).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        row.forEach { st ->
                            NumField(st.label, s.artifacts[st] ?: 0.0, Modifier.weight(1f)) {
                                vm.setArtifact(st, it)
                            }
                        }
                        if (row.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
                Text(
                    "Tip: pon aquí el ATQ extra de conversiones (Paramita de Hu Tao, etc.) como ATQ plano.",
                    fontSize = 11.sp, color = Color.White.copy(alpha = 0.6f)
                )
            }
        }

        // ---------- Buffs de equipo ----------
        item {
            Section("Buffs de equipo / debuffs") {
                GameData.buffs.forEach { b ->
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text(b.label, Modifier.weight(1f), fontSize = 14.sp)
                        Switch(checked = b in s.activeBuffs, onCheckedChange = { vm.toggleBuff(b) })
                    }
                }
            }
        }

        // ---------- Enemigo ----------
        item {
            Section("Enemigo") {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumField("Nivel", s.enemyLevel.toDouble(), Modifier.weight(1f)) {
                        vm.update { copy(enemyLevel = it.toInt().coerceIn(1, 120)) }
                    }
                    NumField("RES % (negativo permitido)", s.enemyRes, Modifier.weight(1f)) {
                        vm.update { copy(enemyRes = it) }
                    }
                }
            }
        }

        // ---------- Optimizador ----------
        item {
            Section("Optimizador de substats") {
                Text("Rolls a repartir: ${s.optimizerRolls}")
                Slider(
                    value = s.optimizerRolls.toFloat(), valueRange = 0f..40f, steps = 39,
                    onValueChange = { v -> vm.update { copy(optimizerRolls = v.toInt()) } }
                )
                if (plan.rolls.isEmpty()) {
                    Text("Sin rolls asignados.")
                } else {
                    plan.rolls.entries.sortedByDescending { it.value }.forEach { (stat, n) ->
                        val total = plan.extra[stat] ?: 0.0
                        val txt = if (stat.isPercent) "+${total.f1()}%" else "+${total.f0()}"
                        Text("• ${stat.label}: $n rolls ($txt)")
                    }
                    Text(
                        "Daño promedio con el reparto: ${plan.average.f0()}",
                        fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Composable
fun ResultCard(r: DamageResult) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("Daño promedio", color = MaterialTheme.colorScheme.secondary)
            Text(r.average.f0(), fontSize = 40.sp, fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.primary)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Sin crítico: ${r.nonCrit.f0()}")
                Text("Crítico: ${r.crit.f0()}")
            }
            HorizontalDivider(color = Color.White.copy(alpha = 0.2f))
            r.breakdown.forEach { (k, v) ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(k, fontSize = 13.sp, color = Color.White.copy(alpha = 0.7f))
                    Text(v, fontSize = 13.sp)
                }
            }
        }
    }
}

@Composable
fun Section(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.08f)),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.primary)
            content()
        }
    }
}

@Composable
fun NumField(
    label: String,
    value: Double,
    modifier: Modifier = Modifier,
    resetKey: Any? = null,
    onValue: (Double) -> Unit
) {
    var text by remember(resetKey) { mutableStateOf(if (value % 1.0 == 0.0) value.toLong().toString() else value.toString()) }
    OutlinedTextField(
        value = text,
        onValueChange = { t ->
            text = t
            t.toDoubleOrNull()?.let(onValue) ?: if (t.isBlank() || t == "-") onValue(0.0)
        },
        label = { Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis, fontSize = 12.sp) },
        singleLine = true,
        modifier = modifier
    )
}

@Composable
fun <T> Picker(label: String, items: List<T>, selected: T, text: (T) -> String, onSelect: (T) -> Unit) {
    var open by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(onClick = { open = true }, modifier = Modifier.fillMaxWidth()) {
            Text("$label: ${text(selected)}", maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
            items.forEach {
                DropdownMenuItem(text = { Text(text(it)) }, onClick = { onSelect(it); open = false })
            }
        }
    }
}
