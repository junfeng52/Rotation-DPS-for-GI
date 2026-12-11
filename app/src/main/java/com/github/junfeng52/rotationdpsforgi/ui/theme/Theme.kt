package com.github.junfeng52.rotationdpsforgi.ui.theme

import androidx.compose.ui.unit.dp

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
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
        shapes = androidx.compose.material3.Shapes(
            small = androidx.compose.foundation.shape.RoundedCornerShape(10.dp),
            medium = androidx.compose.foundation.shape.RoundedCornerShape(14.dp),
            large = androidx.compose.foundation.shape.RoundedCornerShape(20.dp)
        ),
        content = content
    )
}