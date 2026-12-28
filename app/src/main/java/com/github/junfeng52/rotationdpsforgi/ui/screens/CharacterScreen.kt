package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.layout.defaultMinSize
import com.github.junfeng52.rotationdpsforgi.ui.component.ResImage
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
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
import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.Ascension
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.model.GameIcons
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.ui.component.ArtifactPieceIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.CheckRow
import com.github.junfeng52.rotationdpsforgi.ui.component.CollapsibleCard
import com.github.junfeng52.rotationdpsforgi.ui.component.EffectsCard
import com.github.junfeng52.rotationdpsforgi.ui.component.StatTile
import com.github.junfeng52.rotationdpsforgi.ui.component.ConstellationRow
import com.github.junfeng52.rotationdpsforgi.ui.component.TalentIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.WeaponIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.damageBonusStat
import com.github.junfeng52.rotationdpsforgi.ui.component.format
import com.github.junfeng52.rotationdpsforgi.ui.component.label
import com.github.junfeng52.rotationdpsforgi.ui.theme.RotationDPSForGITheme

private val gray = Color(0xFF9CA3AF)

/**
 * Ficha del personaje con el estilo de la pestaña Team: colores del elemento y secciones desplegables
 * (plegadas muestran un resumen; desplegadas permiten modificar). El título lo pone la barra superior.
 */
