package com.github.junfeng52.rotationdpsforgi.ui.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material3.Text
import com.github.junfeng52.rotationdpsforgi.model.GlobalViewModel

@Composable
fun BotonDesplegable(opciones: List<String>) {
    var expandido by remember { mutableStateOf(false) }
    var seleccion by remember { mutableStateOf(opciones[0]) }

    Box {
        OutlinedButton(
            onClick = { expandido = true },
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(text = seleccion)

            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = if (expandido) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                contentDescription = "Seleccionar opción"
            )
        }

        DropdownMenu(
            expanded = expandido,
            onDismissRequest = { expandido = false },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.height(200.dp)
        ) {
            opciones.forEach { opcion ->
                DropdownMenuItem(
                    text = { Text(text = opcion) },
                    onClick = {
                        seleccion = opcion
                        expandido = false
                    }
                )
            }
        }
    }
}