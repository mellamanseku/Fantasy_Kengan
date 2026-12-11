package com.example.fantasy_kengan.shared

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

data class AuthUiState(
    val uid: String? = FirebaseAuth.getInstance().currentUser?.uid,
    val cargando: Boolean = false,
    val mensaje: String = ""
)

class AuthViewModel : ViewModel() {
    private val auth = FirebaseAuth.getInstance()
    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState = _uiState.asStateFlow()
    private val listener = FirebaseAuth.AuthStateListener {
        _uiState.value = _uiState.value.copy(uid = it.currentUser?.uid)
    }

    init { auth.addAuthStateListener(listener) }

    fun entrar(email: String, password: String) = operar {
        auth.signInWithEmailAndPassword(email.trim(), password).await()
    }

    fun registrar(email: String, password: String) = operar {
        auth.createUserWithEmailAndPassword(email.trim(), password).await()
    }

    fun recuperar(email: String) = operar {
        auth.sendPasswordResetEmail(email.trim()).await()
        _uiState.value = _uiState.value.copy(mensaje = "Revisa tu correo para restablecer la clave.")
    }

    fun salir() { auth.signOut() }

    fun limpiarMensaje() {
        _uiState.value = _uiState.value.copy(mensaje = "")
    }

    private fun operar(accion: suspend () -> Unit) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(cargando = true, mensaje = "")
            try {
                accion()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(mensaje = e.message ?: "Error de autenticacion")
            } finally {
                _uiState.value = _uiState.value.copy(cargando = false)
            }
        }
    }

    override fun onCleared() {
        auth.removeAuthStateListener(listener)
        super.onCleared()
    }
}
