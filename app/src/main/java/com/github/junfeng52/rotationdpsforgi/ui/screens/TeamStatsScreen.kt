package com.github.junfeng52.rotationdpsforgi.ui.screens

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.junfeng52.rotationdpsforgi.calc.DamageCalculator
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.ui.component.*

/** Resultado del equipo: DPS de cada miembro con su propia rotación. */
@Composable
fun TeamStatsScreen() {
    val ctx = LocalContext.current
    val team = (0..3).mapNotNull { globalConfig.getCharacterTeam(it) }.distinct()
    val results = team.map { it to DamageCalculator.calculate(it) }
    val teamDps = results.sumOf { it.second.dps.toDouble() }.toFloat()
    val gray = Color(0xFF9CA3AF)

    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        MenuCard("Team DPS") {
            Row(verticalAlignment = Alignment.Bottom) {
                Text(formatDps(teamDps), fontSize = 34.sp, fontWeight = FontWeight.Bold)
                Text("  DPS combinado", fontSize = 12.sp, color = gray, modifier = Modifier.padding(bottom = 6.dp))
            }
            results.forEach { (c, r) ->
                DamageBar(c.name, formatDps(r.dps), if (teamDps > 0f) (r.dps / teamDps).coerceIn(0f, 1f) else 0f)
            }
        }

        results.forEach { (c, r) ->
            MenuCard(c.name) {
                Text("${formatDps(r.dps)} DPS · ${fmtNum(r.seconds)} s · total ${formatDamage(r.total)}", fontWeight = FontWeight.Bold)
                val kinds = r.byKind.filter { it.value > 0f }.toList().sortedByDescending { it.second }
                if (kinds.isEmpty()) Text("Sin rotación definida.", fontSize = 12.sp, color = gray)
                kinds.forEach { (k, d) ->
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        KindBadge(k, 26.dp)
                        DamageBar(k.shortName(), formatDamage(d), if (r.total > 0f) (d / r.total).coerceIn(0f, 1f) else 0f, Modifier.weight(1f), k.color())
                    }
                }
            }
        }

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                val text = buildString {
                    appendLine("Team DPS: ${formatDps(teamDps)}")
                    results.forEach { (c, r) -> appendLine("• ${c.name}: ${formatDps(r.dps)} DPS (${fmtNum(r.seconds)} s)") }
                }
                val send = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, text)
                }
                ctx.startActivity(Intent.createChooser(send, "Compartir resultado"))
            }
        ) { Text("Compartir resultado") }
    }
}
