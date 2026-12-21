package com.github.junfeng52.rotationdpsforgi.chat

import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import java.net.HttpURLConnection
import java.net.SocketTimeoutException
import java.net.URL
import java.net.UnknownHostException

/** Turno del historial en el formato de Gemini: [role] es "user" o "model". */
data class GeminiTurn(val role: String, val text: String)

class GeminiFunctionCall(val name: String, val args: JSONObject)

/** Respuesta ya digerida: texto libre y/o llamadas a función. */
class GeminiReply(val text: String, val functionCalls: List<GeminiFunctionCall>)

/** Error legible para el usuario. [retryable] = merece la pena reintentar (límite de uso, servidor saturado…). */
class GeminiException(message: String, val httpCode: Int = 0, val retryable: Boolean = false) : IOException(message)

/**
 * Cliente mínimo de la API REST de Gemini (generateContent). Sin dependencias: solo HttpURLConnection y org.json.
 * Es bloqueante: llamar siempre desde Dispatchers.IO.
 *
 * La clave va en la cabecera x-goog-api-key (no en la URL, para que no acabe en logs).
 */
class GeminiClient(
    private val apiKey: String,
    model: String = DEFAULT_MODEL,
    private val baseUrl: String = BASE_URL,
    private val connectTimeoutMs: Int = 15_000,
    private val readTimeoutMs: Int = 90_000
) {
    private val model: String = model.trim().removePrefix("models/").ifEmpty { DEFAULT_MODEL }

    fun generate(
        systemPrompt: String,
        history: List<GeminiTurn>,
        tools: JSONArray? = null
    ): GeminiReply {
        if (apiKey.isBlank()) throw GeminiException("Falta la clave de API de Gemini.")
        if (!MODEL_REGEX.matches(model)) throw GeminiException("El nombre del modelo no es válido: «$model».")
        val contents = normalizeHistory(history)
        if (contents.isEmpty()) throw GeminiException("No hay ningún mensaje que enviar.")

        val body = JSONObject()
            .put("systemInstruction", JSONObject().put("parts", JSONArray().put(JSONObject().put("text", systemPrompt))))
            .put("contents", JSONArray().apply {
                contents.forEach { put(JSONObject().put("role", it.role).put("parts", JSONArray().put(JSONObject().put("text", it.text)))) }
            })
        if (tools != null) {
            body.put("tools", tools)
            body.put("toolConfig", JSONObject().put("functionCallingConfig", JSONObject().put("mode", "AUTO")))
        }

        val conn = URL("$baseUrl/models/$model:generateContent").openConnection() as HttpURLConnection
        try {
            conn.requestMethod = "POST"
            conn.connectTimeout = connectTimeoutMs
            conn.readTimeout = readTimeoutMs
            conn.doOutput = true
            conn.setRequestProperty("Content-Type", "application/json; charset=utf-8")
            conn.setRequestProperty("x-goog-api-key", apiKey)
            conn.outputStream.use { it.write(body.toString().toByteArray(Charsets.UTF_8)) }

            val code = conn.responseCode
            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            val text = stream?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }.orEmpty()
            if (code !in 200..299) throw httpError(code, text)
            return parseReply(text)
        } catch (e: GeminiException) {
            throw e
        } catch (e: UnknownHostException) {
            throw GeminiException("No hay conexión a internet.", retryable = false)
        } catch (e: SocketTimeoutException) {
            throw GeminiException("Gemini tardó demasiado en responder.", retryable = true)
        } catch (e: IOException) {
            throw GeminiException("Error de red: ${e.message ?: e.javaClass.simpleName}", retryable = true)
        } finally {
            conn.disconnect()
        }
    }

    companion object {
        const val BASE_URL = "https://generativelanguage.googleapis.com/v1beta"

        /**
         * Modelo más rápido y barato de la familia 3.5 (Flash-Lite). Editable en los ajustes del chat.
         * No se envían parámetros de muestreo (temperature, top_p, top_k): los modelos 3.x nuevos ya no los admiten.
         */
        const val DEFAULT_MODEL = "gemini-3.5-flash-lite"

        private val MODEL_REGEX = Regex("[A-Za-z0-9._-]+")

        /** Gemini exige que el historial empiece por "user" y alterne roles: fusiona turnos seguidos del mismo rol. */
        fun normalizeHistory(history: List<GeminiTurn>): List<GeminiTurn> {
            val out = ArrayList<GeminiTurn>()
            for (t in history) {
                if (t.text.isBlank()) continue
                if (out.isEmpty() && t.role != "user") continue
                val last = out.lastOrNull()
                if (last != null && last.role == t.role) out[out.lastIndex] = GeminiTurn(t.role, last.text + "\n\n" + t.text)
                else out += t
            }
            return out
        }

        fun parseReply(json: String): GeminiReply {
            val root = try { JSONObject(json) } catch (e: Exception) { throw GeminiException("Respuesta de Gemini ilegible.") }
            val block = root.optJSONObject("promptFeedback")?.optString("blockReason").orEmpty()
            if (block.isNotEmpty()) throw GeminiException("Gemini bloqueó la consulta ($block). Prueba a reformularla.")

            val cand = root.optJSONArray("candidates")?.optJSONObject(0)
                ?: throw GeminiException("Gemini no devolvió ninguna respuesta.")
            val parts = cand.optJSONObject("content")?.optJSONArray("parts") ?: JSONArray()

            val text = StringBuilder()
            val calls = ArrayList<GeminiFunctionCall>()
            for (i in 0 until parts.length()) {
                val p = parts.optJSONObject(i) ?: continue
                if (p.optBoolean("thought", false)) continue
                text.append(p.optString("text"))
                p.optJSONObject("functionCall")?.let {
                    calls += GeminiFunctionCall(it.optString("name"), it.optJSONObject("args") ?: JSONObject())
                }
            }
            if (text.isBlank() && calls.isEmpty()) {
                val why = cand.optString("finishReason")
                throw GeminiException(
                    if (why == "SAFETY" || why == "PROHIBITED_CONTENT") "Gemini no pudo responder a eso por sus filtros de seguridad."
                    else "Gemini devolvió una respuesta vacía${if (why.isNotEmpty()) " ($why)" else ""}."
                )
            }
            return GeminiReply(text.toString().trim(), calls)
        }

        fun httpError(code: Int, body: String): GeminiException {
            val err = runCatching { JSONObject(body).optJSONObject("error") }.getOrNull()
            val detail = err?.optString("message").orEmpty()
            val msg = when {
                code == 400 && detail.contains("API key", ignoreCase = true) -> "La clave de API no es válida. Revísala en los ajustes del chat."
                code == 400 && detail.contains("location", ignoreCase = true) -> "Gemini no está disponible en tu región con esta clave."
                code == 400 -> "Gemini rechazó la petición. ${detail.take(200)}".trim()
                code == 401 || code == 403 -> "Gemini rechazó la clave de API (sin permiso). Comprueba que esté activa. ${detail.take(160)}".trim()
                code == 404 -> "El modelo no existe o no está disponible para tu clave. Cámbialo en los ajustes del chat."
                code == 429 -> "Has alcanzado el límite de uso de Gemini. Espera un poco e inténtalo de nuevo."
                code >= 500 -> "Gemini está saturado o con problemas ahora mismo."
                else -> "Error de Gemini (HTTP $code). ${detail.take(200)}".trim()
            }
            return GeminiException(msg, code, retryable = code == 429 || code >= 500)
        }
    }
}
