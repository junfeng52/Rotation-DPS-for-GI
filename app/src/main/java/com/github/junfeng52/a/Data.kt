package com.example.genshincalc

import com.example.genshincalc.StatType.*

/**
 * Datos de referencia a nivel 90. Los multiplicadores son APROXIMADOS (talento nv. 10):
 * verifícalos en el juego/KQM y edítalos desde la UI si hace falta.
 */
object GameData {

    private fun custom(e: Element, s: Scaling = Scaling.ATK) =
        Ability("Personalizada (edita el %)", 100.0, s, e)

    val characters = listOf(
        Character(
            "Hu Tao", Element.PYRO, 15552.0, 106.0, 876.0, CD to 38.4,
            listOf(Ability("Ataque cargado ≈", 242.6, Scaling.ATK, Element.PYRO), custom(Element.PYRO))
        ),
        Character(
            "Yelan", Element.HYDRO, 14450.0, 244.0, 548.0, CR to 19.2,
            listOf(Ability("Escala con Vida (ejemplo)", 20.0, Scaling.HP, Element.HYDRO), custom(Element.HYDRO, Scaling.HP))
        ),
        Character(
            "Kazuha", Element.ANEMO, 13348.0, 297.0, 807.0, EM to 115.0,
            listOf(Ability("Escala con Maestría (ejemplo)", 200.0, Scaling.EM, Element.ANEMO), custom(Element.ANEMO))
        ),
        Character(
            "Raiden Shogun", Element.ELECTRO, 12907.0, 337.0, 789.0, ER to 32.0,
            listOf(custom(Element.ELECTRO))
        ),
        Character(
            "Nahida", Element.DENDRO, 10360.0, 299.0, 630.0, EM to 115.0,
            listOf(
                Ability("Tri-Karma Purification ≈", 185.8, Scaling.ATK, Element.DENDRO, 371.6, Scaling.EM),
                custom(Element.DENDRO)
            )
        ),
        Character(
            "Ganyu", Element.CRYO, 9797.0, 335.0, 630.0, CD to 38.4,
            listOf(
                Ability("Flecha escarcha ≈", 230.0, Scaling.ATK, Element.CRYO),
                Ability("Flor de escarcha ≈", 391.0, Scaling.ATK, Element.CRYO)
            )
        ),
        Character(
            "Zhongli", Element.GEO, 14695.0, 251.0, 738.0, DMG_BONUS to 28.8,
            listOf(custom(Element.GEO, Scaling.HP))
        ),
        Character(
            "Ayaka", Element.CRYO, 12858.0, 342.0, 784.0, CD to 38.4,
            listOf(custom(Element.CRYO))
        )
    )

    val weapons = listOf(
        Weapon("Sin arma", 0.0, ATK_PCT to 0.0),
        Weapon("Staff of Homa (R1)", 608.0, CD to 66.2, listOf(HP_PCT to 20.0)),
        Weapon("Mistsplitter Reforged (R1)", 674.0, CD to 44.1, listOf(DMG_BONUS to 40.0)),
        Weapon("Engulfing Lightning (R1)", 608.0, ER to 55.1, listOf(ATK_PCT to 28.0, ER to 30.0)),
        Weapon("Skyward Atlas (R1)", 674.0, ATK_PCT to 33.1, listOf(DMG_BONUS to 12.0)),
        Weapon("Primordial Jade W-Spear (R1)", 674.0, CR to 22.1, listOf(ATK_PCT to 22.4, DMG_BONUS to 12.0)),
        Weapon("Sacrificial Fragments (R1)", 454.0, EM to 221.0)
    )

    val buffs = listOf(
        Buff("Resonancia Pyro (+25% ATQ)", listOf(ATK_PCT to 25.0)),
        Buff("Resonancia Cryo (+15% CR)", listOf(CR to 15.0)),
        Buff("Resonancia Hydro (+25% Vida)", listOf(HP_PCT to 25.0)),
        Buff("Resonancia Dendro (+50 EM)", listOf(EM to 50.0)),
        Buff("Resonancia Geo (+15% daño, −20% RES)", listOf(DMG_BONUS to 15.0, RES_SHRED to 20.0)),
        Buff("Viridescent Venerer 4p (−40% RES)", listOf(RES_SHRED to 40.0)),
        Buff("Escudo de Zhongli (−20% RES)", listOf(RES_SHRED to 20.0)),
        Buff("Reducción DEF 30% (ej. Yunjin/Ineffa)", listOf(DEF_SHRED to 30.0))
    )

    /** Stats que el usuario puede editar a mano (suma total de artefactos + buffs extra). */
    val editableStats = listOf(
        ATK_FLAT, ATK_PCT, HP_FLAT, HP_PCT, DEF_FLAT, DEF_PCT,
        EM, CR, CD, ER, DMG_BONUS, REACTION_BONUS
    )

    val defaultArtifacts: Map<StatType, Double> = mapOf(
        ATK_FLAT to 311.0, ATK_PCT to 40.0, CR to 40.0, CD to 80.0, DMG_BONUS to 46.6
    )
}
