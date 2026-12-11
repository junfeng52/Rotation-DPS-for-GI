package com.github.junfeng52.rotationdpsforgi.ui.screens

import com.github.junfeng52.rotationdpsforgi.model.GameIcons
import com.github.junfeng52.rotationdpsforgi.model.ArtifactSetImages
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.Image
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

import androidx.compose.runtime.mutableStateMapOf
import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.model.Artifact
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.model.Stats

private fun ArtifactType.displayName() = when (this) {
    ArtifactType.Flower -> "Flor"
    ArtifactType.Feather -> "Pluma"
    ArtifactType.Timepiece -> "Reloj"
    ArtifactType.Goblet -> "Cáliz"
    ArtifactType.Headgear -> "Tiara"
}

private val elementDmg = listOf(
    StatType.PyroDMG, StatType.HydroDMG, StatType.ElectroDMG, StatType.CryoDMG,
    StatType.DendroDMG, StatType.AnemoDMG, StatType.GeoDMG, StatType.PhysicalDMG
)

private fun mainOptions(type: ArtifactType): List<StatType> = when (type) {
    ArtifactType.Flower -> listOf(StatType.Hp)
    ArtifactType.Feather -> listOf(StatType.Atk)
    ArtifactType.Timepiece -> listOf(StatType.HpPer, StatType.AtkPer, StatType.DefPer, StatType.ER, StatType.EM)
    ArtifactType.Goblet -> listOf(StatType.HpPer, StatType.AtkPer, StatType.DefPer, StatType.EM) + elementDmg
    ArtifactType.Headgear -> listOf(
        StatType.HpPer, StatType.AtkPer, StatType.DefPer, StatType.EM,
        StatType.CritRate, StatType.CritDMG, StatType.HealingBonus
    )
}

/** Valor principal de una pieza de 5★ al nivel 20. */
private fun defaultMain(stat: StatType): Float = when (stat) {
    StatType.Hp -> 4780f
    StatType.Atk -> 311f
    StatType.DefPer -> 58.3f
    StatType.PhysicalDMG -> 58.3f
    StatType.ER -> 51.8f
    StatType.EM -> 187f
    StatType.CritRate -> 31.1f
    StatType.CritDMG -> 62.2f
    StatType.HealingBonus -> 35.9f
    else -> 46.6f
}

private val subOptions = listOf(
    StatType.Hp, StatType.HpPer, StatType.Atk, StatType.AtkPer, StatType.Def,
    StatType.DefPer, StatType.CritRate, StatType.CritDMG, StatType.EM, StatType.ER
)

private fun statsOf(vararg pairs: Pair<StatType, Float>): Stats {
    val m = mutableStateMapOf<StatType, Float>()
    pairs.forEach { m[it.first] = it.second }
    return Stats(m)
}

@Composable
fun ArtifactsScreen() {
    val character = globalConfig.currentCharacter
    val equipped = character.artifacts.artifactsMap.size

    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        MenuCard("Artefactos · ${character.name}", icon = GameIcons.condensedResin) {
            Text("Piezas equipadas: $equipped/5", fontWeight = FontWeight.Bold)
            character.artifacts.artifactsMap.values.groupingBy { it.set }.eachCount()
                .filter { it.key.isNotEmpty() }
                .forEach { (set, n) ->
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        ArtifactSetImages.icon(set)?.let { Image(painterResource(it), contentDescription = null, modifier = Modifier.size(24.dp)) }
                        Text("$set ($n)", fontSize = 12.sp, color = Color(0xFF9CA3AF))
                    }
                }
            Text(
                "Los valores se aplican directamente al cálculo de DPS.",
                fontSize = 12.sp, color = Color(0xFF9CA3AF)
            )
        }
        ArtifactType.entries.forEach { type -> ArtifactSlot(character, type) }
    }
}

@Composable
private fun ArtifactSlot(character: com.github.junfeng52.rotationdpsforgi.model.Character, type: ArtifactType) {
    val artifact = character.artifacts.artifactsMap[type]
    val mainStat = artifact?.mainStats?.values?.keys?.firstOrNull()
    var showSubs by remember { mutableStateOf(false) }

    MenuCard(type.displayName(), icon = type.iconId, iconTint = MaterialTheme.colorScheme.secondary) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ArtifactPieceIcon(artifact?.set, type, Modifier.size(64.dp))
            DropdownField(
                label = "Principal",
                options = listOf<StatType?>(null) + mainOptions(type),
                selected = mainStat,
                text = { it?.label() ?: "Sin equipar" },
                modifier = Modifier.weight(1f)
            ) { choice ->
                if (choice == null) character.artifacts.remove(type)
                else character.artifacts.add(
                    Artifact(type, statsOf(choice to defaultMain(choice)), artifact?.subStats ?: Stats(), artifact?.set ?: "")
                )
            }
        }

        if (artifact != null && mainStat != null) {
            if (GameData.sets.isNotEmpty()) {
                DropdownField(
                    label = "Conjunto",
                    options = listOf("") + GameData.sets.map { it.name },
                    selected = artifact.set,
                    text = { it.ifEmpty { "Sin conjunto" } },
                    modifier = Modifier.fillMaxWidth(),
                    icon = { ArtifactSetImages.icon(it) }
                ) { character.artifacts.add(artifact.copy(set = it)) }
            }
            NumberField("Valor principal", artifact.mainStats[mainStat], Modifier.fillMaxWidth()) { v ->
                character.artifacts.add(Artifact(type, statsOf(mainStat to v), artifact.subStats, artifact.set))
            }
            TextButton(onClick = { showSubs = !showSubs }) {
                Text(
                    if (showSubs) "Ocultar subestadísticas" else "Subestadísticas",
                    color = MaterialTheme.colorScheme.secondary
                )
            }
            if (showSubs) {
                subOptions.chunked(2).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        row.forEach { sub ->
                            NumberField(sub.label(), artifact.subStats[sub], Modifier.weight(1f)) { v ->
                                val current = character.artifacts.artifactsMap[type] ?: return@NumberField
                                val newSub = Stats(mutableStateMapOf<StatType, Float>().apply {
                                    putAll(current.subStats.values)
                                    this[sub] = v
                                })
                                character.artifacts.add(Artifact(type, current.mainStats, newSub, current.set))
                            }
                        }
                    }
                }
            }
        }
    }
}
