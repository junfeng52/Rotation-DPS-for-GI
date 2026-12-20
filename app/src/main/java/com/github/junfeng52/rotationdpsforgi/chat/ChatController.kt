package com.github.junfeng52.rotationdpsforgi.chat

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

enum class ChatRole { User, Assistant }

class ChatMessage(
    val role: ChatRole,
    val text: String,
    val proposal: ResolvedProposal? = null,
    val isError: Boolean = false
) {
    /** True cuando el usuario ya ha pulsado «Aplicar al equipo» en esta propuesta. */
    var applied by mutableStateOf(false)
}

/** Estado y lógica del chat. Lo crea GlobalViewModel, así que vive lo mismo que la app (sobrevive a rotaciones). */
class ChatController {
    val messages = mutableStateListOf<ChatMessage>()
    var sending by mutableStateOf(false)
        private set
    var apiKey by mutableStateOf("")
        private set
    var model by mutableStateOf(GeminiClient.DEFAULT_MODEL)
        private set
    val hasKey: Boolean get() = apiKey.isNotBlank()

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private var job: Job? = null
    private var requestId = 0
    private var loaded = false

    fun load(ctx: Context) {
        if (loaded) return
        loaded = true
        val p = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        apiKey = p.getString(KEY_API, "").orEmpty()
        model = p.getString(KEY_MODEL, null)?.takeIf { it.isNotBlank() } ?: GeminiClient.DEFAULT_MODEL
    }

    fun saveSettings(ctx: Context, newKey: String, newModel: String) {
        apiKey = newKey.trim()
        model = newModel.trim().ifEmpty { GeminiClient.DEFAULT_MODEL }
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
            .putString(KEY_API, apiKey).putString(KEY_MODEL, model).apply()
    }

    fun clear() {
        requestId++
        job?.cancel()
        sending = false
        messages.clear()
    }

    fun close() = scope.cancel()

    fun applyProposal(msg: ChatMessage) {
        val p = msg.proposal ?: return
        TeamResolver.apply(p)
        msg.applied = true
    }

    fun send(text: String) {
        val t = text.trim()
        if (t.isEmpty() || sending) return
        if (!hasKey) {
            messages += ChatMessage(ChatRole.Assistant, "Primero configura tu clave de API de Gemini (icono de ajustes).", isError = true)
            return
        }
        messages += ChatMessage(ChatRole.User, t)
        sending = true
        val id = ++requestId

        // Lo que lee estados de Compose se captura aquí, en el hilo principal.
        val snapshot = GameSnapshotFactory.capture()
        val history = buildHistory()
        val client = GeminiClient(apiKey, model)

        job = scope.launch {
            try {
                val reply = withContext(Dispatchers.IO) { callWithRetry(client, ChatPrompt.system(snapshot), history) }
                if (id == requestId) messages += toMessage(reply)
            } catch (e: CancellationException) {
                throw e
            } catch (e: GeminiException) {
                if (id == requestId) messages += ChatMessage(ChatRole.Assistant, e.message ?: "Error de Gemini.", isError = true)
            } catch (e: Exception) {
                if (id == requestId) messages += ChatMessage(ChatRole.Assistant, "Error inesperado: ${e.message ?: e.javaClass.simpleName}", isError = true)
            } finally {
                if (id == requestId) sending = false
            }
        }
    }

    /** Reintenta con espera creciente cuando Gemini está saturado o se alcanza el límite de uso. */
    private suspend fun callWithRetry(client: GeminiClient, system: String, history: List<GeminiTurn>): GeminiReply {
        var attempt = 0
        while (true) {
            try {
                return client.generate(system, history, ChatPrompt.tools())
            } catch (e: GeminiException) {
                if (!e.retryable || attempt >= MAX_RETRIES) throw e
                attempt++
                delay(1500L * attempt)
            }
        }
    }

    private fun toMessage(reply: GeminiReply): ChatMessage {
        val call = reply.functionCalls.firstOrNull { it.name == ChatPrompt.FUNCTION_NAME }
            ?: return ChatMessage(ChatRole.Assistant, reply.text)
        val resolved = TeamResolver.resolve(TeamProposal.fromArgs(call.args))
        if (resolved.members.isEmpty()) {
            val why = resolved.warnings.joinToString("\n")
            return ChatMessage(
                ChatRole.Assistant,
                (reply.text.ifBlank { "No he podido montar un equipo válido con los personajes de la app." } +
                    if (why.isNotEmpty()) "\n\n$why" else "")
            )
        }
        return ChatMessage(ChatRole.Assistant, reply.text, resolved)
    }

    /** Historial reciente en texto. Las propuestas se resumen para que Gemini recuerde qué equipo montó. */
    private fun buildHistory(): List<GeminiTurn> =
        messages.filter { !it.isError }.takeLast(MAX_HISTORY).map { m ->
            val extra = m.proposal?.let { p ->
                "\n[Equipo propuesto «${p.title}»: " + p.members.joinToString(", ") {
                    "${it.character.name} (${it.weapon?.name ?: "arma actual"})"
                } + (if (p.steps.isNotEmpty()) "; rotación de ${p.steps.size} pasos en ${p.seconds.toInt()} s" else "") + "]"
            }.orEmpty()
            GeminiTurn(if (m.role == ChatRole.User) "user" else "model", m.text + extra)
        }

    private companion object {
        const val PREFS = "gemini_chat"
        const val KEY_API = "api_key"
        const val KEY_MODEL = "model"
        const val MAX_HISTORY = 20
        const val MAX_RETRIES = 2
    }
}
