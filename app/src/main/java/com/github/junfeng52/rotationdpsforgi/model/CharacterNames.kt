package com.github.junfeng52.rotationdpsforgi.model

/**
 * Nombres de los personajes. El identificador interno ([Character.name]) es corto y estable (se guarda en las partidas,
 * en characters.json y en el chat): «Hutao», «Kazuha»… Aquí está el nombre oficial completo que se muestra en pantalla
 * y la clave de los iconos de habilidades (res-char-icon: «hu_tao_skill_1», «kaedehara_kazuha_ult»…).
 */
object CharacterNames {
    private val full = mapOf(
        "Hutao" to "Hu Tao",
        "Ayaka" to "Kamisato Ayaka",
        "Ayato" to "Kamisato Ayato",
        "Heizou" to "Shikanoin Heizou",
        "Itto" to "Arataki Itto",
        "Kazuha" to "Kaedehara Kazuha",
        "Kokomi" to "Sangonomiya Kokomi",
        "Kuki" to "Kuki Shinobu",
        "Lanyan" to "Lan Yan",
        "Raiden" to "Raiden Shogun",
        "Sara" to "Kujou Sara",
        "Yae" to "Yae Miko",
        "Yumemizuki" to "Yumemizuki Mizuki",
        "Yunjin" to "Yun Jin"
    )

    /** Nombre oficial para mostrar («Hu Tao», «Kamisato Ayaka»…). */
    fun displayName(name: String): String = full[name] ?: name

    /** Clave de los iconos del personaje: nombre oficial en minúsculas y con «_» («hu_tao», «kamisato_ayaka»). */
    fun iconKey(name: String): String = displayName(name).lowercase().replace(' ', '_')
}
