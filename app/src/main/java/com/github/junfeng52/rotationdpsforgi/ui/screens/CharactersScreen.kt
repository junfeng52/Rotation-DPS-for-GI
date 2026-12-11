package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.ui.component.CharacterCard

@Composable
fun CharactersScreen() {
    // rememberSaveable conserva la búsqueda y el filtro si el usuario navega a otro personaje y vuelve
    var query by rememberSaveable { mutableStateOf("") }
    var element by rememberSaveable { mutableStateOf<ElementType?>(null) }

    val filteredList = remember(query, element) {
        val trimmedQuery = query.trim()
        globalConfig.listCharacters.filter { character ->
            (element == null || character.element == element) &&
                    character.name.contains(trimmedQuery, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp)
            .padding(top = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            singleLine = true,
            placeholder = { Text("Buscar personaje") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            FilterChip(
                selected = element == null,
                onClick = { element = null },
                label = { Text("Todos") }
            )
            ElementType.entries.forEach { e ->
                FilterChip(
                    selected = element == e,
                    onClick = { element = if (element == e) null else e },
                    label = { Text(if (e == ElementType.Elementless) "Otro" else e.name) }
                )
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 12.dp)
        ) {
            items(
                items = filteredList,
                key = { it.name },
                contentType = { "character_card" }
            ) { character ->
                val onClick = remember(character.name) {
                    {
                        globalConfig.navController.navigate(Screen.CharacterScreen(character.name)) {
                            launchSingleTop = true
                        }
                    }
                }
                CharacterCard(
                    character = character,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onClick)
                )
            }
        }
    }
}