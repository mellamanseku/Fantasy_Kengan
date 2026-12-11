package com.example.fantasy_kengan.navigation

import android.Manifest
import android.content.pm.PackageManager
import android.telephony.SmsManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.fantasy_kengan.shared.AuthViewModel
import com.example.fantasy_kengan.shared.FantasyViewModel
import com.example.fantasy_kengan.ui.pantallas.PantallaAcceso
import com.example.fantasy_kengan.ui.pantallas.PantallaCrear
import com.example.fantasy_kengan.ui.pantallas.PantallaDetalle
import com.example.fantasy_kengan.ui.pantallas.PantallaLista

@Composable
fun Navigation(
    fantasyVM: FantasyViewModel = viewModel(),
    authVM: AuthViewModel = viewModel()
) {
    val context = LocalContext.current
    val pila = rememberNavBackStack(Lista)
    val fantasy by fantasyVM.uiState.collectAsStateWithLifecycle()
    val autenticacion by authVM.uiState.collectAsStateWithLifecycle()
    val usuario = autenticacion.uid

    LaunchedEffect(usuario) {
        if (usuario == null) {
            fantasyVM.detenerEscucha()
            while (pila.size > 1) pila.removeLastOrNull()
        } else {
            fantasyVM.iniciarEscucha()
        }
    }

    // Un SMS real requiere permiso y siempre empieza con un clic del usuario.
    var smsPendiente by remember { mutableStateOf<Pair<String, String>?>(null) }
    fun enviarSms(numero: String, mensaje: String) {
        try {
            val sms = context.getSystemService(SmsManager::class.java)
                ?: error("Este dispositivo no permite enviar SMS")
            sms.sendTextMessage(numero, null, mensaje, null, null)
            Toast.makeText(context, "SMS solicitado al operador", Toast.LENGTH_LONG).show()
        } catch (e: Exception) {
            Toast.makeText(context, e.message ?: "Error al enviar SMS", Toast.LENGTH_LONG).show()
        }
    }
    val pedirPermiso = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { concedido ->
        val pendiente = smsPendiente
        smsPendiente = null
        if (concedido && pendiente != null) enviarSms(pendiente.first, pendiente.second)
    }

    if (usuario == null) {
        PantallaAcceso(
            cargando = autenticacion.cargando,
            mensaje = autenticacion.mensaje,
            onEntrar = authVM::entrar,
            onRegistrar = authVM::registrar,
            onRecuperar = authVM::recuperar
        )
    } else {
        NavDisplay(
            backStack = pila,
            onBack = { if (pila.size > 1) pila.removeLastOrNull() },
            entryProvider = entryProvider {
                entry<Lista> {
                    PantallaLista(
                        luchadores = fantasy.luchadores,
                        usuarioId = usuario,
                        onSalir = authVM::salir,
                        onCrear = { pila.add(Crear) },
                        onDetalle = { id -> pila.add(Detalle(id)) },
                        onBorrar = { ids ->
                            val seleccionados = fantasy.luchadores.filter { it.id in ids && it.ownerUid == usuario }
                            fantasyVM.borrar(seleccionados)
                        },
                        onEnviarSms = { numero ->
                            val mejor = fantasy.luchadores.maxByOrNull { it.puntos }
                            if (mejor == null) {
                                Toast.makeText(context, "Todavia no hay combates", Toast.LENGTH_SHORT).show()
                            } else if (numero.isBlank()) {
                                Toast.makeText(context, "Introduce un numero", Toast.LENGTH_SHORT).show()
                            } else {
                                val mensaje = "Kengan Fantasy: el mejor luchador es ${mejor.nombre}, con ${mejor.puntos} puntos."
                                if (ContextCompat.checkSelfPermission(context, Manifest.permission.SEND_SMS) == PackageManager.PERMISSION_GRANTED) {
                                    enviarSms(numero, mensaje)
                                } else {
                                    smsPendiente = numero to mensaje
                                    pedirPermiso.launch(Manifest.permission.SEND_SMS)
                                }
                            }
                        }
                    )
                }
                entry<Crear> {
                    PantallaCrear(
                        onGuardar = { luchador -> fantasyVM.crear(luchador) { pila.removeLastOrNull() } },
                        onCancelar = { pila.removeLastOrNull() }
                    )
                }
                entry<Detalle> { destino ->
                    val luchador = fantasy.luchadores.firstOrNull { it.id == destino.id }
                    if (luchador == null) {
                        Text("El combate ya no esta disponible.")
                    } else {
                        PantallaDetalle(
                            luchador = luchador,
                            registros = fantasy.luchadores,
                            puedeEditar = luchador.ownerUid == usuario,
                            onEditar = { pila.add(Editar(luchador.id)) },
                            onVolver = { pila.removeLastOrNull() }
                        )
                    }
                }
                entry<Editar> { destino ->
                    val luchador = fantasy.luchadores.firstOrNull { it.id == destino.id }
                    if (luchador == null || luchador.ownerUid != usuario) {
                        Text("No puedes editar este combate.")
                    } else {
                        PantallaCrear(
                            inicial = luchador,
                            onGuardar = { cambios ->
                                fantasyVM.actualizar(cambios) { pila.removeLastOrNull() }
                            },
                            onCancelar = { pila.removeLastOrNull() }
                        )
                    }
                }
            }
        )
    }

    if (fantasy.error != null) {
        AlertDialog(
            onDismissRequest = fantasyVM::limpiarError,
            title = { Text("Error de Firestore") },
            text = { Text(fantasy.error.orEmpty()) },
            confirmButton = {
                TextButton(onClick = fantasyVM::limpiarError) { Text("Aceptar") }
            }
        )
    }
}
