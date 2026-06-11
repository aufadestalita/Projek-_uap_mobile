package com.example.infojurusanunila.data.model

import com.google.gson.annotations.SerializedName

data class Fakultas(
    @SerializedName("id") val id: Int,
    @SerializedName("nama") val nama: String,
    @SerializedName("singkatan") val singkatan: String,
    @SerializedName("imageUrl") val imageUrl: String, // Pastikan ini sesuai dengan key di Gist
    @SerializedName("jurusanList") val jurusanList: List<Jurusan>
)
