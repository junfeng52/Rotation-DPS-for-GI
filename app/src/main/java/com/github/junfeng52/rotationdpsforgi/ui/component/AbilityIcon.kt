package com.github.junfeng52.rotationdpsforgi.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.junfeng52.rotationdpsforgi.calc.RotationActions
import com.github.junfeng52.rotationdpsforgi.model.Character

/**
 * Icono de una acción (sin texto). Ataques normales, cargados y descendentes: icono del tipo de arma; habilidad y
 * definitiva: retrato del personaje. Insignias: arriba a la izquierda quién la hace, arriba a la derecha ×repeticiones y
 * abajo a la derecha el nº de golpes de la cadena (ataque normal) o el tipo de acción (C, ↓, E, Q). Habilidad y definitiva
 * usan los iconos reales del personaje (res-char-icon); si no existen (Viajero) se muestra su retrato.
 */
@Composable
fun AbilityIcon(character: Character?, a: RotationActions.Action, size: Dp, onClick: () -> Unit) {
    val kind = a.type.kind
    val ring = character?.element?.secondaryColor ?: kind.color()
    val dark = Color(0xFF111827)
    val slot = when (a.type) {
        RotationActions.Type.SKILL -> "skill_1"
        RotationActions.Type.BURST -> "ult"
        else -> null
    }
    // Iconos reales de habilidad y definitiva (res-char-icon: «<personaje>_skill_1», «<personaje>_ult»).
    val custom = rememberCharIcon(character, a.ownerName, slot ?: "none")
    Box(Modifier.size(size).clickable(onClick = onClick)) {
        Box(
            Modifier.matchParentSize().padding(size * 0.07f).clip(CircleShape)
                .background(Brush.verticalGradient(listOf((character?.element?.primaryColor ?: ring).copy(alpha = 0.9f), Color(0xFF2B1B1B))))
                .border(2.dp, ring, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            when {
                custom != 0 && slot != null -> Image(painterResource(custom), null, Modifier.fillMaxSize().padding(size * 0.02f))
                character != null && slot == null -> Image(painterResource(character.weaponType.iconId), null, Modifier.fillMaxSize().padding(size * 0.2f))
                character != null -> ResImage(character.imageId, null, Modifier.fillMaxSize(), ContentScale.Crop, targetWidthPx = 192)
                else -> Text(kind.glyph(), color = Color.White, fontWeight = FontWeight.Bold, fontSize = (size.value * 0.4f).sp)
            }
        }
        if (character != null && slot == null) {
            ResImage(
                character.imageId, null,
                Modifier.align(Alignment.TopStart).size(size * 0.36f).clip(CircleShape).border(1.5.dp, ring, CircleShape),
                ContentScale.Crop, targetWidthPx = 128
            )
        }
        if (a.reps > 1) {
            Text(
                "×${a.reps}", color = Color.White, fontWeight = FontWeight.Bold, fontSize = (size.value * 0.24f).sp,
                modifier = Modifier.align(Alignment.TopEnd).clip(RoundedCornerShape(50)).background(dark).padding(horizontal = 5.dp, vertical = 1.dp)
            )
        }
        Box(
            Modifier.align(Alignment.BottomEnd).size(size * 0.38f).clip(CircleShape).background(kind.color()).border(1.dp, dark, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                if (a.type == RotationActions.Type.ATTACK) "${a.k}" else kind.glyph(),
                color = dark, fontWeight = FontWeight.Bold, fontSize = (size.value * 0.22f).sp
            )
        }
    }
}
