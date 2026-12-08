package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.ui.component.*

import com.github.junfeng52.rotationdpsforgi.calc.DamageCalculator
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.ui.prefab.MenuCardCharacter
import com.github.junfeng52.rotationdpsforgi.ui.prefab.MenuCardEquipo

@Composable
fun GeneralScreen(modifier: Modifier = Modifier) {
    val character = globalConfig.currentCharacter
    val result = DamageCalculator.calculate(character)
    val grouped = result.hits.groupBy { it.name }
        .map { (name, list) -> name to list.sumOf { it.damage.toDouble() }.toFloat() }
        .sortedByDescending { it.second }
        .take(6)

    Column(
        modifier = modifier.verticalScroll(rememberScrollState()).padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        MenuCardCharacter(0)
        MenuCardEquipo()

        MenuCard("Rotation") {
            Text(
                text = if (character.rotation.isEmpty()) "Aún no hay golpes en la rotación."
                else character.rotation.joinToString(" · ") {
                    it.name + if (it.count != 1f) " ×${fmtNum(it.count)}" else ""
                },
                fontSize = 12.sp, color = Color(0xFF9CA3AF)
            )
            Text("Duración: ${fmtNum(result.seconds)} s", fontSize = 12.sp, color = Color(0xFF9CA3AF))
            TextButton(onClick = { globalConfig.navController.navigate(Screen.RotationScreen) }) {
                Text("Editar rotación", color = MaterialTheme.colorScheme.secondary)
            }
        }

        MenuCard("Rotation DPS") {
            Row(verticalAlignment = Alignment.Bottom) {
                Text(formatDps(result.dps), fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text("  DPS promedio", fontSize = 12.sp, color = Color(0xFF9CA3AF))
            }
            if (grouped.isEmpty()) {
                Text("Añade golpes en la rotación para ver el desglose.", fontSize = 12.sp, color = Color(0xFF9CA3AF))
            }
            grouped.forEach { (name, damage) ->
                DamageBar(name, formatDamage(damage), if (result.total > 0f) (damage / result.total).coerceIn(0f, 1f) else 0f)
            }
        }
    }
}
