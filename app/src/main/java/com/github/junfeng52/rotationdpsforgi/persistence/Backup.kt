package com.github.junfeng52.rotationdpsforgi.persistence

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import java.time.LocalDate

/** Acciones de copia de seguridad: abren el selector de archivos del sistema (sin permisos de almacenamiento). */
class BackupActions(val exportData: () -> Unit, val importData: () -> Unit)

private const val MAX_IMPORT_CHARS = 10_000_000

/**
 * Prepara las acciones de exportar/importar y dibuja sus diálogos (elegir cómo importar y mostrar el resultado).
 * Debe llamarse dentro del tema de la app.
 */
@Composable
fun rememberBackupActions(): BackupActions {
    val ctx = LocalContext.current
    var pendingText by remember { mutableStateOf<String?>(null) }
    var message by remember { mutableStateOf<String?>(null) }

    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri: Uri? ->
        if (uri != null) message = writeTo(ctx, uri)
    }
    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        if (uri != null) {
            try {
                pendingText = readFrom(ctx, uri)
            } catch (e: Exception) {
                message = "No se pudo leer el archivo: ${e.message}"
            }
        }
    }

    pendingText?.let { text ->
        AlertDialog(
            onDismissRequest = { pendingText = null },
            title = { Text("Importar datos") },
            text = {
                Text(
                    "Reemplazar borra todos los datos actuales y deja solo los del archivo.\n\n" +
                        "Fusionar actualiza únicamente los personajes que vienen en el archivo y conserva " +
                        "el resto, el equipo actual y los ajustes del enemigo."
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    pendingText = null
                    message = Persistence.importFrom(ctx.applicationContext, text, ImportMode.Replace).message
                }) { Text("Reemplazar") }
            },
            dismissButton = {
                Row {
                    TextButton(onClick = { pendingText = null }) { Text("Cancelar") }
                    TextButton(onClick = {
                        pendingText = null
                        message = Persistence.importFrom(ctx.applicationContext, text, ImportMode.Merge).message
                    }) { Text("Fusionar") }
                }
            }
        )
    }

    message?.let { msg ->
        AlertDialog(
            onDismissRequest = { message = null },
            text = { Text(msg) },
            confirmButton = { TextButton(onClick = { message = null }) { Text("Aceptar") } }
        )
    }

    return BackupActions(
        exportData = { exportLauncher.launch("rotation-dps-${LocalDate.now()}.json") },
        importData = { importLauncher.launch(arrayOf("*/*")) }
    )
}

private fun writeTo(ctx: Context, uri: Uri): String = try {
    val out = ctx.contentResolver.openOutputStream(uri, "wt") ?: error("no se pudo abrir el archivo")
    out.bufferedWriter(Charsets.UTF_8).use { it.write(Persistence.exportJson()) }
    "Datos exportados correctamente."
} catch (e: Exception) {
    "No se pudo exportar: ${e.message}"
}

private fun readFrom(ctx: Context, uri: Uri): String {
    val text = ctx.contentResolver.openInputStream(uri)?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }
        ?: error("no se pudo abrir el archivo")
    require(text.length <= MAX_IMPORT_CHARS) { "el archivo es demasiado grande" }
    return text
}
