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

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.platform.LocalContext
import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.model.ArtifactItem
import com.github.junfeng52.rotationdpsforgi.model.ArtifactTables
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.model.Inventory
import com.github.junfeng52.rotationdpsforgi.model.SubStat
import com.github.junfeng52.rotationdpsforgi.persistence.GoodIO

private val gray = Color(0xFF9CA3AF)

fun ArtifactType.glyph(): String = when (this) {
    ArtifactType.Flower -> "F"; ArtifactType.Feather -> "P"; ArtifactType.Timepiece -> "R"
    ArtifactType.Goblet -> "C"; ArtifactType.Headgear -> "T"
}

fun ArtifactType.label(): String = when (this) {
    ArtifactType.Flower -> "Flor"; ArtifactType.Feather -> "Pluma"; ArtifactType.Timepiece -> "Reloj"
    ArtifactType.Goblet -> "Cáliz"; ArtifactType.Headgear -> "Tiara"
}

fun StatValueText(stat: StatType, value: Float): String = "${stat.label()} ${stat.format(value)}"

@Composable
fun InventoryScreen() {
    val ctx = LocalContext.current
    val c = globalConfig.currentCharacter
    var slotFilter by remember { mutableStateOf<ArtifactType?>(null) }
    var query by remember { mutableStateOf("") }
    var sort by remember { mutableIntStateOf(0) }
    var editing by remember { mutableStateOf<ArtifactItem?>(null) }
    var creating by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    var pendingImport by remember { mutableStateOf<String?>(null) }

    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            runCatching { ctx.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() } }
                .onSuccess { pendingImport = it }
                .onFailure { message = "No se pudo leer el archivo." }
        }
    }
    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        if (uri != null) {
            runCatching { ctx.contentResolver.openOutputStream(uri)?.bufferedWriter()?.use { it.write(GoodIO.export()) } }
                .onSuccess { message = "Exportados ${Inventory.items.size} artefactos." }
                .onFailure { message = "No se pudo guardar el archivo." }
        }
    }

    val list = Inventory.items
        .filter { (slotFilter == null || it.slot == slotFilter) && (query.isBlank() || it.set.contains(query.trim(), true)) }
        .let { l ->
            when (sort) {
                1 -> l.sortedByDescending { it.level }
                2 -> l.sortedByDescending { it.critValue }
                3 -> l.sortedBy { it.set }
                else -> l.sortedByDescending { it.id }
            }
        }

    Column(Modifier.padding(horizontal = 12.dp).padding(top = 8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            Button(onClick = { creating = true }, modifier = Modifier.weight(1f)) { Text("+ Nuevo", maxLines = 1) }
            OutlinedButton(onClick = { importLauncher.launch(arrayOf("application/json", "text/plain", "*/*")) }, modifier = Modifier.weight(1f)) { Text("Importar", maxLines = 1) }
            OutlinedButton(onClick = { exportLauncher.launch("genshin_dps.good.json") }, modifier = Modifier.weight(1f)) { Text("Exportar", maxLines = 1) }
        }
        OutlinedTextField(
            value = query, onValueChange = { query = it }, singleLine = true,
            placeholder = { Text("Buscar por conjunto") }, modifier = Modifier.fillMaxWidth()
        )
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            FilterChip(selected = slotFilter == null, onClick = { slotFilter = null }, label = { Text("Todos") })
            ArtifactType.entries.forEach { t ->
                FilterChip(selected = slotFilter == t, onClick = { slotFilter = if (slotFilter == t) null else t }, label = { Text(t.label()) })
            }
        }
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("${list.size}/${Inventory.items.size} · Orden:", fontSize = 12.sp, color = gray)
            listOf("Recientes", "Nivel", "Valor crít.", "Conjunto").forEachIndexed { i, s ->
                FilterChip(selected = sort == i, onClick = { sort = i }, label = { Text(s) })
            }
        }
        if (Inventory.items.isEmpty()) {
            Text("El inventario está vacío. Añade artefactos o importa un archivo GOOD (por ejemplo, de Genshin Optimizer o un escáner).", fontSize = 13.sp, color = gray)
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), contentPadding = PaddingValues(bottom = 12.dp)) {
            items(items = list, key = { it.id }) { item ->
                ArtifactCard(
                    item, c.name,
                    onEquip = { Inventory.equip(item, c) { n -> globalConfig.listCharacters.firstOrNull { it.name == n } } },
                    onUnequip = { Inventory.unequip(item) { n -> globalConfig.listCharacters.firstOrNull { it.name == n } } },
                    onEdit = { editing = item },
                    onDelete = {
                        Inventory.unequip(item) { n -> globalConfig.listCharacters.firstOrNull { it.name == n } }
                        Inventory.remove(item)
                    }
                )
            }
        }
    }

    if (creating) {
        ArtifactEditorDialog(null, onDismiss = { creating = false }) { Inventory.add(it); creating = false }
    }
    editing?.let { item ->
        ArtifactEditorDialog(item, onDismiss = { editing = null }) { updated ->
            Inventory.replace(updated)
            if (updated.location.isNotEmpty()) {
                globalConfig.listCharacters.firstOrNull { it.name == updated.location }?.artifacts?.add(updated.toArtifact())
            }
            editing = null
        }
    }
    pendingImport?.let { text ->
        AlertDialog(
            onDismissRequest = { pendingImport = null },
            title = { Text("Importar archivo GOOD") },
            text = { Text("¿Quieres añadir los artefactos al inventario actual o reemplazarlo? También se aplican nivel, constelación, talentos, arma y artefactos equipados de los personajes del archivo.") },
            confirmButton = {
                TextButton(onClick = {
                    message = runCatching { GoodIO.import(text, replaceInventory = false) }.fold(
                        { "Importados: ${it.artifacts} artefactos, ${it.weapons} armas, ${it.characters} personajes. Omitidos: ${it.skipped}." },
                        { "Error: ${it.message}" }
                    )
                    pendingImport = null
                }) { Text("Añadir") }
            },
            dismissButton = {
                TextButton(onClick = {
                    message = runCatching { GoodIO.import(text, replaceInventory = true) }.fold(
                        { "Importados: ${it.artifacts} artefactos, ${it.weapons} armas, ${it.characters} personajes. Omitidos: ${it.skipped}." },
                        { "Error: ${it.message}" }
                    )
                    pendingImport = null
                }) { Text("Reemplazar") }
            }
        )
    }
    message?.let {
        AlertDialog(onDismissRequest = { message = null }, confirmButton = { TextButton(onClick = { message = null }) { Text("Aceptar") } }, text = { Text(it) })
    }
}

