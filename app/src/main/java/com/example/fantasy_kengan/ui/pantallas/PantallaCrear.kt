package com.example.fantasy_kengan.ui.pantallas

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fantasy_kengan.data.LuchadoresData
import com.example.fantasy_kengan.model.Luchador
import com.example.fantasy_kengan.ui.componentes.Desplegable
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaCrear(
    onGuardar: (Luchador) -> Unit,
    onCancelar: () -> Unit
) {
    var nombre by rememberSaveable {
        mutableStateOf("")
    }

    var empresa by rememberSaveable {
        mutableStateOf("")
    }

    var rival by rememberSaveable {
        mutableStateOf("")
    }

    var puntos by rememberSaveable {
        mutableStateOf(0f)
    }

    var fecha by rememberSaveable {
        mutableStateOf("")
    }

    var estilos by rememberSaveable {
        mutableStateOf(listOf<String>())
    }

    var mostrarCalendario by remember {
        mutableStateOf(false)
    }

    var error by remember {
        mutableStateOf("")
    }

    val estadoFecha = rememberDatePickerState()

    fun guardarYVolver() {
        if (
            nombre.isBlank() ||
            empresa.isBlank() ||
            rival.isBlank() ||
            fecha.isBlank() ||
            estilos.isEmpty()
        ) {
            error = "Completa todos los campos y selecciona algún estilo."
            return
        }

        if (empresa == rival) {
            error = "Selecciona una empresa rival diferente."
            return
        }

        val nuevo = Luchador(
            id = 0,
            nombre = nombre,
            empresa = empresa,
            estilos = estilos,
            puntos = puntos.roundToInt(),
            empresaRival = rival,
            fecha = fecha,
            imagen = LuchadoresData.imagenDe(nombre)
        )

        onGuardar(nuevo)
    }

    // El botón Atrás del sistema hace lo mismo que la flecha.
    BackHandler {
        guardarYVolver()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Nuevo combate")
                },
                navigationIcon = {
                    TextButton(
                        onClick = {
                            guardarYVolver()
                        }
                    ) {
                        Text("←")
                    }
                },
                actions = {
                    TextButton(onClick = onCancelar) {
                        Text("Cancelar")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Text(
                text = "Completa el combate y pulsa la flecha para guardarlo.",
                style = MaterialTheme.typography.bodyMedium
            )

            Desplegable(
                etiqueta = "Luchador",
                opciones = LuchadoresData.nombres,
                seleccionado = nombre,
                onSeleccionar = {
                    nombre = it
                }
            )

            Desplegable(
                etiqueta = "Empresa representada",
                opciones = LuchadoresData.empresas,
                seleccionado = empresa,
                onSeleccionar = {
                    empresa = it

                    if (rival == empresa) {
                        rival = ""
                    }
                }
            )

            Text(
                text = "Selecciona uno o varios estilos",
                style = MaterialTheme.typography.titleMedium
            )

            LuchadoresData.estilosDisponibles.forEach { estilo ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Checkbox(
                        checked = estilos.contains(estilo),
                        onCheckedChange = { marcado ->
                            estilos =
                                if (marcado) {
                                    estilos + estilo
                                } else {
                                    estilos - estilo
                                }
                        }
                    )

                    Text(
                        text = estilo,
                        modifier = Modifier.padding(top = 12.dp)
                    )
                }
            }

            Text(
                text = "Puntuación: ${puntos.roundToInt()}",
                style = MaterialTheme.typography.titleMedium
            )

            Slider(
                value = puntos,
                onValueChange = {
                    puntos = it
                },
                valueRange = 0f..100f,
                steps = 99
            )

            Desplegable(
                etiqueta = "Empresa rival",
                opciones = LuchadoresData.empresas.filter {
                    it != empresa
                },
                seleccionado = rival,
                onSeleccionar = {
                    rival = it
                }
            )

            OutlinedButton(
                onClick = {
                    mostrarCalendario = true
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    if (fecha.isBlank()) {
                        "Seleccionar fecha"
                    } else {
                        "Fecha: $fecha"
                    }
                )
            }

            if (error.isNotBlank()) {
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Text(
                text = "La puntuación es una valoración de nuestra app.",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }

    if (mostrarCalendario) {
        DatePickerDialog(
            onDismissRequest = {
                mostrarCalendario = false
            },
            confirmButton = {
                TextButton(
                    enabled = estadoFecha.selectedDateMillis != null,
                    onClick = {
                        val milisegundos = estadoFecha.selectedDateMillis

                        if (milisegundos != null) {
                            val formato = SimpleDateFormat(
                                "dd/MM/yyyy",
                                Locale.getDefault()
                            )

                            formato.timeZone = TimeZone.getTimeZone("UTC")
                            fecha = formato.format(Date(milisegundos))

                            mostrarCalendario = false
                        }
                    }
                ) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        mostrarCalendario = false
                    }
                ) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(
                state = estadoFecha
            )
        }
    }
}