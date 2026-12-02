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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.ui.component.CharacterIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.MenuCard
import com.github.junfeng52.rotationdpsforgi.ui.screens.CharacterSelection
import com.github.junfeng52.rotationdpsforgi.viewmodel.GlobalViewModel

@Composable
fun MenuCardEquipo() {
    var showCharacterSelection by remember { mutableStateOf(false) }
    var selectedSlot: Int by remember { mutableIntStateOf(0) }
    MenuCard("Equipo") {
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            CharacterIcon(
                character = globalConfig.currentCharacter,
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f)
                    .clickable(onClick = {
                        selectedSlot = 0
                        showCharacterSelection = true
                    })
            )
            CharacterIcon(
                character = globalConfig.currentTeam[1],
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f)
                    .clickable(onClick = {
                        selectedSlot = 1
                        showCharacterSelection = true
                    })
            )
            CharacterIcon(
                character =  globalConfig.currentTeam[2],
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f)
                    .clickable(onClick = {
                        selectedSlot = 2
                        showCharacterSelection = true
                    })
            )
            CharacterIcon(
                character =  globalConfig.currentTeam[3],
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f)
                    .clickable(onClick = {
                        selectedSlot = 3
                        showCharacterSelection = true
                    })
            )
        }
    }
    if (showCharacterSelection) {
        CharacterSelection(
            onCloseRequest = { showCharacterSelection = false },
            onClick = {character ->
                if (selectedSlot == 0) {
                    globalConfig.currentCharacter = character
                } else {
                    globalConfig.currentTeam[selectedSlot] = character
                }
            }
        )
    }
}