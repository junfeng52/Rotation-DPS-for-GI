package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.junfeng52.rotationdpsforgi.calc.DamageCalculator
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.EnemyConfig
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.model.HitKind
import com.github.junfeng52.rotationdpsforgi.model.Reaction
import com.github.junfeng52.rotationdpsforgi.model.RotationHit
import com.github.junfeng52.rotationdpsforgi.model.ScalingStat
import com.github.junfeng52.rotationdpsforgi.ui.component.*

@Composable
fun RotationScreen() {
    val c = globalConfig.currentCharacter
    val result = DamageCalculator.calculate(c)
    val b = c.buffs
    val talentHits = GameData.character(c.name)?.talents.orEmpty().flatMap { t -> t.hits.map { t to it } }

    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        MenuCard("Rotation · ${c.name}") {
            NumberField("Duración (s)", c.rotationSeconds, Modifier.fillMaxWidth()) { c.rotationSeconds = it.coerceAtLeast(0.1f) }
            Row(verticalAlignment = Alignment.Bottom) {
                Text(formatDps(result.dps), fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text("  DPS · total ${formatDamage(result.total)}", fontSize = 12.sp, color = Color(0xFF9CA3AF))
            }
        }

        c.rotation.toList().forEachIndexed { index, hit ->
            key(hit) { HitCard(c, hit, result.hits.getOrNull(index)?.damage ?: 0f) }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            Button(onClick = { c.rotation.add(RotationHit(element = c.element)) }, modifier = Modifier.weight(1f)) {
                Text("+ Golpe manual")
            }
            if (talentHits.isNotEmpty()) {
                ActionMenuButton(
                    label = "+ Desde talentos", options = talentHits,
                    text = { "${it.first.name} · ${it.second.name}" }, modifier = Modifier.weight(1f)
                ) { (talent, h) ->
                    c.rotation.add(
                        RotationHit(
                            name = h.name, multiplier = 0f, scaling = h.scaling,
                            element = h.element ?: c.element, reaction = h.reaction, kind = h.kind,
                            ref = "${talent.name}||${h.name}"
                        )
                    )
                }
            }
        }

        MenuCard("Buffs manuales del equipo") {
            PairRow("ATQ %", b.atkPct, { b.atkPct = it }, "ATQ plano", b.atkFlat, { b.atkFlat = it })
            PairRow("Bono daño %", b.dmgBonus, { b.dmgBonus = it }, "Bono reacción %", b.reactionBonus, { b.reactionBonus = it })
            PairRow("Prob. crit. %", b.critRate, { b.critRate = it }, "Daño crit. %", b.critDmg, { b.critDmg = it })
            PairRow("Reducc. DEF %", b.defReduction, { b.defReduction = it }, "Reducc. RES %", b.resShred, { b.resShred = it })
        }

        MenuCard("Enemigo") {
            PairRow("Nivel", EnemyConfig.level, { EnemyConfig.level = it.coerceAtLeast(1f) }, "RES %", EnemyConfig.res, { EnemyConfig.res = it })
        }
    }
}

@Composable
private fun PairRow(l1: String, v1: Float, s1: (Float) -> Unit, l2: String, v2: Float, s2: (Float) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        NumberField(l1, v1, Modifier.weight(1f), s1)
        NumberField(l2, v2, Modifier.weight(1f), s2)
    }
}

@Composable
private fun HitCard(c: Character, hit: RotationHit, damage: Float) {
    val linked = hit.ref?.let { DamageCalculator.findTalentHit(c, it) }
    MenuCard(hit.name.ifBlank { "Golpe" }) {
        OutlinedTextField(
            value = hit.name, onValueChange = { hit.name = it },
            label = { Text("Nombre") }, singleLine = true, modifier = Modifier.fillMaxWidth()
        )
        if (linked != null) {
            val level = c.talentLevel(linked.kind)
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Multiplicador: ${fmtNum(linked.mult(level))} % (talento Nv. $level)",
                    modifier = Modifier.weight(1f)
                )
                TextButton(onClick = { hit.multiplier = linked.mult(level); hit.ref = null }) { Text("Desvincular") }
            }
            NumberField("Repeticiones", hit.count, Modifier.fillMaxWidth()) { hit.count = it.coerceAtLeast(0f) }
        } else {
            PairRow("Multiplicador %", hit.multiplier, { hit.multiplier = it }, "Repeticiones", hit.count, { hit.count = it.coerceAtLeast(0f) })
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            DropdownField("Escala", ScalingStat.entries, hit.scaling, { it.label }, Modifier.weight(1f)) { hit.scaling = it }
            DropdownField("Elemento", ElementType.entries, hit.element, { it.name }, Modifier.weight(1f)) { hit.element = it }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            DropdownField("Reacción", Reaction.entries, hit.reaction, { it.label }, Modifier.weight(1f)) { hit.reaction = it }
            DropdownField("Tipo", HitKind.entries.filter { it != HitKind.All }, hit.kind, { it.label }, Modifier.weight(1f)) { hit.kind = it }
        }
        NumberField("Daño plano", hit.flat, Modifier.fillMaxWidth()) { hit.flat = it }
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text("Daño: ${formatDamage(damage)}", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            TextButton(onClick = { c.rotation.remove(hit) }) {
                Text("Eliminar", color = MaterialTheme.colorScheme.error)
            }
        }
    }
}
