package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.ui.component.CharacterCard
import com.github.junfeng52.rotationdpsforgi.viewmodel.GlobalViewModel

@Composable
fun CharactersScreen() {
    Surface(
        modifier = Modifier.padding(10.dp)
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
                var showCharacterScreen: Boolean by remember { mutableStateOf(false) }
                CharacterCard(
                    character,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = {
                            showCharacterScreen = true
                            globalConfig.navController.navigate(Screen.CharacterScreen(character.name)) {
                                launchSingleTop = true
                            }
                        }
                        )
                )
            }
        }
    }
}