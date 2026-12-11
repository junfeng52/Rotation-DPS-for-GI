package com.github.junfeng52.rotationdpsforgi.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType

/** Chip de habilidad de la rotación (E, Q, N3C...). */
@Composable
fun SkillChip(
    label: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    val primary = MaterialTheme.colorScheme.primary
    Box(
        modifier = modifier
            .heightIn(min = 44.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(if (selected) primary else primary.copy(alpha = 0.25f))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(label, fontWeight = FontWeight.Bold, color = Color.White)
    }
}

/** Fila "nombre ........ 980,4K (63%)" con barra de progreso. */
@Composable
fun DamageBar(
    name: String, damage: String, fraction: Float,
    modifier: Modifier = Modifier, color: Color? = null
) {
    Column(modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(name, fontSize = 12.sp)
            Text(
                "$damage (${(fraction * 100).toInt()}%)",
                fontSize = 12.sp,
                color = Color(0xFF9CA3AF)
            )
        }
        LinearProgressIndicator(
            progress = { fraction },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = color ?: MaterialTheme.colorScheme.secondary,
            trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
        )
    }
}

/** Casilla pequeña "ETIQUETA / valor". */
@Composable
fun StatTile(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
            .padding(horizontal = 10.dp, vertical = 8.dp)
    ) {
        Text(label.uppercase(), fontSize = 10.sp, color = Color(0xFF9CA3AF))
        Text(value, fontSize = 14.sp, fontWeight = FontWeight.Bold)
    }
}

fun StatType.label(): String = when (this) {
    StatType.Hp -> "PV"
    StatType.HpPer -> "PV %"
    StatType.Atk -> "ATQ"
    StatType.AtkPer -> "ATQ %"
    StatType.Def -> "DEF"
    StatType.DefPer -> "DEF %"
    StatType.CritRate -> "Prob. crit."
    StatType.CritDMG -> "Daño crit."
    StatType.EM -> "Maestría"
    StatType.ER -> "Recarga"
    StatType.HealingBonus -> "Curación"
    StatType.AnemoDMG -> "Bono Anemo"
    StatType.CryoDMG -> "Bono Cryo"
    StatType.ElectroDMG -> "Bono Electro"
    StatType.GeoDMG -> "Bono Geo"
    StatType.HydroDMG -> "Bono Hydro"
    StatType.PyroDMG -> "Bono Pyro"
    StatType.DendroDMG -> "Bono Dendro"
    StatType.PhysicalDMG -> "Bono Físico"
}

fun StatType.format(value: Float): String =
    if (this in setOf(StatType.Hp, StatType.Atk, StatType.Def, StatType.EM)) "%.0f".format(value)
    else "%.1f %%".format(value)

fun ElementType.damageBonusStat(): StatType = when (this) {
    ElementType.Pyro -> StatType.PyroDMG
    ElementType.Geo -> StatType.GeoDMG
    ElementType.Dendro -> StatType.DendroDMG
    ElementType.Anemo -> StatType.AnemoDMG
    ElementType.Hydro -> StatType.HydroDMG
    ElementType.Cryo -> StatType.CryoDMG
    ElementType.Electro -> StatType.ElectroDMG
    ElementType.Elementless -> StatType.PhysicalDMG
}
