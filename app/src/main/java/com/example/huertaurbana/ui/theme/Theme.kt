package com.example.huertaurbana.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// =========================================================================
// 1. DEFINICIÓN DE PALETAS DE COLOR (LightColorScheme y DarkColorScheme)
//    NOTA: Estas variables (LightPrimary, LightBackground, etc.) deben estar
//    definidas en ui/theme/Color.kt para que este archivo compile correctamente.
// =========================================================================

// Paleta Clara (LightColorScheme)
// Utiliza los colores definidos en la Propuesta de Diseño Visual del caso [cite: 66]
private val LightColorScheme = lightColorScheme(
    primary = LightPrimary, // Verde Esmeralda [cite: 73]
    onPrimary = LightOnPrimary, // Blanco
    primaryContainer = LightPrimaryContainer, // Verde Esmeralda 10%
    secondary = LightSecondary, // Amarillo Mostaza [cite: 74]
    tertiary = LightTertiary, // Marrón Claro [cite: 75]

    background = LightBackground, // Blanco Suave (#F7F7F7) [cite: 70]
    surface = LightSurface, // Blanco Suave

    onSurface = LightOnSurface, // Gris Oscuro (#333333) [cite: 87]
    onSurfaceVariant = LightOnSurfaceVariant // Gris Medio (#666666) [cite: 89]
)

// Paleta Oscura (DarkColorScheme, usando una implementación base)
private val DarkColorScheme = darkColorScheme(
    primary = LightPrimary, // Mantenemos el Verde Esmeralda
    onPrimary = Color.White,
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onSurface = Color.White,
)

// =========================================================================
// 2. FUNCIÓN PRINCIPAL DEL TEMA (HuertaurbanaTheme)
// =========================================================================

@Composable
fun HuertaurbanaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // Elige el esquema de color basándose en el tema del sistema (aunque priorizamos el claro)
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        // Usa la tipografía de Type.kt (Montserrat/Playfair) [cite: 79, 83]
        content = content
    )
}