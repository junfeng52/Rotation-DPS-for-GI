package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.junfeng52.rotationdpsforgi.chat.ChatMessage
import com.github.junfeng52.rotationdpsforgi.chat.ChatRole
import com.github.junfeng52.rotationdpsforgi.chat.GeminiClient
import com.github.junfeng52.rotationdpsforgi.chat.ResolvedProposal
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.ui.component.CharacterIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.MenuCard
import com.github.junfeng52.rotationdpsforgi.ui.component.WeaponIcon

private val Gray = Color(0xFF9CA3AF)
private val ErrorBg = Color(0xFF7F1D1D)

private val Suggestions = listOf(
    "Cuéntame el lore de Khaenri'ah y la caída de su reino",
    "¿Quién es Celestia y qué quiere realmente?",
    "Crea un equipo para Hu Tao con las mejores armas",
    "Monta un equipo Hydro de reacciones con Furina",
    "Mejora mi equipo actual con mejores armas"
)

@Composable
fun ChatScreen() {
    val chat = globalConfig.chat
    val messages = chat.messages
    var input by rememberSaveable { mutableStateOf("") }
    var showSettings by remember { mutableStateOf(false) }
    val listState = rememberLazyListState()

    // Baja al último mensaje (o al indicador «pensando») cuando algo cambia.
    LaunchedEffect(messages.size, chat.sending) {
        val last = messages.size + (if (chat.sending) 1 else 0) - 1
        if (last >= 0) listState.animateScrollToItem(last)
    }

    fun submit(text: String) {
        if (text.isBlank()) return
        if (!chat.hasKey) {
            showSettings = true
            return
        }
        chat.send(text)
        input = ""
    }

    Column(Modifier.fillMaxSize().navigationBarsPadding().imePadding()) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 8.dp), horizontalArrangement = Arrangement.End) {
            IconButton(onClick = { chat.clear() }, enabled = messages.isNotEmpty()) {
                Icon(Icons.Default.Delete, contentDescription = "Borrar conversación", tint = if (messages.isNotEmpty()) Color.White else Gray)
            }
            IconButton(onClick = { showSettings = true }) {
                Icon(Icons.Default.Settings, contentDescription = "Ajustes de Gemini", tint = Color.White)
            }
        }

        if (!chat.hasKey) {
            KeyBanner(onClick = { showSettings = true })
        }

        Box(Modifier.weight(1f).fillMaxWidth()) {
            if (messages.isEmpty() && !chat.sending) {
                EmptyState(onPick = { submit(it) })
            } else {
                LazyColumn(
                    state = listState,
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(messages) { msg -> MessageRow(msg, onApply = { chat.applyProposal(msg) }) }
                    if (chat.sending) item { TypingBubble() }
                }
            }
        }

        Row(
            Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Pregunta por el lore o pide un equipo…", fontSize = 14.sp) },
                maxLines = 4,
                shape = RoundedCornerShape(20.dp)
            )
            IconButton(
                onClick = { submit(input) },
                enabled = input.isNotBlank() && !chat.sending,
                modifier = Modifier.size(52.dp)
            ) {
                Icon(
                    Icons.Default.Send, contentDescription = "Enviar",
                    tint = if (input.isNotBlank() && !chat.sending) MaterialTheme.colorScheme.secondary else Gray
                )
            }
        }
    }

    if (showSettings) SettingsDialog(onDismiss = { showSettings = false })
}

@Composable
private fun KeyBanner(onClick: () -> Unit) {
    Box(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 4.dp)
            .clip(RoundedCornerShape(14.dp))
            .border(1.dp, MaterialTheme.colorScheme.secondary, RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(12.dp)
    ) {
        Text(
            "Para usar el chat necesitas una clave de API de Gemini. Toca aquí para configurarla.",
            fontSize = 13.sp, color = Color.White
        )
    }
}

