package com.github.junfeng52.rotationdpsforgi.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.junfeng52.rotationdpsforgi.model.HitKind

fun HitKind.color(): Color = when (this) {
    HitKind.Normal -> Color(0xFF60A5FA)
    HitKind.Charged -> Color(0xFF2DD4BF)
    HitKind.Plunge -> Color(0xFF4ADE80)
    HitKind.Skill -> Color(0xFFFBBF24)
    HitKind.Burst -> Color(0xFFF472B6)
    HitKind.Other -> Color(0xFFA78BFA)
    HitKind.All -> Color(0xFF9CA3AF)
}

fun HitKind.glyph(): String = when (this) {
    HitKind.Normal -> "N"
    HitKind.Charged -> "C"
    HitKind.Plunge -> "↓"
    HitKind.Skill -> "E"
    HitKind.Burst -> "Q"
    HitKind.Other -> "★"
    HitKind.All -> "•"
}

fun HitKind.title(): String = when (this) {
    HitKind.Normal -> "Ataque normal"
    HitKind.Charged -> "Ataque cargado"
    HitKind.Plunge -> "Ataque descendente"
    HitKind.Skill -> "Habilidad elemental (E)"
    HitKind.Burst -> "Definitiva (Q)"
    HitKind.Other -> "Pasiva / otro"
    HitKind.All -> "Todos"
}

fun HitKind.shortName(): String = when (this) {
    HitKind.Normal -> "Normales"
    HitKind.Charged -> "Cargados"
    HitKind.Plunge -> "Descendentes"
    HitKind.Skill -> "Habilidad (E)"
    HitKind.Burst -> "Definitiva (Q)"
    HitKind.Other -> "Pasivas / otros"
    HitKind.All -> "Todos"
}

/** Círculo de color con la letra del tipo de golpe (N, C, ↓, E, Q, ★). */
@Composable
fun KindBadge(kind: HitKind, size: Dp = 36.dp, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.size(size).clip(CircleShape).background(kind.color()),
        contentAlignment = Alignment.Center
    ) {
        Text(kind.glyph(), color = Color(0xFF111827), fontWeight = FontWeight.Bold, fontSize = (size.value * 0.42f).sp)
    }
}
