package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = SeedTealPrimaryDark,
    secondary = SeedTealSecondaryDark,
    tertiary = SeedBlueTertiaryDark,
    background = SeedBackgroundDark,
    surface = SeedSurfaceDark,
    error = SeedColorError
)

private val LightColorScheme = lightColorScheme(
    primary = SeedTealPrimary,
    secondary = SeedTealSecondary,
    tertiary = SeedBlueTertiary,
    background = SeedBackgroundLight,
    surface = androidx.compose.ui.graphics.Color.White,
    error = SeedColorError
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+ (disable by default for unified SEED PR brand feel)
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
