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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.ui.component.CharacterCard

/**
 * Selector de personaje con buscador y filtro por elemento.
 * [excluded]: nombres que no se pueden elegir (ya están en el equipo). [onClear]: muestra «Quitar del hueco».
 */
@Composable
fun CharacterSelection(
    onCloseRequest: () -> Unit,
    onClick: (Character) -> Unit,
    excluded: Set<String> = emptySet(),
    onClear: (() -> Unit)? = null
) {
    var query by remember { mutableStateOf("") }
    var element by remember { mutableStateOf<ElementType?>(null) }
    val list = globalConfig.listCharacters.filter {
        it.name !in excluded && (element == null || it.element == element) && (it.name.contains(query.trim(), ignoreCase = true) || it.displayName.contains(query.trim(), ignoreCase = true))
    }

    Dialog(
        onDismissRequest = onCloseRequest,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(0.94f),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = query, onValueChange = { query = it }, singleLine = true,
                    placeholder = { Text("Buscar personaje") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth()
                )
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    FilterChip(selected = element == null, onClick = { element = null }, label = { Text("Todos") })
                    ElementType.entries.forEach { e ->
                        FilterChip(
                            selected = element == e,
                            onClick = { element = if (element == e) null else e },
                            label = { Text(if (e == ElementType.Elementless) "Otro" else e.name) }
                        )
                    }
                }
                if (onClear != null) {
                    TextButton(onClick = { onClear(); onCloseRequest() }) {
                        Text("Quitar del hueco", color = MaterialTheme.colorScheme.error)
                    }
                }
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 8.dp)
                ) {
                    items(items = list, key = { it.name }) { character ->
                        CharacterCard(
                            character,
                            modifier = Modifier.fillMaxWidth().clickable {
                                onClick(character)
                                onCloseRequest()
                            }
                        )
                    }
                }
            }
        }
    }
}
