package com.github.junfeng52.rotationdpsforgi.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType

@Composable
fun RotationDPSForGITheme(
    element: ElementType = ElementType.Elementless,
    content: @Composable () -> Unit
) {
    val colorScheme = darkColorScheme(
        primary = element.primaryColor,
        secondary = element.secondaryColor,
        background = element.backgroundColor,
        surface = element.surfaceColor
    )

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}