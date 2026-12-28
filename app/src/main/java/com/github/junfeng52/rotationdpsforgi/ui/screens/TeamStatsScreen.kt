package com.github.junfeng52.rotationdpsforgi.ui.screens

import com.github.junfeng52.rotationdpsforgi.ui.component.rememberTeamResult
import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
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
import com.github.junfeng52.rotationdpsforgi.ui.component.DamageBar
import com.github.junfeng52.rotationdpsforgi.ui.component.KindBadge
import com.github.junfeng52.rotationdpsforgi.ui.component.MenuCard
import com.github.junfeng52.rotationdpsforgi.ui.component.color
import com.github.junfeng52.rotationdpsforgi.ui.component.fmtNum
import com.github.junfeng52.rotationdpsforgi.ui.component.formatDamage
import com.github.junfeng52.rotationdpsforgi.ui.component.formatDps
import com.github.junfeng52.rotationdpsforgi.ui.component.shortName

/** Resultado del equipo: la rotación completa, con el daño que aporta cada miembro. */
@Composable
fun TeamStatsScreen() {
    val ctx = LocalContext.current
    val main = globalConfig.currentCharacter
    val team = globalConfig.teamMembers()
    val result = rememberTeamResult(main, team)
    val gray = Color(0xFF9CA3AF)
    val seconds = result.seconds

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(12.dp)
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        MenuCard("Team DPS") {
            Row(verticalAlignment = Alignment.Bottom) {
                Text(formatDps(result.dps), fontSize = 34.sp, fontWeight = FontWeight.Bold)
                Text("  DPS · ${fmtNum(seconds)} s · total ${formatDamage(result.total)}", fontSize = 12.sp, color = gray, modifier = Modifier.padding(bottom = 6.dp))
            }
            if (main.rotation.isEmpty()) Text("Define la rotación en la pestaña Rotation.", fontSize = 12.sp, color = gray)
            team.forEach { m ->
                val dmg = result.hits.filter { it.owner == m.name }.sumOf { it.damage.toDouble() }.toFloat()
                DamageBar(m.displayName, formatDps(if (seconds > 0f) dmg / seconds else 0f), if (result.total > 0f) (dmg / result.total).coerceIn(0f, 1f) else 0f)
            }
        }

        team.forEach { m ->
            val hits = result.hits.filter { it.owner == m.name }
            val total = hits.sumOf { it.damage.toDouble() }.toFloat()
            MenuCard(m.displayName) {
                Text("${formatDps(if (seconds > 0f) total / seconds else 0f)} DPS · ${hits.size} golpes · total ${formatDamage(total)}", fontWeight = FontWeight.Bold)
                val kinds = hits.groupBy { it.kind }.mapValues { (_, l) -> l.sumOf { it.damage.toDouble() }.toFloat() }
                    .filter { it.value > 0f }.toList().sortedByDescending { it.second }
                if (kinds.isEmpty()) Text("No participa en la rotación.", fontSize = 12.sp, color = gray)
                kinds.forEach { (k, d) ->
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        KindBadge(k, 26.dp)
                        DamageBar(k.shortName(), formatDamage(d), if (total > 0f) (d / total).coerceIn(0f, 1f) else 0f, Modifier.weight(1f), k.color())
                    }
                }
            }
        }

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                val text = buildString {
                    appendLine("Team DPS: ${formatDps(result.dps)} (${fmtNum(seconds)} s)")
                    team.forEach { m ->
                        val dmg = result.hits.filter { it.owner == m.name }.sumOf { it.damage.toDouble() }.toFloat()
                        appendLine("• ${m.displayName}: ${formatDps(if (seconds > 0f) dmg / seconds else 0f)} DPS")
                    }
                }
                val send = Intent(Intent.ACTION_SEND).apply { type = "text/plain"; putExtra(Intent.EXTRA_TEXT, text) }
                ctx.startActivity(Intent.createChooser(send, "Compartir resultado"))
            }
        ) { Text("Compartir resultado") }
    }
}
