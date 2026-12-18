package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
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
import com.github.junfeng52.rotationdpsforgi.model.weapons.WeaponCatalog
import com.github.junfeng52.rotationdpsforgi.ui.component.ArtifactPieceIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.CheckRow
import com.github.junfeng52.rotationdpsforgi.ui.component.DropdownField
import com.github.junfeng52.rotationdpsforgi.ui.component.EffectsCard
import com.github.junfeng52.rotationdpsforgi.ui.component.MenuCard
import com.github.junfeng52.rotationdpsforgi.ui.component.NumberField
import com.github.junfeng52.rotationdpsforgi.ui.component.StatTile
import com.github.junfeng52.rotationdpsforgi.ui.component.WeaponIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.damageBonusStat
import com.github.junfeng52.rotationdpsforgi.ui.component.format
import com.github.junfeng52.rotationdpsforgi.ui.component.label

@Composable
fun CharacterScreen(character: Character) {
    val st = DamageCalculator.stats(character)
    val weapon = character.currentWeapon
    val elementBonus = character.element.damageBonusStat()
    val data = GameData.character(character.name)
    val (baseHp, baseAtk, baseDef) = DamageCalculator.charBase(character)
    val entries = WeaponCatalog.ofType(character.weaponType)
    val gray = Color(0xFF9CA3AF)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        Box(Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(character.splashArtId),
                contentDescription = "Splash Art de ${character.name}",
                modifier = Modifier.fillMaxWidth(),
                contentScale = ContentScale.FillWidth
            )
            Box(
                Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            0.6f to Color.Transparent,
                            1f to MaterialTheme.colorScheme.background
                        )
                    )
            )
        }

        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Column {
                Text(character.name, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(character.weaponType.iconId),
                        contentDescription = character.weaponType.name,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text("${character.element.name} · ${character.weaponType.name}", color = gray)
                }
            }

            Button(
                onClick = { globalConfig.setCharacterTeam(0, character) },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Usar como personaje principal") }

            MenuCard("Nivel y constelación", icon = GameIcons.herosWit) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumberField("Nivel", character.level.toFloat(), Modifier.weight(1f)) { character.level = it.toInt().coerceIn(1, 90) }
                    NumberField("Constelación", character.constelacion.toFloat(), Modifier.weight(1f)) { character.constelacion = it.toInt().coerceIn(0, 6) }
                }
                if (Ascension.isAmbiguous(character.level)) {
                    CheckRow("Ascendido (nivel ${character.level})", character.promoted) { character.promoted = it }
                }
                Text("Ascensión ${character.ascension} (automática según el nivel)", fontSize = 12.sp, color = gray)
            }

            MenuCard("Estadísticas base") {
                val tiles = mutableListOf(
                    "PV" to "%.0f".format(baseHp), "ATQ" to "%.0f".format(baseAtk), "DEF" to "%.0f".format(baseDef)
                )
                val ascStat = data?.ascStat
                if (data != null && ascStat != null) tiles += ascStat.label() to ascStat.format(data.ascValues.getOrElse(character.ascension) { 0f })
                tiles.chunked(2).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        row.forEach { (label, value) -> StatTile(label, value, Modifier.weight(1f)) }
                    }
                }
            }

            if (data?.talents?.isNotEmpty() == true) {
                MenuCard("Nivel de talentos") {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(HitKind.Normal to "Normal", HitKind.Skill to "Habilidad", HitKind.Burst to "Definitiva").forEach { (kind, label) ->
                            NumberField(label, (character.talentLevels[kind] ?: 1).toFloat(), Modifier.weight(1f)) {
                                character.talentLevels[kind] = it.toInt().coerceIn(1, 15)
                            }
                        }
                    }
                }
            }

            MenuCard("Arma", icon = character.weaponType.iconId) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    WeaponIcon(weapon, Modifier.size(64.dp))
                    Column {
                        Text(weapon.name, fontWeight = FontWeight.Bold)
                        Text("${weapon.rarity}★ · ${weapon.type.name}", fontSize = 12.sp, color = gray)
                    }
                }
                DropdownField(
                    label = "Arma", options = entries, selected = entries.firstOrNull { it.key == weapon.key } ?: entries.first(),
                    text = { "${it.rarity}★ ${it.name}" }, modifier = Modifier.fillMaxWidth(),
                    icon = { it.iconId }
                ) { character.currentWeapon = it.create() }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumberField("Nivel", weapon.level.toFloat(), Modifier.weight(1f)) { weapon.level = it.toInt().coerceIn(1, weapon.maxLevel) }
                    NumberField("Refinado", weapon.refinement.toFloat(), Modifier.weight(1f)) { weapon.refinement = it.toInt().coerceIn(1, 5) }
                }
                if (Ascension.isAmbiguous(weapon.level, weapon.maxLevel)) {
                    CheckRow("Arma ascendida (nivel ${weapon.level})", weapon.promoted) { weapon.promoted = it }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatTile("ATQ base", "%.0f".format(weapon.baseAtk), Modifier.weight(1f))
                    val sub = weapon.subStat
                    if (sub != null) StatTile(sub.label(), sub.format(weapon.subValue), Modifier.weight(1f))
                }
            }

            MenuCard("Artefactos", icon = GameIcons.condensedResin) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    ArtifactType.entries.forEach { type ->
                        ArtifactPieceIcon(character.artifacts.artifactsMap[type]?.set, type, Modifier.size(52.dp))
                    }
                }
                Text("Piezas equipadas: ${character.artifacts.artifactsMap.size}/5", fontSize = 12.sp, color = gray)
                ArtifactSetList(character)
                OutlinedButton(
                    onClick = {
                        globalConfig.navController.navigate(Screen.CharacterArtifactsScreen(character.name)) { launchSingleTop = true }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Editar artefactos") }
            }

            EffectsCard(character)

            MenuCard("Estadísticas finales") {
                val tiles = listOf(
                    "PV" to "%.0f".format(st.hp), "ATQ" to "%.0f".format(st.atk),
                    "DEF" to "%.0f".format(st.def), "Maestría" to "%.0f".format(st.em),
                    "Recarga" to "%.1f %%".format(st.er), "Prob. crit." to "%.1f %%".format(st.critRate),
                    "Daño crit." to "%.1f %%".format(st.critDmg),
                    elementBonus.label() to "%.1f %%".format(st.bonuses[elementBonus] ?: 0f)
                )
                tiles.chunked(2).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        row.forEach { (label, value) -> StatTile(label, value, Modifier.weight(1f)) }
                    }
                }
            }
        }
    }
}
