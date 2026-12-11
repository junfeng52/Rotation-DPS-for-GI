package com.github.junfeng52.rotationdpsforgi.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.text.KeyboardOptions

fun fmtNum(v: Float): String = if (v == v.toLong().toFloat()) v.toLong().toString() else "%.2f".format(v)

fun formatDamage(v: Float): String = when {
    v >= 1_000_000f -> "%.2fM".format(v / 1_000_000f)
    v >= 1_000f -> "%.1fK".format(v / 1_000f)
    else -> "%.0f".format(v)
}

fun formatDps(v: Float): String = "%,.0f".format(v)

/** Campo numérico: acepta coma o punto y solo notifica valores válidos. */
@Composable
fun NumberField(label: String, value: Float, modifier: Modifier = Modifier, onValue: (Float) -> Unit) {
    var text by remember { mutableStateOf(fmtNum(value)) }
    LaunchedEffect(value) {
        if (text.replace(',', '.').toFloatOrNull() != value) text = fmtNum(value)
    }
    OutlinedTextField(
        value = text,
        onValueChange = { input ->
            text = input
            input.replace(',', '.').toFloatOrNull()?.let(onValue)
        },
        label = { Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        modifier = modifier
    )
}

@Composable
fun <T> DropdownField(
    label: String,
    options: List<T>,
    selected: T,
    text: (T) -> String,
    modifier: Modifier = Modifier,
    /** Imagen opcional de cada opción (se muestra en la lista y junto a la opción elegida). */
    icon: ((T) -> Int?)? = null,
    /** Si es false, el icono solo aparece en la lista y no en el botón (cuando ya se muestra aparte). */
    iconOnSelected: Boolean = true,
    onSelect: (T) -> Unit
) {
    var open by remember { mutableStateOf(false) }
    Box(modifier) {
        OutlinedButton(onClick = { open = true }, modifier = Modifier.fillMaxWidth()) {
            val selectedIcon = if (iconOnSelected) icon?.invoke(selected) else null
            if (selectedIcon != null) {
                Image(painterResource(selectedIcon), contentDescription = null, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(6.dp))
            }
            Text("$label: ${text(selected)}", maxLines = 1, overflow = TextOverflow.Ellipsis, fontSize = 12.sp)
        }
        DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
            options.forEach { option ->
                val optionIcon = icon?.invoke(option)
                DropdownMenuItem(
                    text = { Text(text(option)) },
                    leadingIcon = if (optionIcon != null) {
                        { Image(painterResource(optionIcon), contentDescription = null, modifier = Modifier.size(36.dp)) }
                    } else null,
                    onClick = { onSelect(option); open = false }
                )
            }
        }
    }
}
