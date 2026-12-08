package com.github.junfeng52.rotationdpsforgi.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.github.junfeng52.rotationdpsforgi.calc.DamageCalculator
import com.github.junfeng52.rotationdpsforgi.model.Character

/** Lista los efectos (personaje, arma y conjuntos) con un interruptor para activarlos. */
@Composable
fun EffectsCard(c: Character) {
    val list = DamageCalculator.effects(c)
    if (list.isEmpty()) return
    MenuCard("Efectos y bonificaciones") {
        list.forEach { ae ->
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(ae.effect.name, fontWeight = FontWeight.Bold)
                    Text(
                        "${ae.source} · ${ae.effect.stat} ${fmtNum(ae.effect.valueAt(ae.refine))}",
                        fontSize = 12.sp, color = Color(0xFF9CA3AF)
                    )
                }
                Switch(
                    checked = ae.enabled,
                    onCheckedChange = { on ->
                        val flipped = on != ae.effect.defaultOn
                        if (flipped) { if (ae.key !in c.toggledEffects) c.toggledEffects.add(ae.key) }
                        else c.toggledEffects.remove(ae.key)
                    }
                )
            }
        }
    }
}