@Composable
private fun EmptyState(onPick: (String) -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Asistente de Teyvat", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Text(
            "Pregúntame por la historia del mundo o pídeme un equipo: lo monto con las mejores armas y lo aplico por ti.",
            fontSize = 13.sp, color = Gray, modifier = Modifier.padding(top = 6.dp, bottom = 16.dp)
        )
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Suggestions.forEach { s ->
                Box(
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.6f), RoundedCornerShape(14.dp))
                        .clickable { onPick(s) }
                        .padding(horizontal = 14.dp, vertical = 10.dp)
                ) { Text(s, fontSize = 14.sp, color = Color.White) }
            }
        }
    }
}

@Composable
private fun MessageRow(msg: ChatMessage, onApply: () -> Unit) {
    val isUser = msg.role == ChatRole.User
    Column(
        Modifier.fillMaxWidth(),
        horizontalAlignment = if (isUser) Alignment.End else Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (msg.text.isNotBlank()) {
            val shape = RoundedCornerShape(16.dp)
            val bubble = Modifier.widthIn(max = 330.dp).clip(shape).let {
                when {
                    msg.isError -> it.background(ErrorBg)
                    isUser -> it.background(MaterialTheme.colorScheme.primary.copy(alpha = 0.85f))
                    else -> it.background(MaterialTheme.colorScheme.surface)
                        .border(BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)), shape)
                }
            }.padding(horizontal = 12.dp, vertical = 9.dp)
            Box(bubble) {
                if (isUser || msg.isError) {
                    Text(msg.text, color = Color.White, fontSize = 15.sp, lineHeight = 21.sp)
                } else {
                    SelectionContainer {
                        Text(renderChatText(msg.text), color = Color.White, fontSize = 15.sp, lineHeight = 21.sp)
                    }
                }
            }
        }
        msg.proposal?.let { ProposalCard(msg, it, onApply) }
    }
}

@Composable
private fun TypingBubble() {
    Row(
        Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        CircularProgressIndicator(Modifier.size(16.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.secondary)
        Text("Pensando…", fontSize = 13.sp, color = Gray)
    }
}

/** Equipo propuesto por Gemini, ya validado contra los datos de la app, con botón para aplicarlo. */
@Composable
private fun ProposalCard(msg: ChatMessage, p: ResolvedProposal, onApply: () -> Unit) {
    MenuCard(p.title) {
        if (p.summary.isNotBlank()) Text(p.summary, fontSize = 13.sp, color = Gray, lineHeight = 18.sp)

        p.members.forEach { m ->
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                CharacterIcon(m.character, Modifier.size(48.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        if (m.role.isBlank()) m.character.displayName else "${m.character.displayName} · ${m.role}",
                        fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.White
                    )
                    val w = m.weapon
                    Text(
                        if (w != null) "${w.rarity}★ ${w.name} (R${m.refinement})" else "Conserva su arma actual",
                        fontSize = 12.sp, color = MaterialTheme.colorScheme.secondary
                    )
                    val talents = listOfNotNull(m.normalLevel, m.skillLevel, m.burstLevel)
                    val extra = buildList {
                        if (talents.size == 3) add("Talentos ${m.normalLevel}/${m.skillLevel}/${m.burstLevel}")
                        m.weaponLevel?.let { add("Arma Nv. $it") }
                    }.joinToString(" · ")
                    if (extra.isNotEmpty()) Text(extra, fontSize = 12.sp, color = Color.White)
                    m.artifacts?.let { a ->
                        Text("Artefactos: ${a.setText}", fontSize = 12.sp, color = Color.White, lineHeight = 16.sp)
                        Text(a.mainsText, fontSize = 11.sp, color = Gray, lineHeight = 15.sp)
                        if (a.subsText.isNotEmpty()) Text("Subs: ${a.subsText}", fontSize = 11.sp, color = Gray, lineHeight = 15.sp)
                    }
                    if (m.reason.isNotBlank()) Text(m.reason, fontSize = 11.sp, color = Gray, lineHeight = 15.sp)
                }
                m.weapon?.let { WeaponIcon(it.iconId, it.rarity, Modifier.size(44.dp), it.name) }
            }
        }

        if (p.steps.isNotEmpty()) {
            Text("Rotación · ${Math.round(p.seconds * 10f) / 10f} s (según frames de KQM)", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.White)
            val shown = p.steps.take(16)
            shown.forEachIndexed { i, st ->
                Text(
                    "${i + 1}. ${st.character.displayName} · ${st.hitName}" +
                        (if (st.count != 1f) " ×${if (st.count % 1f == 0f) st.count.toInt() else st.count}" else "") +
                        (if (st.reaction != com.github.junfeng52.rotationdpsforgi.model.Reaction.None) " (${st.reaction.label})" else ""),
                    fontSize = 12.sp, color = Gray, lineHeight = 16.sp
                )
            }
            if (p.steps.size > shown.size) Text("… y ${p.steps.size - shown.size} pasos más", fontSize = 12.sp, color = Gray)
        }

        p.warnings.forEach { Text("⚠ $it", fontSize = 11.sp, color = Color(0xFFFBBF24), lineHeight = 15.sp) }

        Button(onClick = onApply, enabled = !msg.applied, modifier = Modifier.fillMaxWidth()) {
            Text(if (msg.applied) "Aplicado ✓" else if (p.steps.isEmpty()) "Aplicar al equipo" else "Aplicar equipo y rotación")
        }
        if (msg.applied) {
            Text(
                if (p.steps.isEmpty()) "Puedes revisarlo y ajustarlo en la pantalla Team."
                else "La rotación quedó como la actual y guardada como «${p.title.trim().take(40)}»; la anterior se guardó como «Anterior». Revísala en Rotación.",
                fontSize = 11.sp, color = Gray
            )
        }
    }
}

