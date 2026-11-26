package com.github.junfeng52.rotationdpsforgi

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectorDesplegableM3(opciones: List<String>) {
    val opciones = opciones
    var expandido by remember { mutableStateOf(false) }
    var opcionSeleccionada by remember { mutableStateOf(opciones[0]) }

    ExposedDropdownMenuBox(
        expanded = expandido,
        onExpandedChange = { expandido = !expandido }
    ) {
        // Campo de texto de solo lectura que actúa como botón
        OutlinedTextField(
            value = opcionSeleccionada,
            onValueChange = {},
            readOnly = true, // Evita que se abra el teclado
            label = { Text("Selecciona una opción") },
            trailingIcon = {
                // Flecha que gira automáticamente al abrir/cerrar
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido)
            },
            colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable) // Obligatorio en M3 para anclar el menú
                .fillMaxWidth()
        )

        // Lista desplegable
        ExposedDropdownMenu(
            expanded = expandido,
            onDismissRequest = { expandido = false }
        ) {
            opciones.forEach { opcion ->
                DropdownMenuItem(
                    text = { Text(text = opcion) },
                    onClick = {
                        opcionSeleccionada = opcion
                        expandido = false
                    },
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                )
            }
        }
    }
}

