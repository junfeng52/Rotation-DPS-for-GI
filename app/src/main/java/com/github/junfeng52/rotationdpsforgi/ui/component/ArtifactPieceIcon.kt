package com.github.junfeng52.rotationdpsforgi.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType
import com.github.junfeng52.rotationdpsforgi.model.ArtifactSetImages

/**
 * Imagen de una pieza de artefacto. Si no hay pieza equipada o el conjunto no tiene esa pieza
 * (p. ej. los «Prayers…», que solo tienen tiara), muestra la silueta de la ranura. El tamaño por defecto es 48 dp.
 */
@Composable
fun ArtifactPieceIcon(set: String?, slot: ArtifactType, modifier: Modifier = Modifier) {
    val piece = if (set.isNullOrBlank()) null else ArtifactSetImages.of(set, slot)
    val shape = RoundedCornerShape(10.dp)
    Box(
        modifier = modifier
            .size(48.dp)
            .clip(shape)
            .background(Color.White.copy(alpha = 0.06f))
            .border(1.dp, Color.White.copy(alpha = 0.14f), shape),
        contentAlignment = Alignment.Center
    ) {
        if (piece != null) {
            Image(
                painter = painterResource(piece),
                contentDescription = set,
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize().padding(2.dp)
            )
        } else {
            Image(
                painter = painterResource(slot.iconId),
                contentDescription = null,
                alpha = 0.4f,
                modifier = Modifier.fillMaxSize(0.55f)
            )
        }
    }
}