@Composable
fun CharacterScreen(character: Character) {
    RotationDPSForGITheme(element = character.element) {
        val st = DamageCalculator.stats(character)
        val weapon = character.currentWeapon
        val elementBonus = character.element.damageBonusStat()
        val data = GameData.character(character.name)
        val (baseHp, baseAtk, baseDef) = DamageCalculator.charBase(character)
        val slot = (0..3).firstOrNull { globalConfig.getCharacterTeam(it) == character }
        var pickingWeapon by remember { mutableStateOf(false) }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
        ) {
            // ---------- portada ----------
            Box(Modifier.fillMaxWidth()) {
                ResImage(
                    character.splashArtId, "Splash Art de ${character.displayName}",
                    Modifier.fillMaxWidth().defaultMinSize(minHeight = 220.dp),
                    ContentScale.FillWidth, targetWidthPx = 1080
                )
                Box(
                    Modifier.matchParentSize().background(
                        Brush.verticalGradient(0.55f to Color.Transparent, 1f to MaterialTheme.colorScheme.background)
                    )
                )
                Row(
                    Modifier.align(Alignment.BottomStart).padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconChip(null, character.element.name, MaterialTheme.colorScheme.secondary)
                    IconChip(character.weaponType.iconId, character.weaponType.name)
                    if (slot != null) {
                        IconChip(GameIcons.teamSlot(slot, main = slot == 0), if (slot == 0) "Principal" else "Equipo · hueco ${slot + 1}")
                    }
                }
            }

            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = { globalConfig.setCharacterTeam(0, character) },
                    enabled = slot != 0,
                    modifier = Modifier.fillMaxWidth()
                ) { Text(if (slot == 0) "Es el personaje principal" else "Usar como personaje principal") }

                // ---------- nivel y constelación ----------
                CollapsibleCard(
                    "Nivel y constelación", icon = GameIcons.herosWit,
                    summary = {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            InfoChip("Nv. ${character.level}")
                            InfoChip("C${character.constelacion}")
                            InfoChip("Ascensión ${character.ascension}")
                        }
                        ConstellationRow(character, 30.dp)
                    }
                ) {
                    ConstellationRow(character, 40.dp) { c -> character.constelacion = if (character.constelacion == c) c - 1 else c }
                    LevelRow("Nivel", character.level.toFloat()) { character.level = it.toInt().coerceIn(1, 90) }
                    LevelRow("Constelación", character.constelacion.toFloat()) { character.constelacion = it.toInt().coerceIn(0, 6) }
                    if (Ascension.isAmbiguous(character.level)) {
                        CheckRow("Ascendido (nivel ${character.level})", character.promoted) { character.promoted = it }
                    }
                    Text("Ascensión ${character.ascension} (automática según el nivel)", fontSize = 12.sp, color = gray)
                }

                // ---------- talentos ----------
                if (data?.talents?.isNotEmpty() == true) {
                    val normal = character.talentLevels[HitKind.Normal] ?: 1
                    val skill = character.talentLevels[HitKind.Skill] ?: 1
                    val burst = character.talentLevels[HitKind.Burst] ?: 1
                    CollapsibleCard(
                        "Nivel de talentos",
                        summary = {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                TalentChip(character, HitKind.Normal, normal)
                                TalentChip(character, HitKind.Skill, skill)
                                TalentChip(character, HitKind.Burst, burst)
                            }
                        }
                    ) {
                        listOf(HitKind.Normal to "Ataque normal", HitKind.Skill to "Habilidad (E)", HitKind.Burst to "Definitiva (Q)").forEach { (kind, label) ->
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                TalentIcon(character, kind, 40.dp)
                                Text(label, fontSize = 14.sp, modifier = Modifier.weight(1f))
                                InlineNumberField((character.talentLevels[kind] ?: 1).toFloat(), Modifier.width(84.dp)) {
                                    character.talentLevels[kind] = it.toInt().coerceIn(1, 15)
                                }
                            }
                        }
                    }
                }

                // ---------- arma ----------
                CollapsibleCard(
                    "Arma", icon = character.weaponType.iconId,
                    summary = {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            WeaponIcon(weapon, Modifier.size(44.dp))
                            Column(Modifier.weight(1f)) {
                                Text(weapon.name, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text("${weapon.rarity}★ · Nv. ${weapon.level} · R${weapon.refinement}", fontSize = 11.sp, color = gray)
                            }
                        }
                    }
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        WeaponIcon(weapon, Modifier.size(72.dp).clickable { pickingWeapon = true })
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(weapon.name, fontWeight = FontWeight.Bold, fontSize = 15.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                            Text("${weapon.rarity}★ · ${weapon.type.name}", fontSize = 11.sp, color = gray)
                            Text(
                                "Cambiar arma ›", color = MaterialTheme.colorScheme.secondary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.clickable { pickingWeapon = true }.padding(vertical = 4.dp)
                            )
                        }
                    }
                    LevelRow("Nivel", weapon.level.toFloat()) { weapon.level = it.toInt().coerceIn(1, weapon.maxLevel) }
                    LevelRow("Refinado", weapon.refinement.toFloat()) { weapon.refinement = it.toInt().coerceIn(1, 5) }
                    if (Ascension.isAmbiguous(weapon.level, weapon.maxLevel)) {
                        CheckRow("Arma ascendida (nivel ${weapon.level})", weapon.promoted) { weapon.promoted = it }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        StatTile("ATQ base", "%.0f".format(weapon.baseAtk), Modifier.weight(1f))
                        val sub = weapon.subStat
                        if (sub != null) StatTile(sub.label(), sub.format(weapon.subValue), Modifier.weight(1f))
                    }
                }

                // ---------- artefactos ----------
                CollapsibleCard(
                    "Artefactos", icon = GameIcons.condensedResin,
                    summary = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Row(Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                ArtifactType.entries.forEach { type ->
                                    ArtifactPieceIcon(character.artifacts.artifactsMap[type]?.set, type, Modifier.size(38.dp))
                                }
                            }
                            Text("${character.artifacts.artifactsMap.size}/5", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.secondary)
                        }
                    }
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        ArtifactType.entries.forEach { type ->
                            ArtifactPieceIcon(character.artifacts.artifactsMap[type]?.set, type, Modifier.size(52.dp))
                        }
                    }
                    Text("Piezas equipadas: ${character.artifacts.artifactsMap.size}/5", fontSize = 12.sp, color = gray)
                    ArtifactSetList(character)
                    TextButton(
                        onClick = { globalConfig.navController.navigate(Screen.CharacterArtifactsScreen(character.name)) { launchSingleTop = true } }
                    ) { Text("Editar artefactos ›", color = MaterialTheme.colorScheme.secondary) }
                }

                EffectsCard(character)

                // ---------- estadísticas base ----------
                CollapsibleCard(
                    "Estadísticas base",
                    summary = {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            InfoChip("PV ${"%.0f".format(baseHp)}")
                            InfoChip("ATQ ${"%.0f".format(baseAtk)}")
                            InfoChip("DEF ${"%.0f".format(baseDef)}")
                        }
                    }
                ) {
                    val tiles = mutableListOf("PV" to "%.0f".format(baseHp), "ATQ" to "%.0f".format(baseAtk), "DEF" to "%.0f".format(baseDef))
                    val ascStat = data?.ascStat
                    if (data != null && ascStat != null) tiles += ascStat.label() to ascStat.format(data.ascValues.getOrElse(character.ascension) { 0f })
                    TileGrid(tiles)
                }

                // ---------- estadísticas finales ----------
                CollapsibleCard(
                    "Estadísticas finales",
                    summary = {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            InfoChip("ATQ ${"%.0f".format(st.atk)}")
                            InfoChip("Crit ${"%.0f".format(st.critRate)}% / ${"%.0f".format(st.critDmg)}%")
                            InfoChip("${elementBonus.label()} ${"%.0f".format(st.bonuses[elementBonus] ?: 0f)}%")
                        }
                    }
                ) {
                    TileGrid(
                        listOf(
                            "PV" to "%.0f".format(st.hp), "ATQ" to "%.0f".format(st.atk),
                            "DEF" to "%.0f".format(st.def), "Maestría" to "%.0f".format(st.em),
                            "Recarga" to "%.1f %%".format(st.er), "Prob. crit." to "%.1f %%".format(st.critRate),
                            "Daño crit." to "%.1f %%".format(st.critDmg),
                            elementBonus.label() to "%.1f %%".format(st.bonuses[elementBonus] ?: 0f)
                        )
                    )
                }
            }
        }

        if (pickingWeapon) {
            WeaponPicker(
                type = character.weaponType,
                currentKey = weapon.key,
                onDismiss = { pickingWeapon = false },
                onSelect = { entry -> if (entry.key != weapon.key) character.currentWeapon = entry.create() }
            )
        }
    }
}

@Composable
private fun TileGrid(tiles: List<Pair<String, String>>) {
    tiles.chunked(2).forEach { row ->
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            row.forEach { (label, value) -> StatTile(label, value, Modifier.weight(1f)) }
        }
    }
}

/** Etiqueta sobre la portada: icono opcional (o punto de color) y texto, con fondo oscuro translúcido. */
@Composable
private fun IconChip(icon: Int?, text: String, dot: Color? = null) {
    Row(
        Modifier.clip(RoundedCornerShape(50)).background(Color(0xAA000000)).padding(horizontal = 10.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        if (icon != null) Image(painterResource(icon), contentDescription = null, modifier = Modifier.size(16.dp))
        else if (dot != null) Box(Modifier.size(9.dp).clip(CircleShape).background(dot))
        Text(text, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
    }
}

/** Icono del talento y su nivel, en una pastilla. */
@Composable
private fun TalentChip(character: Character, kind: HitKind, level: Int) {
    Row(
        Modifier.clip(RoundedCornerShape(50)).background(MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)).padding(start = 3.dp, end = 12.dp, top = 3.dp, bottom = 3.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        TalentIcon(character, kind, 26.dp)
        Text("$level", fontWeight = FontWeight.Bold, fontSize = 13.sp)
    }
}
