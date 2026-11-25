package com.example.genshincalc

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

data class ElementPalette(
    val primary: Color,
    val secondary: Color,
    val bgTop: Color,
    val bgBottom: Color
)

fun Element.palette(): ElementPalette = when (this) {
    Element.PYRO -> ElementPalette(Color(0xFFFF7A45), Color(0xFFFFB38A), Color(0xFF5A1A0F), Color(0xFF1A0A07))
    Element.HYDRO -> ElementPalette(Color(0xFF4DA8FF), Color(0xFF9AD0FF), Color(0xFF0F2F63), Color(0xFF060F22))
    Element.ANEMO -> ElementPalette(Color(0xFF4DE0C0), Color(0xFFA0F0DC), Color(0xFF0E4A44), Color(0xFF051A19))
    Element.ELECTRO -> ElementPalette(Color(0xFFB985FF), Color(0xFFD8B8FF), Color(0xFF38195F), Color(0xFF120824))
    Element.DENDRO -> ElementPalette(Color(0xFF8BD450), Color(0xFFC3EE9C), Color(0xFF1F4A12), Color(0xFF0A1807))
    Element.CRYO -> ElementPalette(Color(0xFF7FE3F5), Color(0xFFC2F3FB), Color(0xFF14455A), Color(0xFF07161D))
    Element.GEO -> ElementPalette(Color(0xFFF2C14E), Color(0xFFF8DE9A), Color(0xFF5A4208), Color(0xFF1C1503))
    Element.PHYSICAL -> ElementPalette(Color(0xFFBBBBBB), Color(0xFFDDDDDD), Color(0xFF3A3A3A), Color(0xFF141414))
}

/** Aplica el tema del elemento con transición animada de colores y fondo en degradado. */
@Composable
fun GenshinTheme(element: Element, content: @Composable () -> Unit) {
    val p = element.palette()
    val spec = tween<Color>(durationMillis = 700)
    val primary by animateColorAsState(p.primary, spec, label = "primary")
    val secondary by animateColorAsState(p.secondary, spec, label = "secondary")
    val top by animateColorAsState(p.bgTop, spec, label = "top")
    val bottom by animateColorAsState(p.bgBottom, spec, label = "bottom")

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = primary,
            secondary = secondary,
            onPrimary = Color.Black,
            background = bottom,
            surface = bottom,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Box(
            Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(top, bottom)))
        ) { content() }
    }
}
