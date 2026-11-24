package com.github.junfeng52.rotationdpsforgi.dpscalc.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import com.github.junfeng52.rotationdpsforgi.dpscalc.domain.Element

data class Palette(val accent: Color, val bg: Color) {
    val card get() = lerp(bg, Color.White, 0.06f)
    val field get() = lerp(bg, accent, 0.14f)
    val text = Color(0xFFF2EEF7)
    val muted = Color(0xFF9A98A6)
}

fun paletteFor(e: Element): Palette = when (e) {
    Element.PYRO -> Palette(Color(0xFFF4856B), Color(0xFF1A100E))
    Element.HYDRO -> Palette(Color(0xFF6BB0F4), Color(0xFF0F1620))
    Element.ANEMO -> Palette(Color(0xFF6BF4CB), Color(0xFF0E1A17))
    Element.ELECTRO -> Palette(Color(0xFFB57BF4), Color(0xFF140F1C))
    Element.DENDRO -> Palette(Color(0xFFA8F46B), Color(0xFF121A0E))
    Element.CRYO -> Palette(Color(0xFF6BDFF4), Color(0xFF0E1A1C))
    Element.GEO -> Palette(Color(0xFFF4CB6B), Color(0xFF1A160E))
    Element.NONE -> Palette(Color(0xFFCCCCCC), Color(0xFF141414))
}
