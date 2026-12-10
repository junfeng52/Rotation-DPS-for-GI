package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.ui.component.*

import com.github.junfeng52.rotationdpsforgi.calc.DamageCalculator
import com.github.junfeng52.rotationdpsforgi.calc.OptBuild
import com.github.junfeng52.rotationdpsforgi.calc.OptConfig
import com.github.junfeng52.rotationdpsforgi.calc.OptOutput
//import com.github.junfeng52.rotationdpsforgi.calc.Optimizer
import com.github.junfeng52.rotationdpsforgi.calc.SubstatPlan
import com.github.junfeng52.rotationdpsforgi.model.ArtifactItem
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.model.Inventory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private val gray = Color(0xFF9CA3AF)
/**
@Composable
fun OptimizerScreen() {
    var tab by remember { mutableIntStateOf(0) }
    Column {
        TabRow(selectedTabIndex = tab, containerColor = MaterialTheme.colorScheme.background) {
            Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text("Builds") })
            Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text("Subestadísticas") })
        }
        if (tab == 0) BuildsTab() else SubstatsTab()
    }
}

// ---------------- optimizador de builds ----------------
@Composable
private fun BuildsTab() {
    val c = globalConfig.currentCharacter
    val scope = rememberCoroutineScope()
    var setFilter by remember { mutableStateOf<String?>(null) }
    var minEr by remember { mutableFloatStateOf(100f) }
    var minCr by remember { mutableFloatStateOf(0f) }
    var minEm by remember { mutableFloatStateOf(0f) }
    var precision by remember { mutableIntStateOf(1) }
    var useOthers by remember { mutableStateOf(false) }
    var running by remember { mutableStateOf(false) }
    var progress by remember { mutableFloatStateOf(0f) }
    var output by remember { mutableStateOf<OptOutput?>(null) }
    var info by remember { mutableStateOf<String?>(null) }
    var job by remember { mutableStateOf<Job?>(null) }

    val setsInInventory = Inventory.items.map { it.set }.filter { it.isNotBlank() }.distinct().sorted()
    val precisions = listOf("Rápida" to 6, "Normal" to 9, "Precisa" to 14)

    Column(
        Modifier.verticalScroll(rememberScrollState()).padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        MenuCard("Optimizar · ${c.name}") {
            Text(
                "Busca la mejor combinación de 5 artefactos de tu inventario para maximizar el DPS de la rotación actual.",
                fontSize = 12.sp, color = gray
            )
            Text("${Inventory.items.size} artefactos en el inventario · rotación de ${c.rotation.size} golpes", fontSize = 12.sp, color = gray)
            DropdownField(
                "Conjunto 4 piezas", listOf<String?>(null) + setsInInventory, setFilter, { it ?: "Cualquiera" }, Modifier.fillMaxWidth()
            ) { setFilter = it }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                NumberField("Recarga mín. %", minEr, Modifier.weight(1f)) { minEr = it }
                NumberField("Prob. crit. mín. %", minCr, Modifier.weight(1f)) { minCr = it }
            }
            NumberField("Maestría mín.", minEm, Modifier.fillMaxWidth()) { minEm = it }
            DropdownField("Precisión", precisions, precisions[precision], { it.first }, Modifier.fillMaxWidth()) { precision = precisions.indexOf(it) }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Incluir artefactos equipados en otros personajes", Modifier.weight(1f), fontSize = 13.sp)
                Switch(checked = useOthers, onCheckedChange = { useOthers = it })
            }
            if (running) {
                LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth())
                OutlinedButton(onClick = { job?.cancel() }, modifier = Modifier.fillMaxWidth()) { Text("Cancelar") }
            } else {
                Button(
                    enabled = Inventory.items.isNotEmpty() && c.rotation.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        val prepared = Optimizer.prepare(c, OptConfig(setFilter, minEr, minCr, minEm, precisions[precision].second, useOthers))
                        info = "${"%,d".format(prepared.totalCombos)} combinaciones a evaluar"
                        running = true; progress = 0f; output = null
                        job = scope.launch {
                            try {
                                output = withContext(Dispatchers.Default) { prepared.run({ progress = it }, { ensureActive() }) }
                            } finally { running = false }
                        }
                    }
                ) { Text("Optimizar") }
                if (c.rotation.isEmpty()) Text("Define una rotación para poder optimizar.", fontSize = 12.sp, color = MaterialTheme.colorScheme.error)
            }
            info?.let { Text(it, fontSize = 12.sp, color = gray) }
        }

        output?.let { out ->
            if (out.builds.isEmpty()) {
                MenuCard("Resultados") { Text("Ninguna combinación cumple las restricciones. Prueba a bajar los mínimos o a añadir más artefactos.", fontSize = 13.sp) }
            } else {
                MenuCard("Mejores builds") {
                    Text("DPS actual: ${formatDps(out.currentDps)} · ${"%,d".format(out.evaluated)} evaluadas", fontSize = 12.sp, color = gray)
                }
                out.builds.forEachIndexed { i, b -> BuildCard(i + 1, b, out.currentDps) }
            }
        }
    }
}

@Composable
private fun BuildCard(rank: Int, b: OptBuild, current: Float) {
    val c = globalConfig.currentCharacter
    val delta = if (current > 0f) (b.dps / current - 1f) * 100f else 0f
    val sets = b.items.groupingBy { it.set }.eachCount().filter { it.value >= 2 }.entries.joinToString(" · ") { "${it.key} (${it.value})" }
    MenuCard("#$rank · ${formatDps(b.dps)} DPS") {
        Text(
            (if (delta >= 0) "+" else "") + "%.1f %%".format(delta) + " respecto al actual",
            fontWeight = FontWeight.Bold, color = if (delta >= 0) Color(0xFF4ADE80) else MaterialTheme.colorScheme.error
        )
        if (sets.isNotEmpty()) Text(sets, fontSize = 12.sp, color = gray)
        b.items.forEach { a ->
            Text("${a.slot.glyph()} · ${a.set} · ${a.main.label()} ${a.main.format(a.mainValue)} · CV ${"%.0f".format(a.critValue)}", fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        Button(onClick = {
            b.items.forEach { a ->
                val fresh = Inventory.items.firstOrNull { it.id == a.id } ?: a
                Inventory.equip(fresh, c) { n -> globalConfig.listCharacters.firstOrNull { it.name == n } }
            }
        }, modifier = Modifier.fillMaxWidth()) { Text("Equipar esta build") }
    }
}

// ---------------- subestadísticas ideales ----------------
@Composable
private fun SubstatsTab() {
    val c = globalConfig.currentCharacter
    var rolls by remember { mutableIntStateOf(25) }
    var useMax by remember { mutableStateOf(false) }
    var plan by remember { mutableStateOf<SubstatPlan?>(null) }

    Column(
        Modifier.verticalScroll(rememberScrollState()).padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        MenuCard("Subestadísticas ideales · ${c.name}") {
            Text(
                "Reparte un número de tiradas entre las subestadísticas para maximizar el DPS, partiendo de las estadísticas principales y los conjuntos que lleva equipados.",
                fontSize = 12.sp, color = gray
            )
            NumberField("Tiradas totales", rolls.toFloat(), Modifier.fillMaxWidth()) { rolls = it.toInt().coerceIn(1, 100) }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Usar tiradas máximas (en vez de la media)", Modifier.weight(1f), fontSize = 13.sp)
                Switch(checked = useMax, onCheckedChange = { useMax = it })
            }
            Button(
                enabled = c.rotation.isNotEmpty(), modifier = Modifier.fillMaxWidth(),
                onClick = { plan = Optimizer.optimizeSubstats(c, rolls, useMax) }
            ) { Text("Calcular") }
            if (c.rotation.isEmpty()) Text("Define una rotación para poder calcular.", fontSize = 12.sp, color = MaterialTheme.colorScheme.error)
        }
        plan?.let { p ->
            MenuCard("Reparto óptimo") {
                val gain = if (p.baseDps > 0f) (p.dps / p.baseDps - 1f) * 100f else 0f
                Text("${formatDps(p.baseDps)} → ${formatDps(p.dps)} DPS (+${"%.1f".format(gain)} %)", fontWeight = FontWeight.Bold)
                p.rolls.forEach { (stat, n) ->
                    val unit = if (useMax) ArtifactTablesProxy.max(stat) else ArtifactTablesProxy.avg(stat)
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(stat.label())
                        Text("$n tiradas · +${stat.format(n * unit)}", color = gray)
                    }
                }
                Text("Cada pieza admite como máximo 6 tiradas por subestadística; el límite total depende de cuántas piezas tienen esa estadística como principal.", fontSize = 11.sp, color = gray)
            }
        }
    }
}

private object ArtifactTablesProxy {
    fun max(s: com.github.junfeng52.rotationdpsforgi.enumerator.StatType) = com.github.junfeng52.rotationdpsforgi.model.ArtifactTables.maxSub(s)
    fun avg(s: com.github.junfeng52.rotationdpsforgi.enumerator.StatType) = com.github.junfeng52.rotationdpsforgi.model.ArtifactTables.avgSub(s)
}
*/