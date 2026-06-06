package com.example.infojurusanunila

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.infojurusanunila.ui.navigation.AppNavigation
import com.example.infojurusanunila.ui.theme.InfoJurusanUnilaTheme
import com.example.infojurusanunila.ui.viewmodel.FakultasViewModel

class MainActivity : ComponentActivity() {
    // viewModels() → ViewModel bertahan saat rotasi layar
    private val viewModel: FakultasViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            InfoJurusanUnilaTheme {
                AppNavigation(viewModel = viewModel)
            }
        }
    }
}