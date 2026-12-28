package com.github.junfeng52.rotationdpsforgi.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import com.github.junfeng52.rotationdpsforgi.calc.DamageCalculator
import com.github.junfeng52.rotationdpsforgi.calc.RotationResult
import com.github.junfeng52.rotationdpsforgi.model.Character

/**
 * Resultado de la rotación del equipo. Solo se recalcula cuando cambia algo de lo que depende (personajes, armas,
 * artefactos, buffs, rotación…) y no en cada recomposición de la pantalla.
 */
@Composable
fun rememberTeamResult(main: Character, team: List<Character>): RotationResult {
    val key = team.joinToString("|") { it.name }
    val result by remember(main, key) { derivedStateOf { DamageCalculator.calculateTeam(main, team) } }
    return result
}
