package com.example.unimypet.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

/**
 * Esquema de colores oscuro personalizado para UnimyPet.
 * Usa tonos suaves y saturados que funcionan bien en fondos oscuros.
 */
private val DarkColorScheme = darkColorScheme(
    primary = GreenPrimaryLight,
    onPrimary = GreenPrimaryDark,
    primaryContainer = GreenPrimaryDark,
    onPrimaryContainer = GreenPrimaryLight,
    secondary = AmberSecondaryLight,
    onSecondary = AmberSecondaryDark,
    secondaryContainer = AmberSecondaryDark,
    onSecondaryContainer = AmberSecondaryLight,
    tertiary = SkyTertiaryLight,
    onTertiary = SkyTertiary,
    background = BackgroundDark,
    onBackground = OnSurfaceDark,
    surface = SurfaceDark,
    onSurface = OnSurfaceDark,
    surfaceVariant = SurfaceVariantDark,
    error = ErrorColor,
    onError = Color.White
)

/**
 * Esquema de colores claro personalizado para UnimyPet.
 * Tonos cálidos y naturales que evocan el cuidado animal.
 */
private val LightColorScheme = lightColorScheme(
    primary = GreenPrimary,
    onPrimary = OnGreenPrimary,
    primaryContainer = GreenPrimaryLight,
    onPrimaryContainer = GreenPrimaryDark,
    secondary = AmberSecondary,
    onSecondary = OnAmberSecondary,
    secondaryContainer = AmberSecondaryLight,
    onSecondaryContainer = AmberSecondaryDark,
    tertiary = SkyTertiary,
    onTertiary = OnSkyTertiary,
    background = BackgroundLight,
    onBackground = OnSurfaceLight,
    surface = SurfaceLight,
    onSurface = OnSurfaceLight,
    surfaceVariant = SurfaceVariantLight,
    error = ErrorColor,
    onError = Color.White
)

/**
 * Tema principal de la aplicación UnimyPet.
 *
 * @param darkTheme Si true, aplica el tema oscuro
 * @param dynamicColor Si true y el dispositivo soporta Material You (Android 12+),
 *                     utiliza colores dinámicos del sistema. Desactivado por defecto
 *                     para mantener la identidad visual de la marca.
 * @param content Contenido composable bajo este tema
 */
@Composable
fun UnimyPetTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Desactivado para mantener branding consistente
    content: @Composable () -> Unit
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