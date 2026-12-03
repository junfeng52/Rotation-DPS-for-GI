package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.ui.component.CharacterCard
import com.github.junfeng52.rotationdpsforgi.viewmodel.GlobalViewModel

@Composable
fun CharacterSelection(onCloseRequest: () -> Unit, onClick: (Character) -> Unit) {
    Dialog(
        onDismissRequest = onCloseRequest,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize(0.9f)
        ) {
            LazyVerticalGrid(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                columns = GridCells.Fixed(3)
            ) {
                items(
                    items = globalConfig.listCharacters,
                    key = { it.name }
                ) { character ->
                    CharacterCard(
                        character,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = {
                                onClick(character)
                                onCloseRequest()
                            }
                            )
                    )
                }
            }
        }
    }
}