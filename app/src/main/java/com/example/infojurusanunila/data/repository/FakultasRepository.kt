package com.example.infojurusanunila.data.repository

import com.example.infojurusanunila.data.datasource.FakultasRemoteDataSource
import com.example.infojurusanunila.data.model.Fakultas

// Repository = "Manajer Data"
// ViewModel tidak perlu tahu data dari mana (network/local)
// Repository yang menentukan sumber data terbaik
class FakultasRepository(
    private val remoteDataSource: FakultasRemoteDataSource = FakultasRemoteDataSource()
) {
    suspend fun getFakultasList(): Result<List<Fakultas>> {
        return try {
            val data = remoteDataSource.fetchFakultasList()
            Result.success(data)
        } catch (e: Exception) {
            Result.failure(e) // error ditangkap di sini, bukan di ViewModel
        }
    }
}