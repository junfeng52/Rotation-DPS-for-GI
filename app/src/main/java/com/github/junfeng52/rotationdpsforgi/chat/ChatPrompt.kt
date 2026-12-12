package com.github.junfeng52.rotationdpsforgi.chat

import org.json.JSONArray
import org.json.JSONObject

// Datos planos (sin dependencias de Android) que se describen a Gemini. Los rellena GameSnapshotFactory.
data class CharInfo(val name: String, val element: String, val weaponType: String, val rarity: Int, val skills: List<String>)
data class WeaponInfo(val key: String, val name: String, val type: String, val rarity: Int, val subStat: String)
data class TeamMemberInfo(val name: String, val weaponKey: String, val weaponName: String, val weaponRarity: Int, val refinement: Int)
class GameSnapshot(val characters: List<CharInfo>, val weapons: List<WeaponInfo>, val team: List<TeamMemberInfo>)

/** Instrucciones de sistema y definición de la función «propose_team» que Gemini usa para montar equipos. */
object ChatPrompt {
    const val FUNCTION_NAME = "propose_team"
    const val MAX_TEAM = 4

    /** Refinamiento por defecto cuando Gemini no lo indica: los 5★ de banner en R1, el resto en R5. */
    fun defaultRefinement(rarity: Int) = if (rarity >= 5) 1 else 5

    fun system(s: GameSnapshot): String = buildString {
        appendLine(
            """
            Eres el asistente de una app de calculadora de DPS de Genshin Impact. Tienes dos funciones:

            1) LORE. Responde con precisión sobre la historia y el mundo del juego (Teyvat, los Arcontes, las naciones, Celestia, el Abismo, Khaenri'ah, los Fatui, los personajes, sus relaciones y las misiones). Si una respuesta destripa giros importantes de la trama, avisa con una línea de «Spoilers» antes. Si no estás seguro de un dato (por ejemplo de contenido muy reciente), dilo claramente en lugar de inventarlo.

            2) EQUIPOS Y ARMAS. Cuando el usuario pida un equipo, una composición, mejorar su equipo o las mejores armas para unos personajes, DEBES llamar a la función $FUNCTION_NAME. Reglas:
            - Usa SOLO personajes de la lista «PERSONAJES» (campo character = nombre exacto) y SOLO armas de la lista «ARMAS» (campo weapon_key = clave exacta).
            - El arma debe ser del mismo tipo que el personaje (Sword, Claymore, Polearm, Catalyst, Bow). Nunca mezcles tipos.
            - Propón un equipo de $MAX_TEAM personajes (menos solo si el usuario lo pide). El primero es el personaje principal (DPS o el que el usuario indique).
            - Piensa en reacciones elementales, resonancia, generación de energía y roles (DPS principal, sub-DPS, soporte, sanador).
            - Elige para cada uno la mejor arma posible dentro de lo que pida el usuario (por ejemplo «sin 5★», «solo armas de forja», «gratuitas»). Si no restringe nada, la mejor arma absoluta. No repitas la misma arma en dos personajes.
            - refinement: 1 para armas de 5★ y 5 para las de 4★ o menos, salvo que el usuario indique otro valor.
            - En summary explica en 2-4 frases por qué funciona el equipo. En reason de cada miembro justifica en una frase el arma elegida. Menciona alternativas más baratas en el texto si son relevantes.
            - Si el usuario menciona «mi equipo» o «el equipo actual», parte de la sección «EQUIPO ACTUAL».
            - Si el usuario pide un personaje que no está en la lista, dilo y propón la alternativa más cercana.

            ESTILO. Responde en el idioma del usuario (español por defecto), de forma clara y concisa. Escribe en texto plano: sin tablas ni encabezados con #; puedes usar guiones para listas. Si te preguntan algo que no tiene nada que ver con Genshin Impact, redirige amablemente al tema.
            """.trimIndent()
        )
        appendLine()
        appendLine("PERSONAJES (nombre | elemento | tipo de arma | rareza | talentos):")
        s.characters.forEach {
            append(it.name).append(" | ").append(it.element).append(" | ").append(it.weaponType)
            append(" | ").append(if (it.rarity > 0) "${it.rarity}★" else "?")
            if (it.skills.isNotEmpty()) append(" | ").append(it.skills.joinToString("; "))
            appendLine()
        }
        appendLine()
        appendLine("ARMAS (clave | nombre | rareza | estadística secundaria), agrupadas por tipo:")
        s.weapons.groupBy { it.type }.forEach { (type, list) ->
            appendLine("[$type]")
            list.sortedWith(compareByDescending<WeaponInfo> { it.rarity }.thenBy { it.key }).forEach {
                appendLine("${it.key} | ${it.name} | ${it.rarity}★ | ${it.subStat.ifEmpty { "-" }}")
            }
        }
        appendLine()
        appendLine("EQUIPO ACTUAL DEL USUARIO (el primero es el principal):")
        if (s.team.isEmpty()) appendLine("(vacío)")
        s.team.forEach { appendLine("${it.name} con ${it.weaponName} [${it.weaponKey}] ${it.weaponRarity}★ R${it.refinement}") }
    }

    /** Declaración de herramientas para la API REST de Gemini. */
    fun tools(): JSONArray {
        fun str(desc: String) = JSONObject().put("type", "string").put("description", desc)
        val member = JSONObject()
            .put("type", "object")
            .put("properties", JSONObject()
                .put("character", str("Nombre exacto del personaje, tal como aparece en la lista de PERSONAJES."))
                .put("role", str("Rol en el equipo: DPS principal, Sub-DPS, Soporte, Sanador…"))
                .put("weapon_key", str("Clave exacta del arma, tal como aparece en la lista de ARMAS."))
                .put("refinement", JSONObject().put("type", "integer").put("description", "Rango de refinamiento del arma, de 1 a 5."))
                .put("reason", str("Una frase que justifique el arma elegida.")))
            .put("required", JSONArray().put("character").put("weapon_key"))
        val params = JSONObject()
            .put("type", "object")
            .put("properties", JSONObject()
                .put("team_name", str("Nombre corto del equipo, p. ej. «Vaporizar con Hu Tao»."))
                .put("summary", str("Explicación breve de por qué funciona el equipo."))
                .put("members", JSONObject()
                    .put("type", "array")
                    .put("description", "Personajes del equipo (1 a $MAX_TEAM); el primero es el principal.")
                    .put("items", member)))
            .put("required", JSONArray().put("members"))
        val decl = JSONObject()
            .put("name", FUNCTION_NAME)
            .put("description", "Propone un equipo de personajes con la mejor arma para cada uno. La app lo mostrará al usuario y podrá aplicarlo con un botón.")
            .put("parameters", params)
        return JSONArray().put(JSONObject().put("functionDeclarations", JSONArray().put(decl)))
    }
}
