package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.model.Artifact
import com.github.junfeng52.rotationdpsforgi.model.ArtifactMain
import com.github.junfeng52.rotationdpsforgi.model.ArtifactSetImages
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.model.GameIcons
import com.github.junfeng52.rotationdpsforgi.model.Stats
import com.github.junfeng52.rotationdpsforgi.ui.component.ArtifactPieceIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.CharacterIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.DropdownField
import com.github.junfeng52.rotationdpsforgi.ui.component.MenuCard
import com.github.junfeng52.rotationdpsforgi.ui.component.StatTile
import com.github.junfeng52.rotationdpsforgi.ui.component.damageBonusStat
import com.github.junfeng52.rotationdpsforgi.ui.component.format
import com.github.junfeng52.rotationdpsforgi.ui.component.label
import com.github.junfeng52.rotationdpsforgi.ui.theme.RotationDPSForGITheme

private val gray = Color(0xFF9CA3AF)

// ---------------------------------------------------------------- reglas de las piezas

/** La flor siempre lleva PV planos y la pluma ATQ plano; el resto de piezas permiten elegir. */
private fun fixedMain(type: ArtifactType): StatType? = when (type) {
    ArtifactType.Flower -> StatType.Hp
    ArtifactType.Feather -> StatType.Atk
    else -> null
}

private val elementDmg = listOf(
    StatType.PyroDMG, StatType.HydroDMG, StatType.ElectroDMG, StatType.CryoDMG,
    StatType.DendroDMG, StatType.AnemoDMG, StatType.GeoDMG, StatType.PhysicalDMG
)

private fun mainOptions(type: ArtifactType): List<StatType> = when (type) {
    ArtifactType.Flower -> listOf(StatType.Hp)
    ArtifactType.Feather -> listOf(StatType.Atk)
    ArtifactType.Timepiece -> listOf(StatType.HpPer, StatType.AtkPer, StatType.DefPer, StatType.ER, StatType.EM)
    ArtifactType.Goblet -> listOf(StatType.HpPer, StatType.AtkPer, StatType.DefPer, StatType.EM) + elementDmg
    ArtifactType.Headgear -> listOf(
        StatType.HpPer, StatType.AtkPer, StatType.DefPer, StatType.EM,
        StatType.CritRate, StatType.CritDMG, StatType.HealingBonus
    )
}

/** Estadística principal con la que se equipa una pieza nueva. */
private fun defaultMain(character: Character, type: ArtifactType): StatType = fixedMain(type) ?: when (type) {
    ArtifactType.Timepiece -> StatType.AtkPer
    ArtifactType.Goblet -> character.element.damageBonusStat()
    else -> StatType.CritRate
}

private val subOptions = listOf(
    StatType.Hp, StatType.HpPer, StatType.Atk, StatType.AtkPer, StatType.Def,
    StatType.DefPer, StatType.CritRate, StatType.CritDMG, StatType.EM, StatType.ER
)

private val quickLevels = listOf(0, 4, 8, 12, 16, 20)

private fun statsOf(vararg pairs: Pair<StatType, Float>): Stats {
    val m = mutableStateMapOf<StatType, Float>()
    pairs.forEach { m[it.first] = it.second }
    return Stats(m)
}

/** Pieza con la estadística principal calculada a partir de su nivel. */
private fun build(type: ArtifactType, main: StatType, level: Int, subs: Stats, set: String): Artifact {
    val lv = level.coerceIn(0, ArtifactMain.MAX_LEVEL)
    return Artifact(type, statsOf(main to ArtifactMain.value(main, lv)), subs, set, lv)
}

private fun setSub(character: Character, type: ArtifactType, sub: StatType, v: Float) {
    val current = character.artifacts.artifactsMap[type] ?: return
    val newSub = Stats(mutableStateMapOf<StatType, Float>().apply {
        putAll(current.subStats.values)
        this[sub] = v
    })
    character.artifacts.add(Artifact(type, current.mainStats, newSub, current.set, current.level))
}

/** Asigna el conjunto; si la pieza no estaba equipada, la equipa a nivel 20 con su estadística por defecto. */
private fun equipWithSet(character: Character, type: ArtifactType, set: String) {
    val current = character.artifacts.artifactsMap[type]
    if (current != null) character.artifacts.add(current.copy(set = set))
    else character.artifacts.add(build(type, defaultMain(character, type), ArtifactMain.MAX_LEVEL, Stats(), set))
}

/** Lista de conjuntos equipados con el número de piezas de cada uno. */
@Composable
fun ArtifactSetList(character: Character) {
    character.artifacts.artifactsMap.values.groupingBy { it.set }.eachCount()
        .filter { it.key.isNotEmpty() }
        .forEach { (set, n) ->
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                ArtifactSetImages.icon(set)?.let { Image(painterResource(it), contentDescription = null, modifier = Modifier.size(24.dp)) }
                Text("$set ($n)", fontSize = 12.sp, color = gray)
            }
        }
}

// ---------------------------------------------------------------- pantalla

/**
 * Editor de artefactos de un personaje concreto. Se abre desde la pestaña Personajes,
 * desde la ficha del personaje o desde la pestaña Team.
 */
