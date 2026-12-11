package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.junfeng52.rotationdpsforgi.calc.DamageCalculator
import com.github.junfeng52.rotationdpsforgi.calc.RotationResult
import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.ui.component.ArtifactPieceIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.CharacterIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.DamageBar
import com.github.junfeng52.rotationdpsforgi.ui.component.KindBadge
import com.github.junfeng52.rotationdpsforgi.ui.component.Metric
import com.github.junfeng52.rotationdpsforgi.ui.component.StatTile
import com.github.junfeng52.rotationdpsforgi.ui.component.SummaryCard
import com.github.junfeng52.rotationdpsforgi.ui.component.WeaponIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.color
import com.github.junfeng52.rotationdpsforgi.ui.component.damageBonusStat
import com.github.junfeng52.rotationdpsforgi.ui.component.fmtNum
import com.github.junfeng52.rotationdpsforgi.ui.component.formatDamage
import com.github.junfeng52.rotationdpsforgi.ui.component.formatDps
import com.github.junfeng52.rotationdpsforgi.ui.component.label
import com.github.junfeng52.rotationdpsforgi.ui.component.shortName
import com.github.junfeng52.rotationdpsforgi.ui.prefab.MenuCardEquipo

private val gray = Color(0xFF9CA3AF)

/** Resumen de toda la app: equipo, rotación, daño, artefactos, estadísticas y efectos, con acceso a cada pantalla. */
@Composable
fun GeneralScreen(modifier: Modifier = Modifier) {
    val main = globalConfig.currentCharacter
    val team = globalConfig.teamMembers()
    val result = DamageCalculator.calculateTeam(main, team)
    val nav = globalConfig.navController

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(12.dp)
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background),

        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        HeroCard(main, result)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Metric("DPS del equipo", formatDps(result.dps), Modifier.weight(1.3f))
            Metric("Daño total", formatDamage(result.total), Modifier.weight(1f))
            Metric("Golpes", "${main.rotation.size}", Modifier.weight(0.8f))
            Metric("Duración", "${fmtNum(result.seconds)} s", Modifier.weight(0.9f))
        }
        SummaryCard("Equipo", onOpen = { nav.navigate(Screen.TeamScreen) }) {         MenuCardEquipo() }
        SummaryCard("Daño del equipo", onOpen = { nav.navigate(Screen.TeamScreen) }) { TeamSection(main, result) }
        SummaryCard("Rotación", onOpen = { nav.navigate(Screen.RotationScreen) }) { RotationSection(main, result) }
        SummaryCard("Daño por tipo de ataque", onOpen = { nav.navigate(Screen.StatsScreen) }) { KindSection(result) }
        SummaryCard("Artefactos", onOpen = { nav.navigate(Screen.ArtifactsScreen) }) { ArtifactsSection(team) }
        SummaryCard("Estadísticas de ${main.name}", onOpen = { nav.navigate(Screen.CharacterScreen(main.name)) }) { StatsSection(main) }
        SummaryCard("Efectos activos") { EffectsSection(team) }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(onClick = { nav.navigate(Screen.CharactersScreen) }, modifier = Modifier.weight(1f)) { Text("Personajes", maxLines = 1) }
            OutlinedButton(onClick = { nav.navigate(Screen.StatsScreen) }, modifier = Modifier.weight(1f)) { Text("Resultados", maxLines = 1) }
        }
    }
}

// ---------------- cabecera ----------------
@Composable
private fun HeroCard(c: Character, result: RotationResult) {
    Box(
        Modifier
            .fillMaxWidth()
            .height(220.dp)
            .clip(RoundedCornerShape(24.dp))
            .clickable { globalConfig.navController.navigate(Screen.CharacterScreen(c.name)) }
    ) {
        Image(
            painter = painterResource(c.splashArtId), contentDescription = "Splash Art de ${c.name}",
            modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop, alignment = Alignment.TopCenter
        )
        Box(
            Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0.30f to Color.Transparent,
                        1f to Color(0xEE000000)
                    )
                )
        )
        Column(
            Modifier
                .align(Alignment.TopStart)
                .padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Badge(c.element.name)
                Badge("Nv. ${c.level}")
                Badge("C${c.constelacion}")
            }
        }
        Column(
            Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            Text(c.name, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                WeaponIcon(c.currentWeapon, Modifier.size(28.dp))
                Text("${c.currentWeapon.name} · R${c.currentWeapon.refinement}", fontSize = 12.sp, color = Color(0xFFE5E7EB))
            }
        }
        Column(
            Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp), horizontalAlignment = Alignment.End
        ) {
            Text(formatDps(result.dps), fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text("DPS del equipo", fontSize = 12.sp, color = Color(0xFFE5E7EB))
        }
    }
}

@Composable
private fun Badge(text: String) {
    Surface(shape = RoundedCornerShape(50), color = Color(0x99000000)) {
        Text(text, Modifier.padding(horizontal = 10.dp, vertical = 4.dp), fontSize = 11.sp, color = Color.White, fontWeight = FontWeight.SemiBold)
    }
}

