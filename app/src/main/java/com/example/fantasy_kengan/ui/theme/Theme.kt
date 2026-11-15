package com.example.fantasy_kengan.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ColoresKengan = lightColorScheme(
    primary = RojoKengan,
    onPrimary = Color.White,
    primaryContainer = CremaKengan,
    onPrimaryContainer = Color(0xFF410005),

    secondary = AzulEmpresa,
    onSecondary = Color.White,
    secondaryContainer = AzulSuave,
    onSecondaryContainer = Color(0xFF001D33),

    tertiary = VerdeEmpresa,
    onTertiary = Color.White,
    tertiaryContainer = VerdeSuave,
    onTertiaryContainer = Color(0xFF002112),

    background = FondoKengan,
    onBackground = TextoKengan,
    surface = FondoKengan,
    onSurface = TextoKengan
)

@Composable
fun KenganFantasyTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ColoresKengan,
        typography = Typography,
        content = content
    )
}