package com.example.fantasy_kengan.shared

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fantasy_kengan.data.FirebaseRepository
import com.example.fantasy_kengan.model.Luchador
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

data class FantasyUiState(
    val luchadores: List<Luchador> = emptyList(),
    val guardando: Boolean = false,
    val error: String? = null
)

// La lista compartida vive en el ViewModel; la UI solo recibe valores y eventos.
class FantasyViewModel : ViewModel() {
    private val repo = FirebaseRepository()
    private val _uiState = MutableStateFlow(FantasyUiState())
    val uiState = _uiState.asStateFlow()
    private var escucha: Job? = null

    fun iniciarEscucha() {
        escucha?.cancel()
        escucha = viewModelScope.launch {
            try {
                repo.observarCombates().collect { lista ->
                    _uiState.value = _uiState.value.copy(luchadores = lista, error = null)
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message ?: "Error al leer Firestore")
            }
        }
    }

    fun detenerEscucha() {
        escucha?.cancel()
        escucha = null
        _uiState.value = FantasyUiState()
    }

    fun limpiarError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    fun crear(luchador: Luchador, onExito: () -> Unit) =
        ejecutar({ repo.crear(luchador) }, onExito)

    fun actualizar(luchador: Luchador, onExito: () -> Unit) =
        ejecutar({ repo.actualizar(luchador) }, onExito)

    fun borrar(luchadores: List<Luchador>, onExito: () -> Unit = {}) =
        ejecutar({ repo.borrar(luchadores.map { it.firestoreId }) }, onExito)

    private fun ejecutar(accion: suspend () -> Unit, onExito: () -> Unit) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(guardando = true, error = null)
            try {
                accion()
                _uiState.value = _uiState.value.copy(guardando = false)
                onExito()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    guardando = false, error = e.message ?: "No se pudo guardar"
                )
            }
        }
    }
}
