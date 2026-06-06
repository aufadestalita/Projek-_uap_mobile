package com.example.infojurusanunila.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.infojurusanunila.data.model.Fakultas
import com.example.infojurusanunila.data.repository.FakultasRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

// Sealed class merepresentasikan semua kemungkinan state UI
// Lebih aman dari enum karena bisa membawa data
sealed class FakultasUiState {
    object Loading : FakultasUiState()
    data class Success(val data: List<Fakultas>) : FakultasUiState()
    data class Error(val message: String) : FakultasUiState()
}

class FakultasViewModel(
    private val repository: FakultasRepository = FakultasRepository()
) : ViewModel() {

    // StateFlow → observable state, UI otomatis recompose saat berubah
    private val _uiState = MutableStateFlow<FakultasUiState>(FakultasUiState.Loading)
    val uiState: StateFlow<FakultasUiState> = _uiState // expose sebagai read-only

    init {
        loadFakultas() // otomatis load saat ViewModel dibuat
    }

    fun loadFakultas() {
        // viewModelScope → coroutine otomatis dibatalkan saat ViewModel destroy
        viewModelScope.launch {
            _uiState.value = FakultasUiState.Loading
            val result = repository.getFakultasList()
            _uiState.value = result.fold(
                onSuccess = { FakultasUiState.Success(it) },
                onFailure = { FakultasUiState.Error(it.message ?: "Terjadi kesalahan") }
            )
        }
    }
}