package com.example.fantasy_kengan.ui.pantallas

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

// Pantalla pura: recibe los datos y callbacks. No recibe el ViewModel.
@Composable
fun PantallaAcceso(
    cargando: Boolean,
    mensaje: String,
    onEntrar: (String, String) -> Unit,
    onRegistrar: (String, String) -> Unit,
    onRecuperar: (String) -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Kengan Fantasy", style = MaterialTheme.typography.headlineMedium)
        Text("Accede con tu correo para guardar tus combates.")
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(
            value = email, onValueChange = { email = it },
            label = { Text("Correo electronico") }, modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = password, onValueChange = { password = it },
            label = { Text("Contrasena") }, visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        if (mensaje.isNotEmpty()) Text(mensaje, color = MaterialTheme.colorScheme.error)
        Spacer(Modifier.height(12.dp))
        Button(
            enabled = !cargando && email.isNotBlank() && password.isNotBlank(),
            modifier = Modifier.fillMaxWidth(),
            onClick = { onEntrar(email, password) }
        ) { Text("Iniciar sesion") }
        OutlinedButton(
            enabled = !cargando && email.isNotBlank() && password.length >= 6,
            modifier = Modifier.fillMaxWidth(),
            onClick = { onRegistrar(email, password) }
        ) { Text("Crear cuenta") }
        TextButton(
            enabled = !cargando && email.isNotBlank(),
            onClick = { onRecuperar(email) }
        ) { Text("He olvidado mi contrasena") }
    }
}
