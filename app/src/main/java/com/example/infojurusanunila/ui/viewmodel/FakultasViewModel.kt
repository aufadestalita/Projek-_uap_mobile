package com.example.infojurusanunila.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.infojurusanunila.data.model.Fakultas
import com.example.infojurusanunila.data.model.Jurusan
import com.example.infojurusanunila.data.repository.FakultasRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class FakultasUiState {
    object Loading : FakultasUiState()
    data class Success(val data: List<Fakultas>) : FakultasUiState()
    data class Error(val message: String) : FakultasUiState()
}

class FakultasViewModel(
    private val repository: FakultasRepository = FakultasRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<FakultasUiState>(FakultasUiState.Loading)
    val uiState: StateFlow<FakultasUiState> = _uiState.asStateFlow()

    // State untuk menyimpan ID fakultas yang difavoritkan
    private val _favoriteFakultasIds = MutableStateFlow<Set<Int>>(emptySet())
    val favoriteFakultasIds: StateFlow<Set<Int>> = _favoriteFakultasIds.asStateFlow()

    // State untuk menyimpan ID jurusan yang difavoritkan
    private val _favoriteJurusanIds = MutableStateFlow<Set<Int>>(emptySet())
    val favoriteJurusanIds: StateFlow<Set<Int>> = _favoriteJurusanIds.asStateFlow()

    init {
        loadFakultas()
    }

    fun loadFakultas() {
        viewModelScope.launch {
            _uiState.value = FakultasUiState.Loading
            val result = repository.getFakultasList()
            _uiState.value = result.fold(
                onSuccess = { FakultasUiState.Success(it) },
                onFailure = { FakultasUiState.Error(it.message ?: "Terjadi kesalahan") }
            )
        }
    }

    fun toggleFavoriteFakultas(id: Int) {
        val current = _favoriteFakultasIds.value
        _favoriteFakultasIds.value = if (current.contains(id)) current - id else current + id
    }

    fun toggleFavoriteJurusan(id: Int) {
        val current = _favoriteJurusanIds.value
        _favoriteJurusanIds.value = if (current.contains(id)) current - id else current + id
    }

    fun getFavoriteFakultas(): List<Fakultas> {
        val state = _uiState.value
        return if (state is FakultasUiState.Success) {
            state.data.filter { _favoriteFakultasIds.value.contains(it.id) }
        } else {
            emptyList()
        }
    }

    fun getFavoriteJurusan(): List<Pair<Jurusan, String>> {
        val state = _uiState.value
        val favorites = mutableListOf<Pair<Jurusan, String>>()
        if (state is FakultasUiState.Success) {
            state.data.forEach { fakultas ->
                fakultas.jurusanList.forEach { jurusan ->
                    if (_favoriteJurusanIds.value.contains(jurusan.id)) {
                        favorites.add(jurusan to fakultas.singkatan)
                    }
                }
            }
        }
        return favorites
    }
}
