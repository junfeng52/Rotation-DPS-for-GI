package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.junfeng52.rotationdpsforgi.calc.DamageCalculator
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.WeaponData
import com.github.junfeng52.rotationdpsforgi.ui.component.*

@Composable
fun CharacterScreen(character: Character) {
    val st = DamageCalculator.stats(character)
    val weapon = character.currentWeapon
    val elementBonus = character.element.damageBonusStat()
    val table = GameData.character(character.name)?.statsFor(character.level, character.ascension)
    val catalog = GameData.weapons.filter { it.type == null || it.type == character.weaponType }
    val gray = Color(0xFF9CA3AF)

    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
        Box(Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(character.splashArtId),
                contentDescription = "Splash Art de ${character.name}",
                modifier = Modifier.fillMaxWidth(),
                contentScale = ContentScale.FillWidth
            )
            Box(
                Modifier.matchParentSize().background(
                    Brush.verticalGradient(0.6f to Color.Transparent, 1f to MaterialTheme.colorScheme.background)
                )
            )
        }

        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Column {
                Text(character.name, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Text("${character.element.name} · ${character.weaponType.name}", color = gray)
            }

            Button(
                onClick = { globalConfig.setCharacterTeam(0, character) },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Usar como personaje principal") }

            MenuCard("Nivel y constelación") {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumberField("Nivel", character.level.toFloat(), Modifier.weight(1f)) { character.level = it.toInt().coerceIn(1, 100) }
                    NumberField("Ascensión", character.ascension.toFloat(), Modifier.weight(1f)) { character.ascension = it.toInt().coerceIn(0, 6) }
                    NumberField("Const.", character.constelacion.toFloat(), Modifier.weight(1f)) { character.constelacion = it.toInt().coerceIn(0, 6) }
                }
            }

            MenuCard("Estadísticas base") {
                if (table != null) {
                    Text(
                        "De los datos base · PV ${"%.0f".format(table.hp)} · ATQ ${"%.0f".format(table.atk)} · DEF ${"%.0f".format(table.def)}",
                        fontSize = 12.sp, color = gray
                    )
                } else {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        NumberField("PV", character.baseHp, Modifier.weight(1f)) { character.baseHp = it.coerceAtLeast(0f) }
                        NumberField("ATQ", character.baseAtk, Modifier.weight(1f)) { character.baseAtk = it.coerceAtLeast(0f) }
                        NumberField("DEF", character.baseDef, Modifier.weight(1f)) { character.baseDef = it.coerceAtLeast(0f) }
                    }
                    Text(
                        "Sin datos para Nv. ${character.level} / Asc. ${character.ascension} (characters.json + level_curves.json): se usan estos valores manuales.",
                        fontSize = 12.sp, color = gray
                    )
                }
            }

            if (GameData.character(character.name)?.talents?.isNotEmpty() == true) MenuCard("Nivel de talentos") {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(HitKind.Normal to "Normal", HitKind.Skill to "Habilidad", HitKind.Burst to "Definitiva").forEach { (kind, label) ->
                        NumberField(label, (character.talentLevels[kind] ?: 1).toFloat(), Modifier.weight(1f)) {
                            character.talentLevels[kind] = it.toInt().coerceIn(1, 15)
                        }
                    }
                }
            }

            MenuCard("Arma") {
                if (catalog.isNotEmpty()) {
                    DropdownField(
                        label = "Catálogo",
                        options = listOf<WeaponData?>(null) + catalog,
                        selected = catalog.firstOrNull { it.name == weapon.catalogName },
                        text = { it?.name ?: "Personalizada" },
                        modifier = Modifier.fillMaxWidth()
                    ) { sel ->
                        weapon.catalogName = sel?.name
                        if (sel != null) {
                            weapon.name = sel.name
                            weapon.level = sel.maxLevel
                            weapon.ascension = sel.maxAsc
                        }
                    }
                }
                if (weapon.catalogName != null) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        NumberField("Nivel", weapon.level.toFloat(), Modifier.weight(1f)) { weapon.level = it.toInt().coerceIn(1, 100) }
                        NumberField("Asc.", weapon.ascension.toFloat(), Modifier.weight(1f)) { weapon.ascension = it.toInt().coerceIn(0, 6) }
                        NumberField("Refinado", weapon.refinement.toFloat(), Modifier.weight(1f)) { weapon.refinement = it.toInt().coerceIn(1, 5) }
                    }
                } else {
                    OutlinedTextField(
                        value = weapon.name, onValueChange = { weapon.name = it },
                        label = { Text("Nombre") }, singleLine = true, modifier = Modifier.fillMaxWidth()
                    )
                    NumberField("ATQ base del arma", weapon.baseAtk, Modifier.fillMaxWidth()) { weapon.baseAtk = it.coerceAtLeast(0f) }
                    DropdownField(
                        label = "Estadística secundaria",
                        options = listOf<StatType?>(null) + StatType.entries,
                        selected = weapon.secondaryType,
                        text = { it?.label() ?: "Ninguna" },
                        modifier = Modifier.fillMaxWidth()
                    ) { weapon.secondaryType = it }
                    if (weapon.secondaryType != null) {
                        NumberField("Valor", weapon.secondaryValue, Modifier.fillMaxWidth()) { weapon.secondaryValue = it }
                    }
                }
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
