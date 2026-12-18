package com.github.junfeng52.rotationdpsforgi.ui.screens

import com.github.junfeng52.rotationdpsforgi.ui.component.WeaponIcon
import com.github.junfeng52.rotationdpsforgi.model.GameIcons
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.Ascension
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.weapons.WeaponCatalog
import com.github.junfeng52.rotationdpsforgi.ui.component.ArtifactPieceIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.CharacterIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.CheckRow
import com.github.junfeng52.rotationdpsforgi.ui.component.CompactField
import com.github.junfeng52.rotationdpsforgi.ui.component.DropdownField
import com.github.junfeng52.rotationdpsforgi.ui.component.MenuCard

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
                .clickable { selecting = true }
                .drawBehind {
                    drawRoundRect(
                        color = color, cornerRadius = CornerRadius(18.dp.toPx()),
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

/** Tarjeta compacta: nivel, constelación, talentos y arma de un miembro del equipo. */
@Composable
private fun MemberCard(c: Character, slot: Int, onChange: () -> Unit) {
    val weapon = c.currentWeapon
    val entries = WeaponCatalog.ofType(c.weaponType)
    val gray = Color(0xFF9CA3AF)

    MenuCard(
        if (slot == 0) "Principal" else "Miembro $slot",
//        icon = GameIcons.teamSlot(slot, main = slot == 0)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            CharacterIcon(c, Modifier.size(56.dp).clickable { onChange() })
            Column(Modifier.weight(1f)) {
                Text(c.name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("${c.element.name} · ascensión ${c.ascension}", fontSize = 11.sp, color = gray)
            }
            TextButton(onClick = onChange) { Text("Cambiar", color = MaterialTheme.colorScheme.secondary) }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            CompactField("Nivel", c.level.toFloat(), Modifier.weight(1f)) { c.level = it.toInt().coerceIn(1, 90) }
            CompactField("Const.", c.constelacion.toFloat(), Modifier.weight(1f)) { c.constelacion = it.toInt().coerceIn(0, 6) }
            listOf(HitKind.Normal to "Normal", HitKind.Skill to "E", HitKind.Burst to "Q").forEach { (kind, label) ->
                CompactField(label, (c.talentLevels[kind] ?: 1).toFloat(), Modifier.weight(1f)) {
                    c.talentLevels[kind] = it.toInt().coerceIn(1, 15)
                }
            }
        }
        if (Ascension.isAmbiguous(c.level)) {
            CheckRow("Personaje ascendido (nivel ${c.level})", c.promoted) { c.promoted = it }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.Bottom) {
            WeaponIcon(weapon, Modifier.size(44.dp))
            DropdownField(
                label = "Arma", options = entries, selected = entries.firstOrNull { it.key == weapon.key } ?: entries.first(),
                text = { "${it.rarity}★ ${it.name}" }, modifier = Modifier.weight(2.4f),
                icon = { it.iconId }, iconOnSelected = false
            ) { c.currentWeapon = it.create() }
            CompactField("Nv", weapon.level.toFloat(), Modifier.weight(0.9f)) { weapon.level = it.toInt().coerceIn(1, weapon.maxLevel) }
            CompactField("R", weapon.refinement.toFloat(), Modifier.weight(0.7f)) { weapon.refinement = it.toInt().coerceIn(1, 5) }
        }
        if (Ascension.isAmbiguous(weapon.level, weapon.maxLevel)) {
            CheckRow("Arma ascendida (nivel ${weapon.level})", weapon.promoted) { weapon.promoted = it }
        }
        val openArtifacts = {
            globalConfig.navController.navigate(Screen.CharacterArtifactsScreen(c.name)) { launchSingleTop = true }
        }
        Row(
            Modifier.fillMaxWidth().clickable(onClick = openArtifacts),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                ArtifactType.entries.forEach { type ->
                    ArtifactPieceIcon(c.artifacts.artifactsMap[type]?.set, type, Modifier.size(44.dp))
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("${c.artifacts.artifactsMap.size}/5", fontSize = 11.sp, color = gray)
                TextButton(onClick = openArtifacts) { Text("Artefactos ›", color = MaterialTheme.colorScheme.secondary) }
            }
        }
    }
}
