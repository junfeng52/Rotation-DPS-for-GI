package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.Image
import com.github.junfeng52.rotationdpsforgi.ui.screens.ArtifactSetList
import com.github.junfeng52.rotationdpsforgi.openTab
import com.github.junfeng52.rotationdpsforgi.ui.component.rememberTeamResult
import com.github.junfeng52.rotationdpsforgi.ui.component.ResImage
import com.github.junfeng52.rotationdpsforgi.ui.component.AbilityIcon
import com.github.junfeng52.rotationdpsforgi.chat.ChatRole
import com.github.junfeng52.rotationdpsforgi.calc.RotationActions
import androidx.compose.runtime.remember
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import com.github.junfeng52.rotationdpsforgi.calc.HitResult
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
    val result = rememberTeamResult(main, team)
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
        // Un resumen de cada pestaña, con su interfaz reducida y un acceso directo («Abrir ›»).
        SummaryCard("Equipo", onOpen = { nav.openTab(Screen.TeamScreen) }) { MenuCardEquipo() }
        SummaryCard("Rotación", onOpen = { nav.openTab(Screen.RotationScreen) }) { RotationSection(main, team, result) }
        SummaryCard("Daño del equipo", onOpen = { nav.openTab(Screen.StatsScreen) }) { TeamSection(main, result) }
        SummaryCard("Daño por tipo de ataque", onOpen = { nav.openTab(Screen.StatsScreen) }) { KindSection(result) }
        SummaryCard("Personaje · ${main.displayName}", onOpen = { nav.navigate(Screen.CharacterScreen(main.name)) { launchSingleTop = true } }) { StatsSection(main) }
        SummaryCard("Artefactos · ${main.displayName}", onOpen = { nav.navigate(Screen.CharacterArtifactsScreen(main.name)) { launchSingleTop = true } }) { ArtifactsSection(main) }
        SummaryCard("Personajes", onOpen = { nav.openTab(Screen.CharactersScreen) }) { CharactersSection(team) }
        SummaryCard("Chat IA", onOpen = { nav.openTab(Screen.ChatScreen) }) { ChatSection() }
        SummaryCard("Efectos activos") { EffectsSection(team) }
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
        ResImage(
            c.splashArtId, "Splash Art de ${c.displayName}", Modifier.fillMaxSize(),
            ContentScale.Crop, Alignment.TopCenter, targetWidthPx = 1080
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
            Text(c.displayName, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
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

// ---------------- daño del equipo ----------------
private class MemberDamage(
    val slot: Int, val character: Character, val damage: Float, val dps: Float,
    val share: Float, val hits: Int, val best: HitResult?
)

/**
 * Reparto del daño del equipo: barra apilada con la parte de cada miembro y, debajo, un ranking
 * (de más a menos daño) con DPS, porcentaje, barra del color del elemento y su mejor golpe.
 */
@Composable
private fun TeamSection(main: Character, result: RotationResult) {
    val members = (0..3).mapNotNull { slot -> globalConfig.getCharacterTeam(slot)?.let { slot to it } }.map { (slot, m) ->
        val own = result.hits.filter { it.owner == m.name }
        val dmg = own.sumOf { it.damage.toDouble() }.toFloat()
        MemberDamage(
            slot = slot, character = m, damage = dmg,
            dps = if (result.seconds > 0f) dmg / result.seconds else 0f,
            share = if (result.total > 0f) (dmg / result.total).coerceIn(0f, 1f) else 0f,
            hits = own.size, best = own.maxByOrNull { it.damage }
        )
    }.sortedByDescending { it.damage }

    if (result.total <= 0f) {
        Text("Añade golpes a la rotación para ver cómo se reparte el daño del equipo.", fontSize = 12.sp, color = gray)
    } else {
        // Barra apilada: un tramo por miembro, con el color de su elemento.
        Row(
            Modifier.fillMaxWidth().height(14.dp).clip(RoundedCornerShape(7.dp)).background(Color.White.copy(alpha = 0.06f)),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            members.filter { it.share > 0.001f }.forEach { m ->
                Box(Modifier.weight(m.share).fillMaxHeight().background(m.character.element.secondaryColor))
            }
        }
    }

    members.forEachIndexed { index, m -> MemberDamageRow(index + 1, m, result) }
}

@Composable
private fun MemberDamageRow(rank: Int, m: MemberDamage, result: RotationResult) {
    val c = m.character
    val accent = c.element.secondaryColor
    val shape = RoundedCornerShape(16.dp)
    Column(
        Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(c.element.primaryColor.copy(alpha = 0.10f))
            .clickable { globalConfig.navController.navigate(Screen.CharacterScreen(c.name)) }
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Box(
                Modifier.size(22.dp).clip(CircleShape).background(if (rank == 1 && m.damage > 0f) accent else Color.White.copy(alpha = 0.10f)),
                contentAlignment = Alignment.Center
            ) {
                Text("$rank", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = if (rank == 1 && m.damage > 0f) Color(0xFF111827) else Color.White)
            }
            CharacterIcon(c, Modifier.size(44.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(c.displayName + if (m.slot == 0) " ★" else "", fontWeight = FontWeight.Bold, fontSize = 15.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    WeaponIcon(c.currentWeapon, Modifier.size(18.dp))
                    Text(
                        "Nv. ${c.level} · C${c.constelacion} · R${c.currentWeapon.refinement}",
                        fontSize = 11.sp, color = gray, maxLines = 1, overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(formatDps(m.dps), fontWeight = FontWeight.Bold, fontSize = 18.sp, color = accent)
                Text("DPS · ${(m.share * 100).toInt()}%", fontSize = 11.sp, color = gray)
            }
        }
        // Artefactos equipados
        Row(verticalAlignment = Alignment.CenterVertically) {
            Row(Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                ArtifactType.entries.forEach { type ->
                    ArtifactPieceIcon(c.artifacts.artifactsMap[type]?.set, type, Modifier.size(34.dp))
                }
            }
            val sets = c.artifacts.artifactsMap.values.groupingBy { it.set }.eachCount().filter { it.key.isNotEmpty() }
            Text(
                if (sets.isEmpty()) "${c.artifacts.artifactsMap.size}/5" else sets.entries.joinToString(" · ") { "${it.key} (${it.value})" },
                fontSize = 10.sp, color = gray, maxLines = 2, overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f).padding(start = 8.dp), textAlign = androidx.compose.ui.text.style.TextAlign.End
            )
        }
        // Barra de aportación con degradado del elemento
        Box(Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)).background(Color.White.copy(alpha = 0.08f))) {
            Box(
                Modifier.fillMaxWidth(m.share).fillMaxHeight().clip(RoundedCornerShape(4.dp))
                    .background(Brush.horizontalGradient(listOf(c.element.primaryColor, accent)))
            )
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Daño ${formatDamage(m.damage)} · ${m.hits} golpes", fontSize = 11.sp, color = gray)
            val best = m.best
            if (best != null && best.damage > 0f) {
                Text(
                    "Mejor: ${best.name} ${formatDamage(best.damage)}",
                    fontSize = 11.sp, color = gray, maxLines = 1, overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false).padding(start = 8.dp)
                )
            }
        }
    }
}

