package com.github.junfeng52.rotationdpsforgi.ui.screens

import com.github.junfeng52.rotationdpsforgi.ui.component.ResImage
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.GameIcons

private val gray = Color(0xFF9CA3AF)

@Composable
fun CharactersScreen() {
    var query by remember { mutableStateOf("") }
    var element by remember { mutableStateOf<ElementType?>(null) }
    var weapon by remember { mutableStateOf<WeaponType?>(null) }
    val nav = globalConfig.navController
    val all = globalConfig.listCharacters
    val list = all.filter {
        (element == null || it.element == element) &&
            (weapon == null || it.weaponType == weapon) &&
            (it.name.contains(query.trim(), ignoreCase = true) || it.displayName.contains(query.trim(), ignoreCase = true))
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp).padding(top = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        OutlinedTextField(
            value = query, onValueChange = { query = it }, singleLine = true,
            placeholder = { Text("Buscar personaje") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { query = "" }) { Icon(Icons.Default.Clear, contentDescription = "Borrar búsqueda") }
                }
            },
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        )

        // Filtro por elemento
        Row(
            Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Pill(selected = element == null, accent = Color(0xFFE5E7EB), onClick = { element = null }) {
                Text("Todos", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            }
            ElementType.entries.forEach { e ->
                Pill(selected = element == e, accent = e.primaryColor, onClick = { element = if (element == e) null else e }) {
                    Box(Modifier.size(9.dp).clip(CircleShape).background(e.secondaryColor))
                    Text(if (e == ElementType.Elementless) "Otro" else e.name, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }

        // Filtro por arma + contador
        Row(verticalAlignment = Alignment.CenterVertically) {
            Row(
                Modifier.weight(1f).horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                WeaponType.entries.forEach { w ->
                    Pill(selected = weapon == w, accent = Color(0xFFE5E7EB), onClick = { weapon = if (weapon == w) null else w }) {
                        Image(painterResource(w.iconId), contentDescription = w.name, modifier = Modifier.size(20.dp))
                    }
                }
            }
            Text("${list.size}/${all.size}", fontSize = 12.sp, color = gray, modifier = Modifier.padding(start = 8.dp))
        }

        if (list.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Ningún personaje coincide con los filtros", color = gray, fontSize = 13.sp)
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(items = list, key = { it.name }, contentType = { "character_tile" }) { character ->
                    CharacterTile(
                        character = character,
                        modifier = Modifier.fillMaxWidth(),
                        onOpen = {
                            nav.navigate(Screen.CharacterScreen(character.name)) { launchSingleTop = true }
                        },
                        onArtifacts = {
                            nav.navigate(Screen.CharacterArtifactsScreen(character.name)) { launchSingleTop = true }
                        }
                    )
                }
            }
        }
    }
}

/** Píldora de filtro con el color de acento indicado. */
@Composable
private fun Pill(selected: Boolean, accent: Color, onClick: () -> Unit, content: @Composable RowScope.() -> Unit) {
    val shape = RoundedCornerShape(50)
    Row(
        modifier = Modifier
            .clip(shape)
            .background(if (selected) accent.copy(alpha = 0.30f) else Color.White.copy(alpha = 0.05f))
            .border(1.dp, if (selected) accent else Color.White.copy(alpha = 0.12f), shape)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        content = content
    )
}

/**
 * Tarjeta de personaje: retrato con degradado del color del elemento, marcador de hueco del equipo,
 * acceso directo a sus artefactos y un resumen (nivel, constelación y piezas equipadas).
 */
@Composable
private fun CharacterTile(
    character: Character,
    modifier: Modifier = Modifier,
    onOpen: () -> Unit,
    onArtifacts: () -> Unit
) {
    val e = character.element
    val shape = RoundedCornerShape(16.dp)
    val teamSlot = (0..3).firstOrNull { globalConfig.getCharacterTeam(it) == character }
    val equipped = character.artifacts.artifactsMap

    Column(
        modifier = modifier
            .border(
                BorderStroke(if (teamSlot != null) 2.dp else 1.dp, if (teamSlot != null) e.secondaryColor else e.primaryColor.copy(alpha = 0.55f)),
                shape
            )
            .clip(shape)
            .background(e.backgroundColor)
            .clickable(onClick = onOpen)
    ) {
        Box(Modifier.fillMaxWidth().aspectRatio(7f / 9f)) {
            ResImage(character.imageId, character.name, Modifier.fillMaxSize(), ContentScale.Crop, targetWidthPx = 384)
            Box(
                Modifier.matchParentSize().background(
                    Brush.verticalGradient(0.50f to Color.Transparent, 1f to e.backgroundColor)
                )
            )
            if (teamSlot != null) {
                Image(
                    painter = painterResource(GameIcons.teamSlot(teamSlot, main = teamSlot == 0)),
                    contentDescription = "Hueco ${teamSlot + 1} del equipo",
                    modifier = Modifier.align(Alignment.TopStart).padding(4.dp).size(22.dp)
                )
            }
            // Acceso directo a los artefactos del personaje
            Box(
                Modifier
                    .align(Alignment.TopEnd)
                    .padding(5.dp)
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(Color(0xAA000000))
                    .border(1.dp, e.secondaryColor.copy(alpha = 0.8f), CircleShape)
                    .clickable(onClick = onArtifacts),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(ArtifactType.Flower.iconId),
                    contentDescription = "Editar artefactos de ${character.name}",
                    modifier = Modifier.size(16.dp)
                )
            }
            Text(
                character.displayName,
                modifier = Modifier.align(Alignment.BottomCenter).padding(horizontal = 4.dp, vertical = 3.dp),
                color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp,
                maxLines = 1, overflow = TextOverflow.Ellipsis
            )
        }
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 7.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Nv.${character.level} · C${character.constelacion}", fontSize = 10.sp, color = e.secondaryColor, maxLines = 1)
            Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                ArtifactType.entries.forEach { type ->
                    Box(
                        Modifier.size(6.dp).clip(CircleShape)
                            .background(if (equipped.containsKey(type)) e.secondaryColor else Color.White.copy(alpha = 0.15f))
                    )
                }
            }
        }
    }
}
