package com.example.infojurusanunila.data.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    // 1. Potong URL sampai sebelum nama file "fakultas.json" dan pastikan diakhiri "/"
    private const val BASE_URL = "https://gist.githubusercontent.com/aufadestalita/d95baf60ea5e03b9b48bde4c094307ad/raw/3df1eee01adaf7b02c0ad31eb123eb5f3800fff2/"

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}