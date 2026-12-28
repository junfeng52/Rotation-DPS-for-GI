package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.Ascension
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.GameIcons
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.weapons.WeaponCatalog
import com.github.junfeng52.rotationdpsforgi.model.weapons.WeaponEntry
import com.github.junfeng52.rotationdpsforgi.ui.component.ArtifactPieceIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.CharacterIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.CheckRow
import com.github.junfeng52.rotationdpsforgi.ui.component.WeaponIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.fmtNum
import com.github.junfeng52.rotationdpsforgi.ui.component.rarityColor
import com.github.junfeng52.rotationdpsforgi.ui.theme.RotationDPSForGITheme

private val gray = Color(0xFF9CA3AF)

@Composable
fun Team() {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        (0..3).forEach { TeamSlot(it) }
    }
}

@Composable
private fun TeamSlot(slot: Int) {
    val character = globalConfig.getCharacterTeam(slot)
    var selecting by remember { mutableStateOf(false) }

    if (character == null) {
        val color = MaterialTheme.colorScheme.secondary
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(color.copy(alpha = 0.06f))
                .clickable { selecting = true }
                .drawBehind {
                    drawRoundRect(
                        color = color, cornerRadius = CornerRadius(20.dp.toPx()),
                        style = Stroke(width = 2.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(16f, 12f)))
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Image(
                    painter = painterResource(GameIcons.teamSlot(slot)),
                    contentDescription = "Hueco ${slot + 1}",
                    modifier = Modifier.size(28.dp)
                )
                Text("+ Añadir personaje", color = color, fontWeight = FontWeight.SemiBold)
            }
        }
    } else {
        MemberCard(character, slot) { selecting = true }
    }

    if (selecting) {
        CharacterSelection(
            onCloseRequest = { selecting = false },
            onClick = { globalConfig.setCharacterTeam(slot, it) },
            excluded = (0..3).filter { it != slot }.mapNotNull { globalConfig.getCharacterTeam(it)?.name }.toSet(),
            onClear = if (slot > 0 && character != null) ({ globalConfig.setCharacterTeam(slot, null) }) else null
        )
    }
}

/**
 * Tarjeta desplegable de un miembro del equipo.
 * Plegada: resumen de niveles, arma y artefactos. Desplegada: todo se puede modificar.
 */
@Composable
private fun MemberCard(c: Character, slot: Int, onChangeCharacter: () -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    // Cada tarjeta usa los colores del elemento de su personaje.
    RotationDPSForGITheme(element = c.element) {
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
                    Modifier
                        .fillMaxWidth()
                        .clickable { expanded = !expanded }
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CharacterIcon(c, Modifier.size(56.dp))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Image(
                                painter = painterResource(GameIcons.teamSlot(slot, main = slot == 0)),
                                contentDescription = null, modifier = Modifier.size(20.dp)
                            )
                            Text(c.displayName, fontSize = 18.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        Text(
                            (if (slot == 0) "Principal" else "Miembro $slot") + " · ${c.element.name} · ascensión ${c.ascension}",
                            fontSize = 11.sp, color = gray, maxLines = 1, overflow = TextOverflow.Ellipsis
                        )
                    }
                    Icon(
                        if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                        contentDescription = if (expanded) "Plegar" else "Desplegar",
                        tint = secondary
                    )
                }

                if (!expanded) {
                    MemberSummary(c)
                } else {
                    MemberEditor(c, onChangeCharacter)
                }
            }
        }
    }
}

// ---------------------------------------------------------------- resumen (plegada)

