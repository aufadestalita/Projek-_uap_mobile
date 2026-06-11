package com.example.infojurusanunila

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import coil.Coil
import coil.ImageLoader
import com.example.infojurusanunila.data.network.RetrofitInstance
import com.example.infojurusanunila.ui.navigation.AppNavigation
import com.example.infojurusanunila.ui.theme.InfoJurusanUnilaTheme
import com.example.infojurusanunila.ui.viewmodel.FakultasViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: FakultasViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Inisialisasi Coil untuk menggunakan OkHttpClient dari RetrofitInstance
        // Ini penting agar Coil membawa "User-Agent" saat mengambil gambar dari Wikipedia/Gist
        val imageLoader = ImageLoader.Builder(this)
            .okHttpClient(RetrofitInstance.okHttpClient)
            .build()
        Coil.setImageLoader(imageLoader)

        setContent {
            InfoJurusanUnilaTheme {
                AppNavigation(viewModel = viewModel)
            }
        }
    }
}