// ---------------- equipo ----------------
@Composable
private fun TeamSection(main: Character, result: RotationResult) {
    (0..3).forEach { slot ->
        val m = globalConfig.getCharacterTeam(slot)
        if (m == null) {
            Text("Hueco ${slot + 1} libre", fontSize = 12.sp, color = gray)
        } else {
            val dmg = result.hits.filter { it.owner == m.name }.sumOf { it.damage.toDouble() }.toFloat()
            val dps = if (result.seconds > 0f) dmg / result.seconds else 0f
            Row(
                Modifier
                    .fillMaxWidth()
                    .clickable { globalConfig.navController.navigate(Screen.CharacterScreen(m.name)) },
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CharacterIcon(m, Modifier.size(46.dp))
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(m.name + if (slot == 0) " ★" else "", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f), maxLines = 1)
                        Text(formatDps(dps), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                    }
                    Text(
                        "Nv. ${m.level} · C${m.constelacion} · ${m.currentWeapon.name} R${m.currentWeapon.refinement}",
                        fontSize = 11.sp, color = gray, maxLines = 1, overflow = TextOverflow.Ellipsis
                    )
                    LinearProgressIndicator(
                        progress = { if (result.total > 0f) (dmg / result.total).coerceIn(0f, 1f) else 0f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(5.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = MaterialTheme.colorScheme.secondary, trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                    )
                }
                WeaponIcon(m.currentWeapon, Modifier.size(36.dp))
            }
        }
    }
}

// ---------------- rotación ----------------
@Composable
private fun RotationSection(main: Character, result: RotationResult) {
    if (main.rotation.isEmpty()) {
        Text("Aún no hay golpes. Abre la rotación y añade los ataques de cada miembro del equipo.", fontSize = 12.sp, color = gray)
        return
    }
    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
        main.rotation.take(24).forEach { hit ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                KindBadge(hit.kind, 30.dp)
                if (hit.count > 1f) Text("×${fmtNum(hit.count)}", fontSize = 9.sp, color = gray)
            }
        }
        if (main.rotation.size > 24) Text("+${main.rotation.size - 24}", fontSize = 12.sp, color = gray)
    }
    val best = result.hits.maxByOrNull { it.damage }
    if (best != null && best.damage > 0f) {
        Text("Mayor golpe: ${best.name} (${best.owner}) · ${formatDamage(best.damage)}", fontSize = 12.sp, color = gray)
    }
}

// ---------------- daño por tipo ----------------
@Composable
private fun KindSection(result: RotationResult) {
    val kinds = result.byKind.filter { it.value > 0f }.toList().sortedByDescending { it.second }
    if (kinds.isEmpty() || result.total <= 0f) {
        Text("Sin datos todavía.", fontSize = 12.sp, color = gray)
        return
    }
    kinds.forEach { (kind, damage) ->
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            KindBadge(kind, 28.dp)
            DamageBar(kind.shortName(), formatDamage(damage), (damage / result.total).coerceIn(0f, 1f), Modifier.weight(1f), kind.color())
        }
    }
}

// ---------------- artefactos ----------------
@Composable
private fun ArtifactsSection(team: List<Character>) {
    team.forEach { m ->
        val arts = m.artifacts
        val sets = arts.artifactsMap.values.groupingBy { it.set }.eachCount().filter { it.key.isNotBlank() && it.value >= 2 }
        val stats = arts.stats
        val cv = 2f * stats[StatType.CritRate] + stats[StatType.CritDMG]
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            CharacterIcon(m, Modifier.size(34.dp))
            Column(Modifier.weight(1f)) {
                Text(m.name, fontWeight = FontWeight.Bold, fontSize = 13.sp, maxLines = 1)
                Text(
                    if (sets.isEmpty()) "Sin bonos de conjunto" else sets.entries.joinToString(" · ") { "${it.key} (${it.value})" },
                    fontSize = 11.sp, color = gray, maxLines = 1, overflow = TextOverflow.Ellipsis
                )
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.padding(top = 4.dp)) {
                    ArtifactType.entries.forEach { slot ->
                        ArtifactPieceIcon(arts.artifactsMap[slot]?.set, slot, Modifier.size(28.dp))
                    }
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("${arts.artifactsMap.size}/5", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                Text("VC ${"%.0f".format(cv)}", fontSize = 11.sp, color = gray)
            }
        }
    }
}

// ---------------- estadísticas del principal ----------------
@Composable
private fun StatsSection(c: Character) {
    val st = DamageCalculator.stats(c)
    val bonus = c.element.damageBonusStat()
    val tiles = listOf(
        "ATQ" to "%.0f".format(st.atk), "PV" to "%.0f".format(st.hp),
        "DEF" to "%.0f".format(st.def), "Maestría" to "%.0f".format(st.em),
        "Prob. crit." to "%.1f %%".format(st.critRate), "Daño crit." to "%.1f %%".format(st.critDmg),
        "Recarga" to "%.1f %%".format(st.er), bonus.label() to "%.1f %%".format(st.bonuses[bonus] ?: 0f)
    )
    tiles.chunked(2).forEach { row ->
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            row.forEach { (label, value) -> StatTile(label, value, Modifier.weight(1f)) }
        }
    }
}

// ---------------- efectos ----------------
@Composable
private fun EffectsSection(team: List<Character>) {
    var any = false
    team.forEach { m ->
        val active = DamageCalculator.effects(m).filter { it.enabled }
        if (active.isNotEmpty()) {
            any = true
            Text("${m.name} · ${active.size} activos", fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Text(
                active.take(4).joinToString("\n") { "• ${it.effect.name}" } + if (active.size > 4) "\n• … y ${active.size - 4} más" else "",
                fontSize = 11.sp, color = gray
            )
        }
    }
    if (!any) Text("Ningún efecto de armas ni conjuntos activo.", fontSize = 12.sp, color = gray)
}
