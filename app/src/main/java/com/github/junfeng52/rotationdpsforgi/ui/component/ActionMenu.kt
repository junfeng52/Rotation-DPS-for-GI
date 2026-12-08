package com.github.junfeng52.rotationdpsforgi.ui.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow

/** Botón que abre un menú de opciones y ejecuta una acción al elegir una (no guarda selección). */
@Composable
fun <T> ActionMenuButton(
    label: String, options: List<T>, text: (T) -> String,
    modifier: Modifier = Modifier, onPick: (T) -> Unit
) {
    var open by remember { mutableStateOf(false) }
    Box(modifier) {
        Button(onClick = { open = true }, modifier = Modifier.fillMaxWidth()) {
            Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
            options.forEach { option ->
                DropdownMenuItem(text = { Text(text(option)) }, onClick = { onPick(option); open = false })
            }
        }
    }
}