@Composable
private fun MemberSummary(c: Character) {
    val weapon = c.currentWeapon
    val secondary = MaterialTheme.colorScheme.secondary
    val normal = c.talentLevels[HitKind.Normal] ?: 1
    val skill = c.talentLevels[HitKind.Skill] ?: 1
    val burst = c.talentLevels[HitKind.Burst] ?: 1

    Column(Modifier.fillMaxWidth().padding(start = 12.dp, end = 12.dp, bottom = 12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        HorizontalDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            InfoChip("Nv. ${c.level}")
            InfoChip("C${c.constelacion}")
            InfoChip("Talentos $normal/$skill/$burst")
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            WeaponIcon(weapon, Modifier.size(40.dp))
            Column(Modifier.weight(1f)) {
                Text(weapon.name, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text("${weapon.rarity}★ · Nv. ${weapon.level} · R${weapon.refinement}", fontSize = 11.sp, color = gray)
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Row(Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                ArtifactType.entries.forEach { type ->
                    ArtifactPieceIcon(c.artifacts.artifactsMap[type]?.set, type, Modifier.size(38.dp))
                }
            }
            Text("${c.artifacts.artifactsMap.size}/5", fontSize = 12.sp, color = secondary, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
internal fun InfoChip(text: String) {
    val primary = MaterialTheme.colorScheme.primary
    Text(
        text, fontSize = 11.sp, fontWeight = FontWeight.SemiBold,
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(primary.copy(alpha = 0.18f))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}

// ---------------------------------------------------------------- edición (desplegada)

@Composable
private fun MemberEditor(c: Character, onChangeCharacter: () -> Unit) {
    val weapon = c.currentWeapon
    val secondary = MaterialTheme.colorScheme.secondary
    var pickingWeapon by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxWidth().padding(start = 12.dp, end = 12.dp, bottom = 12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        HorizontalDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))

        // ----- personaje -----
        SectionHeader("Personaje") {
            TextButton(onClick = onChangeCharacter) { Text("Cambiar personaje", color = secondary, fontSize = 12.sp) }
        }
        LevelRow("Nivel", c.level.toFloat()) { c.level = it.toInt().coerceIn(1, 90) }
        LevelRow("Constelación", c.constelacion.toFloat()) { c.constelacion = it.toInt().coerceIn(0, 6) }
        LevelRow("Talento normal", (c.talentLevels[HitKind.Normal] ?: 1).toFloat()) { c.talentLevels[HitKind.Normal] = it.toInt().coerceIn(1, 15) }
        LevelRow("Habilidad (E)", (c.talentLevels[HitKind.Skill] ?: 1).toFloat()) { c.talentLevels[HitKind.Skill] = it.toInt().coerceIn(1, 15) }
        LevelRow("Definitiva (Q)", (c.talentLevels[HitKind.Burst] ?: 1).toFloat()) { c.talentLevels[HitKind.Burst] = it.toInt().coerceIn(1, 15) }
        if (Ascension.isAmbiguous(c.level)) {
            CheckRow("Personaje ascendido (nivel ${c.level})", c.promoted) { c.promoted = it }
        }

        HorizontalDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f), modifier = Modifier.padding(vertical = 4.dp))

        // ----- arma -----
        SectionHeader("Arma")
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            WeaponIcon(weapon, Modifier.size(72.dp).clickable { pickingWeapon = true })
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(weapon.name, fontWeight = FontWeight.Bold, fontSize = 15.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                Text("${weapon.rarity}★ · ${weapon.type.name}", fontSize = 11.sp, color = gray)
                Text(
                    "Cambiar arma ›", color = secondary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable { pickingWeapon = true }.padding(vertical = 4.dp)
                )
            }
        }
        LevelRow("Nivel", weapon.level.toFloat()) { weapon.level = it.toInt().coerceIn(1, weapon.maxLevel) }
        LevelRow("Refinado", weapon.refinement.toFloat()) { weapon.refinement = it.toInt().coerceIn(1, 5) }
        if (Ascension.isAmbiguous(weapon.level, weapon.maxLevel)) {
            CheckRow("Arma ascendida (nivel ${weapon.level})", weapon.promoted) { weapon.promoted = it }
        }

        HorizontalDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f), modifier = Modifier.padding(vertical = 4.dp))

        // ----- artefactos -----
        val openArtifacts = {
            globalConfig.navController.navigate(Screen.CharacterArtifactsScreen(c.name)) { launchSingleTop = true }
        }
        SectionHeader("Artefactos · ${c.artifacts.artifactsMap.size}/5") {
            TextButton(onClick = openArtifacts) { Text("Editar ›", color = secondary, fontSize = 12.sp) }
        }
        Row(Modifier.fillMaxWidth().clickable(onClick = openArtifacts), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            ArtifactType.entries.forEach { type ->
                ArtifactPieceIcon(c.artifacts.artifactsMap[type]?.set, type, Modifier.size(48.dp))
            }
        }
        ArtifactSetList(c)
    }

    if (pickingWeapon) {
        WeaponPicker(
            type = c.weaponType,
            currentKey = weapon.key,
            onDismiss = { pickingWeapon = false },
            onSelect = { entry -> if (entry.key != weapon.key) c.currentWeapon = entry.create() }
        )
    }
}

