package com.example.infojurusanunila.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

// Menggunakan warna yang kita definisikan di Color.kt
private val AestheticColorScheme = lightColorScheme(
    primary = PrimaryBlue,     // Biru untuk elemen utama
    secondary = SoftPink,      // Pink untuk elemen aksen
    tertiary = SoftPink,       // Bisa pakai pink juga untuk aksen ketiga
    surface = SurfaceGray,     // Abu-abu muda untuk latar card
    background = BackgroundWhite // Putih lembut untuk latar belakang layar
)

@Composable
fun InfoJurusanUnilaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AestheticColorScheme,
        typography = Typography,
        content = content
    )
}