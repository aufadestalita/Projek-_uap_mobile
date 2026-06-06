package com.example.infojurusanunila.data.network

import com.example.infojurusanunila.data.model.Fakultas
import retrofit2.http.GET

// Interface ini mendefinisikan "kontrak" endpoint API
// Retrofit akan mengimplementasikannya secara otomatis
interface ApiService {
    @GET("fakultas.json") // endpoint JSON mockup
    suspend fun getFakultasList(): List<Fakultas>
    // suspend → fungsi ini berjalan di Coroutine (async, tidak memblokir UI thread)
}