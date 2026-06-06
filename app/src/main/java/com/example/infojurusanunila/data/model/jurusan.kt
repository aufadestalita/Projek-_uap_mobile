package com.example.infojurusanunila.data.model

data class Jurusan(
    val id: Int,
    val nama: String,
    val singkatan: String,
    val akreditasi: String,
    val deskripsi: String,
    val prospekKerja: List<String>
)