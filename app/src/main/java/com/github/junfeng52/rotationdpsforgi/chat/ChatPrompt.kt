package com.github.junfeng52.rotationdpsforgi.chat

import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType
import com.github.junfeng52.rotationdpsforgi.model.ArtifactTables
import com.github.junfeng52.rotationdpsforgi.model.Reaction
import org.json.JSONArray
import org.json.JSONObject

// Datos planos (sin dependencias de Android) que se describen a Gemini. Los rellena GameSnapshotFactory.
data class CharInfo(
    val name: String, val element: String, val weaponType: String, val rarity: Int, val skills: List<String>,
    /** Golpes de talento utilizables en la rotación, por tipo (p. ej. «Skill: Skill DMG»). */
    val hits: List<String> = emptyList()
)
data class WeaponInfo(val key: String, val name: String, val type: String, val rarity: Int, val subStat: String)
data class TeamMemberInfo(val name: String, val weaponKey: String, val weaponName: String, val weaponRarity: Int, val refinement: Int)
class GameSnapshot(
    val characters: List<CharInfo>, val weapons: List<WeaponInfo>, val team: List<TeamMemberInfo>,
    /** Nombres exactos de los conjuntos de artefactos que conoce la app. */
    val sets: List<String> = emptyList()
)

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
            - NIVELES: en cada miembro rellena normal_level, skill_level y burst_level (niveles de talento base, de 1 a 10; usa 10 en DPS y sub-DPS, y 8-10 en soportes cuyo talento apenas escala; si el usuario da otros valores, respétalos) y weapon_level (de 1 a 90; 90 por defecto, o el que pida el usuario).
            - ARTEFACTOS: en cada miembro rellena el objeto artifacts con la build de artefactos que mejor encaje con su rol:
              * set = nombre EXACTO de la sección «CONJUNTOS DE ARTEFACTOS» (el que da su bonus de 4 piezas, o el principal). second_set solo para builds 2+2 con otro conjunto distinto (si no, déjalo vacío).
              * La flor siempre lleva PV planos y la pluma ATQ plano: no se indican. Elige sands_main (reloj), goblet_main (cáliz) y circlet_main (tiara) usando los nombres de estadística permitidos que indica el esquema.
              * substats = subestadísticas TOTALES sumando las 5 piezas, con valores realistas de una build buena al +20 (en % para las porcentuales; planos para Hp, Atk, Def, EM). Como referencia, un DPS bueno ronda 25-35 de prob. crítica y 60-110 de daño crítico en total, y un soporte prioriza Recarga o Maestría. No incluyas la estadística que ya es atributo principal de una pieza en exceso. La suma de todas no debe pasar de unas 40 tiradas máximas.
            - ROTACIÓN: SIEMPRE incluye también el campo rotation con la mejor rotación que conozcas para ese equipo. Cada paso es {character, kind, hit, count, reaction}:
              * character = un miembro del equipo; kind = Normal, Charged, Plunge, Skill o Burst; hit = nombre EXACTO de un golpe de la sección «GOLPES DE TALENTO» de ese personaje y de ese kind. No inventes golpes.
              * Ordénala como se juega: primero los soportes aplican elementos, buffs y debuffs con su habilidad (Skill) y definitiva (Burst); después el DPS principal usa su habilidad/definitiva y encadena sus ataques normales/cargados. Respeta el orden real de los golpes de una cadena (1-Hit DMG, 2-Hit DMG…).
              * ATAQUES NORMALES EN CADENA: son secuenciales, como en gcsim. Nunca empieces por el segundo golpe: una cadena siempre va desde 1-Hit DMG hasta el golpe que quieras (1-Hit, 2-Hit, 3-Hit…), cada golpe en un paso con count 1, y después puedes repetir la cadena completa desde el primero. Lo mismo vale para los ataques normales mejorados por una habilidad o definitiva (sus golpes «N-Hit DMG» aparecen en la lista de ese personaje).
              * ATAQUES MEJORADOS: no los pidas a mano. Si un personaje tiene ataques normales mejorados por su habilidad o definitiva (Hu Tao, Skirk, Xiao, Raiden, Mavuika, Yoimiya…), tras usar esa acción sus siguientes ataques normales pasan a ser los mejorados automáticamente durante los segundos que dura el modo. Planifica la rotación para que sus ataques normales caigan dentro de esa ventana y no los pongas después de que termine.
              * count = repeticiones de ese golpe (por ejemplo, ticks de una definitiva o varias veces la misma cadena). Usa un paso por golpe y no más de unos 40 pasos en total.
              * reaction (opcional): pon la reacción que ese golpe desencadena en esta rotación (por ejemplo Amplify2 en un golpe Pyro sobre Hydro, Amplify15, Spread, Aggravate, Overloaded…). Omítela si no hay reacción. No repitas como reacción transformativa lo que ya se cuenta en otro paso.
              * La duración NO la indiques: la app la calcula sumando los frames de animación de KQM de cada golpe (ataque normal, cargado, habilidad, definitiva y cambios de personaje). Por eso la rotación debe ser realista: incluye todas las acciones que de verdad se hacen, en orden, y no añadas golpes que no se puedan encadenar. Apunta a una rotación completa de unos 15-25 s.
              * En Skill y Burst, count son instancias de daño (ticks), no lanzamientos: para lanzar dos veces una habilidad usa dos pasos. Varios golpes de un mismo lanzamiento (impacto inicial + daño continuo) seguidos del mismo personaje cuentan como un solo lanzamiento en tiempo.
              * Tras aplicar el equipo, la app deja esa rotación como la actual y la guarda (antes guarda la que hubiera) con el nombre del equipo.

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
        appendLine("GOLPES DE TALENTO por personaje (para el campo hit de la rotación, agrupados por kind):")
        s.characters.filter { it.hits.isNotEmpty() }.forEach {
            appendLine("${it.name} -> ${it.hits.joinToString(" | ")}")
        }
        appendLine()
        appendLine("CONJUNTOS DE ARTEFACTOS (nombre exacto):")
        appendLine(if (s.sets.isEmpty()) "(sin datos)" else s.sets.joinToString(" | "))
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
        fun level(desc: String) = JSONObject().put("type", "integer").put("description", desc)
        fun statEnum(slot: ArtifactType) = JSONObject().put("type", "string").put("enum", JSONArray().apply { ArtifactTables.mainOptions(slot).forEach { put(it.name) } })
        val subStat = JSONObject()
            .put("type", "object")
            .put("properties", JSONObject()
                .put("stat", JSONObject().put("type", "string").put("enum", JSONArray().apply { ArtifactTables.subStatTypes.forEach { put(it.name) } }))
                .put("value", JSONObject().put("type", "number").put("description", "Valor total sumando las 5 piezas (en % para porcentajes).")))
            .put("required", JSONArray().put("stat").put("value"))
        val artifacts = JSONObject()
            .put("type", "object")
            .put("description", "Build de artefactos del personaje (todo al nivel +20, 5★).")
            .put("properties", JSONObject()
                .put("set", str("Nombre exacto del conjunto principal (el del bonus de 4 piezas), de la lista CONJUNTOS DE ARTEFACTOS."))
                .put("second_set", str("Segundo conjunto solo en builds 2+2; vacío si no aplica."))
                .put("sands_main", statEnum(ArtifactType.Timepiece).put("description", "Atributo principal del reloj."))
                .put("goblet_main", statEnum(ArtifactType.Goblet).put("description", "Atributo principal del cáliz."))
                .put("circlet_main", statEnum(ArtifactType.Headgear).put("description", "Atributo principal de la tiara."))
                .put("substats", JSONObject().put("type", "array").put("description", "Subestadísticas totales de las 5 piezas.").put("items", subStat)))
            .put("required", JSONArray().put("set").put("sands_main").put("goblet_main").put("circlet_main").put("substats"))
        val member = JSONObject()
            .put("type", "object")
            .put("properties", JSONObject()
                .put("character", str("Nombre exacto del personaje, tal como aparece en la lista de PERSONAJES."))
                .put("role", str("Rol en el equipo: DPS principal, Sub-DPS, Soporte, Sanador…"))
                .put("weapon_key", str("Clave exacta del arma, tal como aparece en la lista de ARMAS."))
                .put("refinement", JSONObject().put("type", "integer").put("description", "Rango de refinamiento del arma, de 1 a 5."))
                .put("reason", str("Una frase que justifique el arma elegida."))
                .put("normal_level", level("Nivel del talento de ataque normal (1-10)."))
                .put("skill_level", level("Nivel del talento de habilidad elemental (1-10)."))
                .put("burst_level", level("Nivel del talento de definitiva (1-10)."))
                .put("weapon_level", level("Nivel del arma (1-90)."))
                .put("artifacts", artifacts))
            .put("required", JSONArray().put("character").put("weapon_key").put("normal_level").put("skill_level").put("burst_level").put("weapon_level").put("artifacts"))
        val step = JSONObject()
            .put("type", "object")
            .put("properties", JSONObject()
                .put("character", str("Nombre exacto de un miembro del equipo que realiza el golpe."))
                .put("kind", JSONObject().put("type", "string").put("description", "Tipo de golpe.")
                    .put("enum", JSONArray().put("Normal").put("Charged").put("Plunge").put("Skill").put("Burst")))
                .put("hit", str("Nombre exacto del golpe, tal como aparece en GOLPES DE TALENTO para ese personaje y tipo."))
                .put("count", JSONObject().put("type", "number").put("description", "Veces que se repite el golpe (1 por defecto)."))
                .put("reaction", JSONObject().put("type", "string").put("description", "Reacción que desencadena el golpe (opcional).")
                    .put("enum", JSONArray().apply { Reaction.entries.forEach { put(it.name) } })))
            .put("required", JSONArray().put("character").put("kind").put("hit"))
        val params = JSONObject()
            .put("type", "object")
            .put("properties", JSONObject()
                .put("team_name", str("Nombre corto del equipo, p. ej. «Vaporizar con Hu Tao»."))
                .put("summary", str("Explicación breve de por qué funciona el equipo."))
                .put("members", JSONObject()
                    .put("type", "array")
                    .put("description", "Personajes del equipo (1 a $MAX_TEAM); el primero es el principal.")
                    .put("items", member))
                .put("rotation", JSONObject()
                    .put("type", "array")
                    .put("description", "Mejor rotación del equipo, en orden de ejecución.")
                    .put("items", step)))
            .put("required", JSONArray().put("members").put("rotation"))
        val decl = JSONObject()
            .put("name", FUNCTION_NAME)
            .put("description", "Propone un equipo de personajes con su mejor arma, niveles de talento y de arma, artefactos y la mejor rotación. La app lo mostrará al usuario y podrá aplicarlo con un botón.")
            .put("parameters", params)
        return JSONArray().put(JSONObject().put("functionDeclarations", JSONArray().put(decl)))
    }
}
