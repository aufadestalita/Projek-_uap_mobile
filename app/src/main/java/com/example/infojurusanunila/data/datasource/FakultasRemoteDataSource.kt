package com.example.infojurusanunila.data.datasource

import com.example.infojurusanunila.data.model.Fakultas
import com.example.infojurusanunila.data.network.RetrofitInstance

class FakultasRemoteDataSource {
    suspend fun fetchFakultasList(): List<Fakultas> {
        return RetrofitInstance.api.getFakultasList()
    }
}