@Composable
fun CharacterArtifactsScreen(character: Character) {
    // Corrige datos antiguos: la flor solo puede llevar PV planos y la pluma ATQ plano.
    LaunchedEffect(character) {
        ArtifactType.entries.forEach { type ->
            val forced = fixedMain(type) ?: return@forEach
            val a = character.artifacts.artifactsMap[type] ?: return@forEach
            if (a.mainStats.values.keys.any { it != forced } || a.mainStats[forced] <= 0f) {
                character.artifacts.add(build(type, forced, a.level, a.subStats, a.set))
            }
        }
    }

    // Los colores de la pantalla siguen el elemento del personaje que se está editando.
    RotationDPSForGITheme(element = character.element) {
        val equipped = character.artifacts.artifactsMap.size
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            MenuCard("Artefactos · ${character.displayName}", icon = GameIcons.condensedResin) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    CharacterIcon(character, Modifier.size(64.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(character.displayName, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("${character.element.name} · Nv. ${character.level} · C${character.constelacion}", fontSize = 12.sp, color = gray)
                        Text("Piezas equipadas: $equipped/5", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.secondary)
                    }
                }
                ArtifactSetList(character)
                Text("Despliega una pieza para editarla. Los valores se aplican directamente al cálculo de DPS.", fontSize = 12.sp, color = gray)
            }
            ArtifactType.entries.forEach { type -> ArtifactCard(character, type) }
        }
    }
}

// ---------------------------------------------------------------- tarjeta desplegable

@Composable
private fun ArtifactCard(character: Character, type: ArtifactType) {
    var expanded by remember { mutableStateOf(false) }
    var pickingSet by remember { mutableStateOf(false) }
    val artifact = character.artifacts.artifactsMap[type]
    val mainStat = if (artifact == null) null else fixedMain(type) ?: artifact.mainStats.values.keys.firstOrNull()
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, primary.copy(alpha = if (expanded) 0.9f else 0.45f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(Modifier.fillMaxWidth().animateContentSize()) {
            // ---------- cabecera (siempre visible) ----------
            Row(
                Modifier.fillMaxWidth().clickable { expanded = !expanded }.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ArtifactPieceIcon(artifact?.set, type, Modifier.size(56.dp))
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(type.displayName(), fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    Text(
                        when {
                            artifact == null -> "Sin equipar"
                            artifact.set.isEmpty() -> "Sin conjunto"
                            else -> artifact.set
                        },
                        fontSize = 11.sp, color = gray, maxLines = 1, overflow = TextOverflow.Ellipsis
                    )
                }
                if (artifact != null) {
                    Text("+${artifact.level}", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = secondary)
                }
                Icon(
                    if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = if (expanded) "Plegar" else "Desplegar",
                    tint = secondary
                )
            }

            if (!expanded) ArtifactSummary(artifact, mainStat)
            else ArtifactEditor(character, type, artifact, mainStat, onPickSet = { pickingSet = true })
        }
    }

    if (pickingSet) {
        SetPicker(
            type = type,
            currentSet = artifact?.set,
            onDismiss = { pickingSet = false },
            onSelect = { set -> equipWithSet(character, type, set) }
        )
    }
}