@Composable
private fun SettingsDialog(onDismiss: () -> Unit) {
    val chat = globalConfig.chat
    val ctx = LocalContext.current.applicationContext
    val uriHandler = LocalUriHandler.current
    var key by remember { mutableStateOf(chat.apiKey) }
    var model by remember { mutableStateOf(chat.model) }
    var showKey by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Ajustes de Gemini") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    "Necesitas una clave de API de Google AI Studio. Se guarda solo en este dispositivo y se envía únicamente a Google.",
                    fontSize = 12.sp, color = Gray
                )
                OutlinedTextField(
                    value = key,
                    onValueChange = { key = it },
                    label = { Text("Clave de API") },
                    singleLine = true,
                    visualTransformation = if (showKey) VisualTransformation.None else PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    TextButton(onClick = { showKey = !showKey }) { Text(if (showKey) "Ocultar" else "Mostrar") }
                    TextButton(onClick = { uriHandler.openUri("https://aistudio.google.com/apikey") }) { Text("Obtener clave") }
                }
                OutlinedTextField(
                    value = model,
                    onValueChange = { model = it },
                    label = { Text("Modelo") },
                    supportingText = { Text("Por defecto: ${GeminiClient.DEFAULT_MODEL}", fontSize = 11.sp) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { chat.saveSettings(ctx, key, model); onDismiss() }) { Text("Guardar") }
        },
        dismissButton = {
            Row {
                if (chat.hasKey) TextButton(onClick = { chat.saveSettings(ctx, "", model); onDismiss() }) { Text("Borrar clave") }
                TextButton(onClick = onDismiss) { Text("Cancelar") }
            }
        }
    )
}

private val BoldRegex = Regex("\\*\\*(.+?)\\*\\*")
private val HeaderRegex = Regex("^\\s*#{1,6}\\s+")
private val BulletRegex = Regex("^(\\s*)[*\\-]\\s+")

/** Gemini a veces responde con un poco de markdown: se convierten negritas, viñetas y encabezados a texto plano con estilo. */
internal fun renderChatText(raw: String): AnnotatedString = buildAnnotatedString {
    raw.lines().forEachIndexed { i, original ->
        if (i > 0) append('\n')
        var line = original.trimEnd().replace(HeaderRegex, "")
        line = line.replace(BulletRegex) { it.groupValues[1] + "• " }
        var last = 0
        for (m in BoldRegex.findAll(line)) {
            append(line.substring(last, m.range.first))
            withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(m.groupValues[1]) }
            last = m.range.last + 1
        }
        append(line.substring(last))
    }
}
