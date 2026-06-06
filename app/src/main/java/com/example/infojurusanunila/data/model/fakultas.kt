package com.example.infojurusanunila.data.model

data class Fakultas(
    val id: Int,
    val nama: String,
    val singkatan: String,
    val imageUrl: String,
    val jurusanList: List<Jurusan>
)