package com.github.junfeng52.rotationdpsforgi.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType

private val ElectroColorScheme = darkColorScheme(
    background = ElectroBackground,
    primary = ElectroPrimary,
    secondary = ElectroSecondary,
    surface = ElectroSurface
)

private val PyroColorScheme = darkColorScheme(
    background = PyroBackground,
    primary = PyroPrimary,
    secondary = PyroSecondary,
    surface = PyroSurface
)
private val HydroColorScheme = darkColorScheme(
    background = HydroBackground,
    primary = HydroPrimary,
    secondary = HydroSecondary,
    surface = HydroSurface
)
private val AnemoColorScheme = darkColorScheme(
    background = AnemoBackground,
    primary = AnemoPrimary,
    secondary = AnemoSecondary,
    surface = AnemoSurface
)
private val CryoColorScheme = darkColorScheme(
    background = CryoBackground,
    primary = CryoPrimary,
    secondary = CryoSecondary,
    surface = CryoSurface
)

private val DendroColorScheme = darkColorScheme(
    background = DendroBackground,
    primary = DendroPrimary,
    secondary = DendroSecondary,
    surface = DendroSurface
)

private val GeoColorScheme = darkColorScheme(
    background = GeoBackground,
    primary = GeoPrimary,
    secondary = GeoSecondary,
    surface = GeoSurface
)

private val ElementlessColorScheme = darkColorScheme(
    background = PhysicalBackground,
    primary = PhysicalPrimary,
    secondary = PhysicalSecondary,
    surface = PhysicalSurface
)

@Composable
fun RotationDPSForGITheme(
    element: ElementType = ElementType.Elementless,
    content: @Composable () -> Unit
) {
    val colorScheme = when(element) {
        ElementType.Elementless -> ElementlessColorScheme
        ElementType.Pyro -> PyroColorScheme
        ElementType.Hydro -> HydroColorScheme
        ElementType.Anemo -> AnemoColorScheme
        ElementType.Electro -> ElectroColorScheme
        ElementType.Cryo -> CryoColorScheme
        ElementType.Geo -> GeoColorScheme
        ElementType.Dendro -> DendroColorScheme
        else -> ElementlessColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}