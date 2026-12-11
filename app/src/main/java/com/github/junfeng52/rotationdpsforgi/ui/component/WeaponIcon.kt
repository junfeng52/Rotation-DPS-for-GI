package com.github.junfeng52.rotationdpsforgi.ui.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.github.junfeng52.rotationdpsforgi.model.Weapon

/** Color asociado a cada rareza de arma (1★…5★). */
fun rarityColor(rarity: Int): Color = when (rarity) {
    5 -> Color(0xFFF5B83D)
    4 -> Color(0xFFB07CF0)
    3 -> Color(0xFF5B9BE8)
    2 -> Color(0xFF6CC27A)
    else -> Color(0xFF9CA3AF)
}

/** Icono del arma equipada: cambia al icono «despertado» cuando el arma está lo bastante ascendida. */
@Composable
fun WeaponIcon(weapon: Weapon, modifier: Modifier = Modifier) {
    WeaponIcon(weapon.currentIconId, weapon.rarity, modifier, weapon.name)
}

/** Icono de arma con marco del color de su rareza. El tamaño por defecto es 48 dp. */
@Composable
fun WeaponIcon(
    @DrawableRes iconId: Int,
    rarity: Int,
    modifier: Modifier = Modifier,
    contentDescription: String? = null
) {
    val color = rarityColor(rarity)
    val shape = RoundedCornerShape(10.dp)
    Box(
        modifier = modifier
            .size(48.dp)
            .clip(shape)
            .background(color.copy(alpha = 0.18f))
            .border(1.5.dp, color, shape)
    ) {
        Image(
            painter = painterResource(iconId),
            contentDescription = contentDescription,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize().padding(2.dp)
        )
    }
}
