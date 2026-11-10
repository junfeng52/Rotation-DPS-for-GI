package com.github.junfeng52.rotationdpsforgi.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)
private val ElectroColorScheme = darkColorScheme(
    background = BackgroundColor,
    primary = Color(0xFF7C3AED),
    secondary = Color(0xFFA855F7),
    onBackground = Color.White
)

private val PyroColorScheme = darkColorScheme(
    background = BackgroundColor,
    primary = Color(0xFF7C3AED),
    secondary = Color(0xFFA855F7),
    onBackground = Color.White
)
private val HydroColorScheme = darkColorScheme(
    background = BackgroundColor,
    primary = Color(0xFF7C3AED),
    secondary = Color(0xFFA855F7),
    onBackground = Color.White
)
private val AnemoColorScheme = darkColorScheme(
    background = BackgroundColor,
    primary = Color(0xFF7C3AED),
    secondary = Color(0xFFA855F7),
    onBackground = Color.White
)
private val CryoColorScheme = darkColorScheme(
    background = BackgroundColor,
    primary = Color(0xFF7C3AED),
    secondary = Color(0xFFA855F7),
    onBackground = Color.White
)

private val DendroColorScheme = darkColorScheme(
    background = BackgroundColor,
    primary = Color(0xFF7C3AED),
    secondary = Color(0xFFA855F7),
    onBackground = Color.White
)

private val GeoColorScheme = darkColorScheme(
    background = BackgroundColor,
    primary = Color(0xFF7C3AED),
    secondary = Color(0xFFA855F7),
    onBackground = Color.White
)

private val ElementlessColorScheme = darkColorScheme(
    background = BackgroundColor,
    primary = Color(0xFF7C3AED),
    secondary = Color(0xFFA855F7),
    onBackground = Color.White
)

@Composable
fun RotationDPSForGITheme(
    element: ElementType = ElementType.Elementless,
    content: @Composable () -> Unit
) {
    val colorScheme = when(element) {
        ElementType.Elementless -> ElementlessColorScheme
        ElementType.Pyro -> ElementlessColorScheme
        ElementType.Hydro -> ElementlessColorScheme
        ElementType.Anemo -> ElementlessColorScheme
        ElementType.Electro -> ElementlessColorScheme
        ElementType.Cryo -> ElementlessColorScheme
        ElementType.Geo -> ElementlessColorScheme
        else -> ElementlessColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}