package com.github.junfeng52.rotationdpsforgi.dpscalc.data

import com.github.junfeng52.rotationdpsforgi.dpscalc.domain.CategoryNames
import com.github.junfeng52.rotationdpsforgi.dpscalc.domain.CharacterProfile
import com.github.junfeng52.rotationdpsforgi.dpscalc.domain.CombatStats
import com.github.junfeng52.rotationdpsforgi.dpscalc.domain.Element
import com.github.junfeng52.rotationdpsforgi.dpscalc.domain.Multipliers
import com.github.junfeng52.rotationdpsforgi.dpscalc.domain.Rotation
import com.github.junfeng52.rotationdpsforgi.dpscalc.domain.Step
import com.github.junfeng52.rotationdpsforgi.dpscalc.domain.Weapon

object Characters {
    private val baseStats = CombatStats(2180.0, 67.4, 142.5, 46.6, 10, 10.0, 100, 950.0)
    private val steps = listOf(Step.E, Step.Q, Step.N3C, Step.N3C, Step.N1C)

    private fun rotations(name: String) = listOf(
        Rotation("Nacional de $name", 20.8, steps),
        Rotation("Burst rápido de $name", 12.4, listOf(Step.E, Step.Q, Step.N1C))
    )

    private fun make(
        name: String, el: Element, role: String, weapon: Weapon, names: CategoryNames,
        mult: Multipliers, burstSec: Int, stats: CombatStats = baseStats
    ) = CharacterProfile(name, el, role, weapon, names, mult, burstSec, stats, rotations(name))

    val all: List<CharacterProfile> = listOf(
        make("Raiden Shogun", Element.ELECTRO, "DPS en campo · Emblema del Destino",
            Weapon("Luz del Segador", 608),
            CategoryNames(
                "Arte secreto: Musou Shinsetsu",
                "Trascendencia: Luz aciaga",
                "Ataques coordinados",
                "Ataques normales"
            ),
            Multipliers(listOf(44.7, 44.0, 26.3), 99.6, 211.0, 721.0, 76.0, 6), 7),
        make("Hu Tao", Element.PYRO, "DPS en campo · Pirotecnia",
            Weapon("Staff of Homa", 608),
            CategoryNames(
                "Danza del Ave Fénix",
                "Paramita Papilio",
                "Llama de Mariposa",
                "Ataques normales"
            ),
            Multipliers(listOf(83.0, 85.0, 107.0), 160.0, 0.0, 617.0, 40.0, 4), 9),
        make("Furina", Element.HYDRO, "Sub-DPS · Salón de Mareas",
            Weapon("Espada de Fontaine", 542),
            CategoryNames(
                "Solo de Gala Final",
                "Solo de Gala",
                "Ensamble de Salón",
                "Ataques normales"
            ),
            Multipliers(listOf(48.0, 44.0, 60.0), 90.0, 140.0, 380.0, 55.0, 5), 10),
        make("Kaedehara Kazuha", Element.ANEMO, "Soporte · Viento Carmesí",
            Weapon("Filo Pluma Dorada", 608),
            CategoryNames("Tormenta de Arces", "Chihayaburu", "Remolino", "Ataques normales"),
            Multipliers(listOf(45.0, 45.0, 60.0), 110.0, 276.0, 524.0, 60.0, 3), 8),
        make("Nahida", Element.DENDRO, "Sub-DPS · Maestra de Sueños",
            Weapon("Rizo Esmeralda", 542),
            CategoryNames(
                "Ilusión Compartida",
                "Todo Sueño Terrenal",
                "Karma Floral",
                "Ataques normales"
            ),
            Multipliers(listOf(40.0, 38.0, 48.0), 80.0, 98.0, 0.0, 130.0, 5), 15),
        make("Ganyu", Element.CRYO, "DPS en campo · Hielo Gélido",
            Weapon("Amos Bow", 608),
            CategoryNames(
                "Rocío Glacial",
                "Flor de Escarcha",
                "Lirio de Hielo",
                "Ataques normales"
            ),
            Multipliers(listOf(31.7, 35.6, 45.0), 230.0, 132.0, 120.0, 65.0, 6), 15),
        make("Zhongli", Element.GEO, "Soporte · Pilar de Roca",
            Weapon("Lanza de Favonius", 565),
            CategoryNames("Caída de Planeta", "Pilar de Piedra", "Resonancia", "Ataques normales"),
            Multipliers(listOf(40.0, 41.0, 51.0), 90.0, 160.0, 1328.0, 40.0, 4), 2),
        make("Viajero", Element.NONE, "Genérico · Sin elemento",
            Weapon("Espada de Hierro", 454),
            CategoryNames(
                "Habilidad definitiva",
                "Habilidad elemental",
                "Ataques coordinados",
                "Ataques normales"
            ),
            Multipliers(listOf(44.0, 43.0, 53.0), 110.0, 150.0, 300.0, 50.0, 2), 5)
    )
}
