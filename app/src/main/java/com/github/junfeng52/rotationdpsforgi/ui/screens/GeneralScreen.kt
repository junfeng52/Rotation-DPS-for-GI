package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.junfeng52.rotationdpsforgi.calc.DamageCalculator
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.ui.component.*
import com.github.junfeng52.rotationdpsforgi.ui.prefab.MenuCardEquipo

private val gray = Color(0xFF9CA3AF)

@Composable
fun GeneralScreen(modifier: Modifier = Modifier) {
    val c = globalConfig.currentCharacter
    val result = DamageCalculator.calculateTeam(c, globalConfig.teamMembers())
    val st = DamageCalculator.stats(c)
    val kinds = result.byKind.filter { it.value > 0f }.toList().sortedByDescending { it.second }
    val bonus = c.element.damageBonusStat()

    Column(
        modifier = modifier.verticalScroll(rememberScrollState()).padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        HeroCard(c, result.dps)
        MenuCardEquipo()

        MenuCard("Daño por tipo de ataque") {
            if (kinds.isEmpty() || result.total <= 0f) {
                Text("Añade ataques en la pantalla Rotation para ver el desglose.", fontSize = 12.sp, color = gray)
            }
            kinds.forEach { (kind, damage) ->
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    KindBadge(kind, 30.dp)
                    DamageBar(
                        kind.shortName(), formatDamage(damage),
                        (damage / result.total).coerceIn(0f, 1f), Modifier.weight(1f), kind.color()
                    )
                }
            }
        }

        MenuCard("Estadísticas finales") {
            val tiles = listOf(
                "ATQ" to "%.0f".format(st.atk), "PV" to "%.0f".format(st.hp),
                "Prob. crit." to "%.1f %%".format(st.critRate), "Daño crit." to "%.1f %%".format(st.critDmg),
                "Maestría" to "%.0f".format(st.em), bonus.label() to "%.1f %%".format(st.bonuses[bonus] ?: 0f)
            )
            tiles.chunked(2).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    row.forEach { (label, value) -> StatTile(label, value, Modifier.weight(1f)) }
                }
            }
        }

        MenuCard("Rotation") {
            Text(
                if (c.rotation.isEmpty()) "Sin ataques todavía." else "${c.rotation.size} ataques · ${fmtNum(result.seconds)} s",
                fontSize = 13.sp, color = gray
            )
            Button(
                onClick = { globalConfig.navController.navigate(Screen.RotationScreen) },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Editar rotación") }
        }
    }
}

/** Cabecera con el splash art del personaje, su nombre y el DPS total. */
@Composable
private fun HeroCard(c: Character, dps: Float) {
    Box(
        Modifier.fillMaxWidth().height(210.dp).clip(RoundedCornerShape(20.dp))
            .clickable { globalConfig.navController.navigate(Screen.CharacterScreen(c.name)) }
    ) {
        Image(
            painter = painterResource(c.splashArtId), contentDescription = "Splash Art de ${c.name}",
            modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop, alignment = Alignment.TopCenter
        )
        Box(
            Modifier.fillMaxSize().background(Brush.verticalGradient(0.35f to Color.Transparent, 1f to Color(0xDD000000)))
        )
        Column(Modifier.align(Alignment.BottomStart).padding(16.dp)) {
            Text(c.name, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(
                "Nv. ${c.level} · C${c.constelacion} · ${c.element.name}",
                fontSize = 12.sp, color = Color(0xFFE5E7EB)
            )
        }
        Column(Modifier.align(Alignment.BottomEnd).padding(16.dp), horizontalAlignment = Alignment.End) {
            Text(formatDps(dps), fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text("DPS", fontSize = 12.sp, color = Color(0xFFE5E7EB))
        }
    }
}
