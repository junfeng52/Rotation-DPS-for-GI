package com.github.junfeng52.rotationdpsforgi.enumerator

import androidx.compose.ui.graphics.Color

enum class ElementType(
    val primaryColor: Color,
    val secondaryColor: Color,
    val backgroundColor: Color,
    val surfaceColor: Color
) {
    Pyro(Color(0xFFDC2626), Color(0xFFF97316), Color(0xFF1A0A0A), Color(0xFF2B1212)),
    Geo(Color(0xFFD97706), Color(0xFFFBBF24), Color(0xFF1A160A), Color(0xFF2B2412)),
    Dendro(Color(0xFF16A34A), Color(0xFF4ADE80), Color(0xFF0A1A0D), Color(0xFF122B16)),
    Anemo(Color(0xFF0D9488), Color(0xFF2DD4BF), Color(0xFF0A1A17), Color(0xFF122B26)),
    Hydro(Color(0xFF0284C7), Color(0xFF38BDF8), Color(0xFF0A121A), Color(0xFF12202B)),
    Cryo(Color(0xFF0EA5E9), Color(0xFF7DD3FC), Color(0xFF0C161D), Color(0xFF152530)),
    Electro(Color(0xFF7C3AED), Color(0xFFA855F7), Color(0xFF100A1C), Color(0xFF1B1229)),
    Elementless(Color(0xFF9CA3AF), Color(0xFFE5E7EB), Color(0xFF111827), Color(0xFF1F2937))
}