// ---------------- rotación ----------------
@Composable
private fun RotationSection(main: Character, team: List<Character>, result: RotationResult) {
    val actions = remember(result) { RotationActions.actions(main, team) }
    if (actions.isEmpty()) {
        Text("Aún no hay acciones. Abre la rotación y añade los ataques de cada miembro del equipo.", fontSize = 12.sp, color = gray)
        return
    }
    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
        actions.take(20).forEach { a ->
            AbilityIcon(team.firstOrNull { it.name == a.ownerName }, a, 44.dp) { globalConfig.navController.openTab(Screen.RotationScreen) }
        }
        if (actions.size > 20) Text("+${actions.size - 20}", fontSize = 12.sp, color = gray)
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
            Text("${m.displayName} · ${active.size} activos", fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Text(
                active.take(4).joinToString("\n") { "• ${it.effect.name}" } + if (active.size > 4) "\n• … y ${active.size - 4} más" else "",
                fontSize = 11.sp, color = gray
            )
        }
    }
    if (!any) Text("Ningún efecto de armas ni conjuntos activo.", fontSize = 12.sp, color = gray)
}

// ---------------- artefactos del principal ----------------
@Composable
private fun ArtifactsSection(c: Character) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Row(Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            ArtifactType.entries.forEach { type ->
                ArtifactPieceIcon(c.artifacts.artifactsMap[type]?.set, type, Modifier.size(44.dp))
            }
        }
        Text("${c.artifacts.artifactsMap.size}/5", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.secondary)
    }
    ArtifactSetList(c)
}

// ---------------- personajes ----------------
@Composable
private fun CharactersSection(team: List<Character>) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
        team.forEach { CharacterIcon(it, Modifier.size(44.dp)) }
        Spacer(Modifier.weight(1f))
        Text("${globalConfig.listCharacters.size} personajes", fontSize = 12.sp, color = gray)
    }
}

// ---------------- chat ----------------
@Composable
private fun ChatSection() {
    val chat = globalConfig.chat
    val last = chat.messages.lastOrNull { !it.isError }
    when {
        !chat.hasKey -> Text("Añade tu clave de Gemini en el chat para generar equipos y rotaciones con IA.", fontSize = 12.sp, color = gray)
        last == null -> Text("Pídele a la IA un equipo, sus artefactos y su mejor rotación.", fontSize = 12.sp, color = gray)
        else -> {
            Text(if (last.role == ChatRole.User) "Tú" else "IA", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
            Text(last.text, fontSize = 12.sp, color = gray, maxLines = 3, overflow = TextOverflow.Ellipsis)
        }
    }
}