@Composable
private fun ArtifactCard(
    item: ArtifactItem, currentName: String,
    onEquip: () -> Unit, onUnequip: () -> Unit, onEdit: () -> Unit, onDelete: () -> Unit
) {
    val primary = MaterialTheme.colorScheme.primary
    Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surface, tonalElevation = 2.dp) {
        Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(shape = RoundedCornerShape(50), color = primary.copy(alpha = 0.25f), modifier = Modifier.size(36.dp)) {
                    Box(contentAlignment = Alignment.Center) { Text(item.slot.glyph(), fontWeight = FontWeight.Bold) }
                }
                Column(Modifier.weight(1f)) {
                    Text(item.set.ifBlank { "Sin conjunto" }, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text("${item.slot.label()} · ${item.rarity}★ · +${item.level}", fontSize = 12.sp, color = gray)
                }
                if (item.location.isNotEmpty()) {
                    AssistChip(onClick = {}, label = { Text(item.location, fontSize = 11.sp, maxLines = 1) })
                }
            }
            Text(StatValueText(item.main, item.mainValue), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
            item.subs.forEach { Text("· " + StatValueText(it.stat, it.value), fontSize = 13.sp) }
            Text("Valor crít. ${"%.1f".format(item.critValue)} · ${"%.1f".format(item.rollEquivalent)} tiradas", fontSize = 11.sp, color = gray)
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                if (item.location == currentName) {
                    TextButton(onClick = onUnequip) { Text("Quitar") }
                } else {
                    TextButton(onClick = onEquip) { Text("Equipar") }
                }
                Spacer(Modifier.weight(1f))
                IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, "Editar") }
                IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, "Eliminar", tint = MaterialTheme.colorScheme.error) }
            }
        }
    }
}

// ---------------- editor ----------------
@Composable
fun ArtifactEditorDialog(initial: ArtifactItem?, onDismiss: () -> Unit, onSave: (ArtifactItem) -> Unit) {
    var set by remember { mutableStateOf(initial?.set ?: GameData.sets.firstOrNull()?.name ?: "") }
    var slot by remember { mutableStateOf(initial?.slot ?: ArtifactType.Flower) }
    var rarity by remember { mutableIntStateOf(initial?.rarity ?: 5) }
    var level by remember { mutableIntStateOf(initial?.level ?: 20) }
    var main by remember { mutableStateOf(initial?.main ?: StatType.Hp) }
    val subStats = remember { mutableStateListOf<StatType?>(null, null, null, null) }
    val subValues = remember { mutableStateListOf(0f, 0f, 0f, 0f) }
    LaunchedEffect(Unit) {
        initial?.subs?.take(4)?.forEachIndexed { i, s -> subStats[i] = s.stat; subValues[i] = s.value }
    }
    val mains = ArtifactTables.mainOptions(slot)
    if (main !in mains) main = mains.first()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial == null) "Nuevo artefacto" else "Editar artefacto") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (GameData.sets.isNotEmpty()) {
                    DropdownField("Conjunto", GameData.sets.map { it.name }, set.takeIf { it in GameData.sets.map { s -> s.name } } ?: GameData.sets.first().name, { it }, Modifier.fillMaxWidth()) { set = it }
                } else {
                    OutlinedTextField(value = set, onValueChange = { set = it }, label = { Text("Conjunto") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    DropdownField("Tipo", ArtifactType.entries, slot, { it.label() }, Modifier.weight(1f)) { slot = it }
                    DropdownField("Rareza", listOf(3, 4, 5), rarity, { "$it★" }, Modifier.weight(1f)) { rarity = it }
                }
                NumberField("Nivel", level.toFloat(), Modifier.fillMaxWidth()) { level = it.toInt().coerceIn(0, 20) }
                DropdownField("Principal", mains, main, { it.label() }, Modifier.fillMaxWidth()) { main = it }
                Text("Valor principal: ${main.format(ArtifactTables.mainValue(rarity, main, level))}", fontSize = 12.sp, color = gray)
                Text("Subestadísticas", fontWeight = FontWeight.Bold)
                for (i in 0 until 4) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        DropdownField("Sub ${i + 1}", listOf<StatType?>(null) + ArtifactTables.subStatTypes.filter { it != main }, subStats[i], { it?.label() ?: "—" }, Modifier.weight(1f)) { subStats[i] = it }
                        if (subStats[i] != null) NumberField("Valor", subValues[i], Modifier.weight(0.8f)) { subValues[i] = it }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val subs = (0 until 4).mapNotNull { i -> subStats[i]?.let { SubStat(it, subValues[i]) } }.filter { it.value > 0f }
                onSave(
                    (initial ?: ArtifactItem(0, set, slot, rarity, level, main, subs))
                        .copy(set = set, slot = slot, rarity = rarity, level = level, main = main, subs = subs)
                )
            }) { Text("Guardar") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } }
    )
}
