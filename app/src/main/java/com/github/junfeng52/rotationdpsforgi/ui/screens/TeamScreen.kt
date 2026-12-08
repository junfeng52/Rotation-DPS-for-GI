package com.github.junfeng52.rotationdpsforgi.ui.screens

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
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.ui.component.CharacterIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.MenuCard
import com.github.junfeng52.rotationdpsforgi.ui.prefab.MenuCardEquipo

@Composable
fun Team() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        MenuCardEquipo()
        (0..3).forEach { TeamSlot(it) }
    }
}

@Composable
private fun TeamSlot(slot: Int) {
    val character = globalConfig.getCharacterTeam(slot)
    var showSelection by remember { mutableStateOf(false) }

    if (character == null) {
        val color = MaterialTheme.colorScheme.secondary
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(88.dp)
                .clickable { showSelection = true }
                .drawBehind {
                    drawRoundRect(
                        color = color,
                        cornerRadius = CornerRadius(12.dp.toPx()),
                        style = Stroke(
                            width = 2.dp.toPx(),
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(16f, 12f))
                        )
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Text("+ Añadir personaje", color = color, fontWeight = FontWeight.SemiBold)
        }
    } else {
        MenuCard("Slot ${slot + 1}") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CharacterIcon(
                    character,
                    Modifier
                        .size(64.dp)
                        .clickable { showSelection = true }
                )
                Column(Modifier.weight(1f)) {
                    Text(character.name, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text(
                        "Nv. ${character.level} · C${character.constelacion}",
                        fontSize = 12.sp,
                        color = Color(0xFF9CA3AF)
                    )
                }
                Text(
                    "Cambiar",
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.clickable { showSelection = true }
                )
            }
        }
    }

    if (showSelection) {
        CharacterSelection(
            onCloseRequest = { showSelection = false },
            onClick = { globalConfig.setCharacterTeam(slot, it) }
        )
    }
}