/** Resumen (tarjeta plegada): nivel, estadística principal y subestadísticas con valor. */
@Composable
private fun ArtifactSummary(artifact: Artifact?, mainStat: StatType?) {
    Column(Modifier.fillMaxWidth().padding(start = 12.dp, end = 12.dp, bottom = 12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        HorizontalDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
        if (artifact == null || mainStat == null) {
            Text("Despliega la tarjeta o toca la imagen para equipar esta pieza.", fontSize = 12.sp, color = gray)
            return
        }
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            InfoChip("+${artifact.level}")
            InfoChip("${mainStat.label()} ${mainStat.format(artifact.mainStats[mainStat])}")
        }
        val subs = subOptions.filter { artifact.subStats[it] > 0f }
        if (subs.isEmpty()) {
            Text("Sin subestadísticas", fontSize = 12.sp, color = gray)
        } else {
            subs.chunked(2).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    row.forEach { sub -> StatTile(sub.label(), sub.format(artifact.subStats[sub]), Modifier.weight(1f)) }
                    if (row.size == 1) Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}

/** Edición (tarjeta desplegada). */
@Composable
private fun ArtifactEditor(
    character: Character, type: ArtifactType, artifact: Artifact?, mainStat: StatType?, onPickSet: () -> Unit
) {
    val secondary = MaterialTheme.colorScheme.secondary
    val forced = fixedMain(type)

    Column(Modifier.fillMaxWidth().padding(start = 12.dp, end = 12.dp, bottom = 12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        HorizontalDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))

        // ----- conjunto: se cambia tocando la imagen -----
        SectionHeader("Conjunto") {
            if (artifact != null) {
                TextButton(onClick = { character.artifacts.remove(type) }) { Text("Quitar pieza", color = secondary, fontSize = 12.sp) }
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            ArtifactPieceIcon(artifact?.set, type, Modifier.size(72.dp).clickable(onClick = onPickSet))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    when {
                        artifact == null -> "Sin equipar"
                        artifact.set.isEmpty() -> "Sin conjunto"
                        else -> artifact.set
                    },
                    fontWeight = FontWeight.Bold, fontSize = 15.sp, maxLines = 2, overflow = TextOverflow.Ellipsis
                )
                Text(
                    if (artifact == null) "Elige un conjunto para equipar la pieza" else "Toca la imagen para cambiar de conjunto",
                    fontSize = 11.sp, color = gray
                )
                Text(
                    if (artifact == null) "Equipar ›" else "Cambiar conjunto ›",
                    color = secondary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable(onClick = onPickSet).padding(vertical = 4.dp)
                )
            }
        }

        if (artifact == null || mainStat == null) return@Column

        HorizontalDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f), modifier = Modifier.padding(vertical = 4.dp))

        // ----- estadística principal y nivel -----
        SectionHeader("Atributo principal")
        if (forced != null) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text("Estadística", fontSize = 14.sp, modifier = Modifier.weight(1f))
                Text("${forced.label()} (fija)", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = secondary)
            }
        } else {
            DropdownField(
                label = "Principal",
                options = mainOptions(type),
                selected = mainStat,
                text = { it.label() },
                modifier = Modifier.fillMaxWidth()
            ) { choice -> character.artifacts.add(build(type, choice, artifact.level, artifact.subStats, artifact.set)) }
        }
        LevelRow("Nivel", artifact.level.toFloat()) { v ->
            character.artifacts.add(build(type, mainStat, v.toInt(), artifact.subStats, artifact.set))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            quickLevels.forEach { lv ->
                LevelChip(lv, selected = artifact.level == lv) {
                    character.artifacts.add(build(type, mainStat, lv, artifact.subStats, artifact.set))
                }
            }
        }
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text("Valor principal", fontSize = 14.sp, modifier = Modifier.weight(1f))
            Text(mainStat.format(artifact.mainStats[mainStat]), fontSize = 16.sp, fontWeight = FontWeight.Bold, color = secondary)
        }
        Text("Sube automáticamente con el nivel, igual que en el juego (5★).", fontSize = 11.sp, color = gray)

        HorizontalDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f), modifier = Modifier.padding(vertical = 4.dp))

        // ----- subestadísticas -----
        SectionHeader("Subestadísticas")
        subOptions.forEach { sub ->
            LevelRow(sub.label(), artifact.subStats[sub]) { v -> setSub(character, type, sub, v) }
        }
    }
}

@Composable
private fun LevelChip(level: Int, selected: Boolean, onClick: () -> Unit) {
    val primary = MaterialTheme.colorScheme.primary
    Text(
        "+$level", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
        color = if (selected) Color.White else gray,
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(if (selected) primary.copy(alpha = 0.45f) else Color.White.copy(alpha = 0.05f))
            .border(1.dp, if (selected) primary else Color.White.copy(alpha = 0.12f), RoundedCornerShape(50))
            .clickable(onClick = onClick)
            .padding(horizontal = 11.dp, vertical = 6.dp)
    )
}

// ---------------------------------------------------------------- selector de conjunto

@Composable
private fun SetPicker(type: ArtifactType, currentSet: String?, onDismiss: () -> Unit, onSelect: (String) -> Unit) {
    var query by remember { mutableStateOf("") }
    // Solo conjuntos que tienen esta pieza (los «Prayers…», por ejemplo, solo tienen tiara).
    val names = remember(type) {
        GameData.sets.map { it.name }
            .filter { ArtifactSetImages.of(it, type) != null || ArtifactSetImages.icon(it) == null }
            .sorted()
    }
    val list = names.filter { it.contains(query.trim(), ignoreCase = true) }

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(
            modifier = Modifier.fillMaxSize(0.94f),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Elegir conjunto · ${type.displayName()}", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                OutlinedTextField(
                    value = query, onValueChange = { query = it }, singleLine = true,
                    placeholder = { Text("Buscar conjunto") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    item { SetRow("", "Sin conjunto", type, currentSet == "") { onSelect(""); onDismiss() } }
                    items(list, key = { it }) { name ->
                        SetRow(name, name, type, currentSet == name) { onSelect(name); onDismiss() }
                    }
                }
                TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.End)) { Text("Cerrar") }
            }
        }
    }
}

@Composable
private fun SetRow(set: String, label: String, type: ArtifactType, selected: Boolean, onClick: () -> Unit) {
    val shape = RoundedCornerShape(14.dp)
    Row(
        Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.22f) else MaterialTheme.colorScheme.surface)
            .border(1.dp, if (selected) MaterialTheme.colorScheme.secondary else Color.Transparent, shape)
            .clickable(onClick = onClick)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ArtifactPieceIcon(set, type, Modifier.size(48.dp))
        Text(label, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, modifier = Modifier.weight(1f), maxLines = 2, overflow = TextOverflow.Ellipsis)
        if (selected) Text("Equipado", fontSize = 11.sp, color = MaterialTheme.colorScheme.secondary)
    }
}
