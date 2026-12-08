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

/** Resultado del equipo: DPS de cada miembro con su propia rotación. */
@Composable
fun TeamStatsScreen() {
    val team = (0..3).mapNotNull { globalConfig.getCharacterTeam(it) }.distinct()
    val results = team.map { it to DamageCalculator.calculate(it) }
    val teamDps = results.sumOf { it.second.dps.toDouble() }.toFloat()

    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        MenuCard("Team DPS") {
            Row(verticalAlignment = Alignment.Bottom) {
                Text(formatDps(teamDps), fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text("  DPS combinado", fontSize = 12.sp, color = Color(0xFF9CA3AF))
            }
            results.forEach { (c, r) ->
                DamageBar(c.name, formatDps(r.dps), if (teamDps > 0f) (r.dps / teamDps).coerceIn(0f, 1f) else 0f)
            }
        }

        results.forEach { (c, r) ->
            MenuCard(c.name) {
                Text("${formatDps(r.dps)} DPS · ${fmtNum(r.seconds)} s", fontWeight = FontWeight.Bold)
                val grouped = r.hits.groupBy { it.name }
                    .map { (n, l) -> n to l.sumOf { it.damage.toDouble() }.toFloat() }
                    .sortedByDescending { it.second }.take(6)
                if (grouped.isEmpty()) Text("Sin rotación definida.", fontSize = 12.sp, color = Color(0xFF9CA3AF))
                grouped.forEach { (n, d) ->
                    DamageBar(n, formatDamage(d), if (r.total > 0f) (d / r.total).coerceIn(0f, 1f) else 0f)
                }
            }
        }
    }
}
