package org.ies.tierno.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = VinoClaro,
    onPrimary = FondoOscuro,
    secondary = CobreClaro,
    onSecondary = FondoOscuro,
    tertiary = CobreClaro,
    background = FondoOscuro,
    onBackground = TextoClaro,
    surface = FondoOscuro,
    onSurface = TextoClaro
)

private val LightColorScheme = lightColorScheme(
    primary = Vino,
    onPrimary = Marfil,
    secondary = Cobre,
    onSecondary = Marfil,
    tertiary = Cobre,
    background = Marfil,
    onBackground = TextoOscuro,
    surface = Marfil,
    onSurface = TextoOscuro
)

@Composable
fun AppDescorchaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