@Composable
internal fun SectionHeader(title: String, action: @Composable () -> Unit = {}) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.width(4.dp).height(14.dp).clip(RoundedCornerShape(2.dp)).background(MaterialTheme.colorScheme.primary))
        Spacer(Modifier.width(8.dp))
        Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp, modifier = Modifier.weight(1f))
        action()
    }
}

/** Fila «texto — valor»: la etiqueta a la izquierda y el campo numérico a la derecha. */
@Composable
internal fun LevelRow(label: String, value: Float, onValue: (Float) -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(label, fontSize = 14.sp, modifier = Modifier.weight(1f))
        InlineNumberField(value, Modifier.width(84.dp), onValue)
    }
}

@Composable
internal fun InlineNumberField(value: Float, modifier: Modifier = Modifier, onValue: (Float) -> Unit) {
    var text by remember { mutableStateOf(fmtNum(value)) }
    LaunchedEffect(value) {
        if (text.replace(',', '.').toFloatOrNull() != value) text = fmtNum(value)
    }
    val primary = MaterialTheme.colorScheme.primary
    BasicTextField(
        value = text,
        onValueChange = { input ->
            text = input
            input.replace(',', '.').toFloatOrNull()?.let(onValue)
        },
        singleLine = true,
        textStyle = TextStyle(fontSize = 15.sp, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.SemiBold),
        cursorBrush = SolidColor(primary),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        modifier = modifier
            .background(primary.copy(alpha = 0.16f), RoundedCornerShape(10.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp)
    )
}

// ---------------------------------------------------------------- selector de arma

@Composable
internal fun WeaponPicker(type: WeaponType, currentKey: String, onDismiss: () -> Unit, onSelect: (WeaponEntry) -> Unit) {
    var query by remember { mutableStateOf("") }
    val entries = remember(type) { WeaponCatalog.ofType(type).sortedWith(compareByDescending<WeaponEntry> { it.rarity }.thenBy { it.name }) }
    val list = entries.filter { it.name.contains(query.trim(), ignoreCase = true) }

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(
            modifier = Modifier.fillMaxSize(0.94f),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Elegir arma · ${type.name}", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                OutlinedTextField(
                    value = query, onValueChange = { query = it }, singleLine = true,
                    placeholder = { Text("Buscar arma") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(list, key = { it.key }) { entry ->
                        val selected = entry.key == currentKey
                        val shape = RoundedCornerShape(14.dp)
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .clip(shape)
                                .background(if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.22f) else MaterialTheme.colorScheme.surface)
                                .border(1.dp, if (selected) MaterialTheme.colorScheme.secondary else Color.Transparent, shape)
                                .clickable { onSelect(entry); onDismiss() }
                                .padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            WeaponIcon(entry.iconId, entry.rarity, Modifier.size(48.dp), entry.name)
                            Column(Modifier.weight(1f)) {
                                Text(entry.name, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                Text("${entry.rarity}★", fontSize = 12.sp, color = rarityColor(entry.rarity), fontWeight = FontWeight.Bold)
                            }
                            if (selected) Text("Equipada", fontSize = 11.sp, color = MaterialTheme.colorScheme.secondary)
                        }
                    }
                }
                TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.End)) { Text("Cerrar") }
            }
        }
    }
}
