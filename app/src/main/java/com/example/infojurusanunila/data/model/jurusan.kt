package com.example.infojurusanunila.data.model

import com.google.gson.annotations.SerializedName

data class Jurusan(
    @SerializedName("id") val id: Int,
    @SerializedName("nama") val nama: String,
    @SerializedName("singkatan") val singkatan: String,
    @SerializedName("akreditasi") val akreditasi: String,
    @SerializedName("deskripsi") val deskripsi: String,
    @SerializedName("prospekKerja") val prospekKerja: List<String>
)
