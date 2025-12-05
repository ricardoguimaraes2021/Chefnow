package com.example.chefnow.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = MintGreen,
    onPrimary = CharcoalGreen,
    primaryContainer = DarkGreen,
    onPrimaryContainer = LightSage,
    secondary = Avocado,
    onSecondary = CharcoalGreen,
    secondaryContainer = ForestGreen,
    onSecondaryContainer = PaleGreen,
    tertiary = SoftOrange,
    onTertiary = CharcoalGreen,
    tertiaryContainer = TerraCotta,
    onTertiaryContainer = CreamWhite,
    background = CharcoalGreen,
    onBackground = PaleGreen,
    surface = DarkGray,
    onSurface = PaleGreen,
    surfaceVariant = WarmGray,
    onSurfaceVariant = LightSage,
    error = ErrorRed,
    onError = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = ForestGreen,
    onPrimary = Color.White,
    primaryContainer = LightSage,
    onPrimaryContainer = DarkGreen,
    secondary = SageGreen,
    onSecondary = Color.White,
    secondaryContainer = MintGreen,
    onSecondaryContainer = DarkGreen,
    tertiary = TerraCotta,
    onTertiary = Color.White,
    tertiaryContainer = SoftOrange,
    onTertiaryContainer = DarkGray,
    background = PaleGreen,
    onBackground = CharcoalGreen,
    surface = CreamWhite,
    onSurface = CharcoalGreen,
    surfaceVariant = LightSage,
    onSurfaceVariant = WarmGray,
    error = ErrorRed,
    onError = Color.White
)

@Composable
fun ChefNowTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
