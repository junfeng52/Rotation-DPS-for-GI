package com.github.junfeng52.rotationdpsforgi.model

import androidx.annotation.DrawableRes
import com.github.junfeng52.rotationdpsforgi.R

/** Iconos sueltos de la carpeta res-icon que no pertenecen a una clase concreta. */
object GameIcons {
    /** Marcadores 1P…4P (azules) de cada hueco del equipo. */
    private val teamSlotIcons: List<Int> = listOf(
        R.drawable.icon_team_1, R.drawable.icon_team_2, R.drawable.icon_team_3, R.drawable.icon_team_4
    )

    /** Marcadores 1P…4P (verdes): el mismo hueco cuando es el personaje principal. */
    private val teamSlotMainIcons: List<Int> = listOf(
        R.drawable.icon_team_g_1, R.drawable.icon_team_g_2, R.drawable.icon_team_g_3, R.drawable.icon_team_g_4
    )

    /** Marcador del hueco [slot] (0..3); con [main] = true, la variante verde del personaje principal. */
    @DrawableRes
    fun teamSlot(slot: Int, main: Boolean = false): Int =
        (if (main) teamSlotMainIcons else teamSlotIcons)[slot.coerceIn(0, 3)]

    // Objetos
    @DrawableRes val wanderersAdvice = R.drawable.icon_item_wanderers_advice
    @DrawableRes val adventurersExperience = R.drawable.icon_item_adventurers_experience
    @DrawableRes val herosWit = R.drawable.icon_item_heros_wit
    @DrawableRes val fragileResin = R.drawable.icon_item_fragile_resin
    @DrawableRes val condensedResin = R.drawable.icon_item_condensed_resin

    // Mecánicas de Nod-Krai / reacciones (aún sin pantalla propia en la app)
    @DrawableRes val hexenzirkel = R.drawable.icon_ui_btn_icon_hexenzirkel
    @DrawableRes val moonPhase = R.drawable.icon_ui_btn_icon_moon_phase
    @DrawableRes val superconductivity = R.drawable.icon_ui_message_icon_superconductivity
    @DrawableRes val starSuperconductor = R.drawable.icon_ui_message_icon_star_superconductor
    @DrawableRes val starSuperconductorBuff = R.drawable.icon_ui_buff_element_star_superconductor
}
