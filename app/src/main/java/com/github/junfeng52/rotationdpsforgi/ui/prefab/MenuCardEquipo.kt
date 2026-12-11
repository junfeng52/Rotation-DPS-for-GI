package com.github.junfeng52.rotationdpsforgi.ui.prefab

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.ui.component.CharacterIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.MenuCard
import com.github.junfeng52.rotationdpsforgi.ui.screens.CharacterSelection

@Composable
fun MenuCardEquipo() {
    var showCharacterSelection by remember { mutableStateOf(false) }
    var selectedSlot: Int by remember { mutableIntStateOf(0) }

    MenuCard("Equipo") {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            (0..3).forEach { slot ->
                CharacterIcon(
                    character = globalConfig.getCharacterTeam(slot),
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .clickable { selectedSlot = slot; showCharacterSelection = true }
                )
            }
        }
    }
    if (showCharacterSelection) {
        val slot = selectedSlot
        CharacterSelection(
            onCloseRequest = { showCharacterSelection = false },
            onClick = { globalConfig.setCharacterTeam(slot, it) },
            // un personaje que ya está en otro hueco no se puede elegir (no hay repetidos)
            excluded = (0..3).filter { it != slot }.mapNotNull { globalConfig.getCharacterTeam(it)?.name }.toSet(),
            onClear = if (slot > 0 && globalConfig.getCharacterTeam(slot) != null) ({ globalConfig.setCharacterTeam(slot, null) }) else null
        )
    }
}
