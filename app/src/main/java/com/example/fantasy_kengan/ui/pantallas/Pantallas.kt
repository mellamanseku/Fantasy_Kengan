package com.example.fantasy_kengan.ui.pantallas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fantasy_kengan.data.LuchadoresData
import com.example.fantasy_kengan.model.Luchador
import com.example.fantasy_kengan.ui.componentes.BuscadorEmpresa
import com.example.fantasy_kengan.ui.componentes.tarjetaLuchador

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaLista(
    luchadores: List<Luchador>,
    onCrear: () -> Unit,
    onDetalle: (Int) -> Unit,
    onBorrar: (List<Int>) -> Unit,
    usuarioId: String,
    onSalir: () -> Unit,
    onEnviarSms: (String) -> Unit
) {
    val textoBusqueda = rememberTextFieldState()
    var telefono by remember { mutableStateOf("") }

    var empresaSeleccionada by remember {
        mutableStateOf("")
    }

    var modoBorrado by remember {
        mutableStateOf(false)
    }

    var mostrarDialogo by remember {
        mutableStateOf(false)
    }

    val seleccionados = remember {
        mutableStateListOf<Int>()
    }

    val visibles =
        if (
            textoBusqueda.text.isBlank() ||
            empresaSeleccionada.isBlank()
        ) {
            luchadores
        } else {
            luchadores.filter {
                it.empresa == empresaSeleccionada
            }
        }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Kengan Fantasy")
                }
            )
        },
        floatingActionButton = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (!modoBorrado) {
                    ExtendedFloatingActionButton(
                        onClick = onCrear
                    ) {
                        Text("Añadir combate")
                    }
                }

                ExtendedFloatingActionButton(
                    onClick = {
                        if (!modoBorrado) {
                            seleccionados.clear()
                            modoBorrado = true
                        } else {
                            mostrarDialogo = true
                        }
                    }
                ) {
                    Text(
                        if (modoBorrado) {
                            "Confirmar borrado"
                        } else {
                            "Borrar"
                        }
                    )
                }

                if (modoBorrado) {
                    TextButton(
                        onClick = {
                            seleccionados.clear()
                            modoBorrado = false
                        }
                    ) {
                        Text("Salir del modo borrado")
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth()) {
                Text("Usuario conectado", modifier = Modifier.weight(1f))
                TextButton(onClick = onSalir) { Text("Cerrar sesion") }
            }
            OutlinedTextField(
                value = telefono,
                onValueChange = { telefono = it },
                label = { Text("Telefono para enviar SMS") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedButton(
                onClick = { onEnviarSms(telefono) },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Enviar SMS del mejor luchador") }

            BuscadorEmpresa(
                empresas = LuchadoresData.empresas,
                texto = textoBusqueda,
                onEmpresaSeleccionada = { empresa ->
                    empresaSeleccionada = empresa

                    // Evita borrar selecciones de otro filtro.
                    seleccionados.clear()
                }
            )

            Text(
                text = "${visibles.size} combates",
                style = MaterialTheme.typography.labelLarge
            )

            if (modoBorrado) {
                Text(
                    text = "Seleccionados: ${seleccionados.size}"
                )
            }

            if (visibles.isEmpty()) {
                Text("No hay combates para mostrar.")
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(
                    bottom = 220.dp
                )
            ) {
                items(
                    items = visibles,
                    key = { it.id }
                ) { luchador ->
                    tarjetaLuchador (
                        luchador = luchador,
                        modoBorrado = modoBorrado && luchador.ownerUid == usuarioId,
                        seleccionado = seleccionados.contains(
                            luchador.id
                        ),
                        onSeleccionar = { marcado ->
                            if (marcado) {
                                if (!seleccionados.contains(luchador.id)) {
                                    seleccionados.add(luchador.id)
                                }
                            } else {
                                seleccionados.remove(luchador.id)
                            }
                        },
                        onVerDetalle = {
                            onDetalle(luchador.id)
                        }
                    )
                }
            }
        }
    }

    if (mostrarDialogo) {
        AlertDialog(
            onDismissRequest = {
                mostrarDialogo = false
            },
            title = {
                Text("Borrar combates")
            },
            text = {
                Text(
                    "Se eliminarán ${seleccionados.size} registros. " +
                            "¿Quieres continuar?"
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onBorrar(seleccionados.toList())

                        seleccionados.clear()
                        mostrarDialogo = false
                        modoBorrado = false
                    }
                ) {
                    Text("Borrar")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        mostrarDialogo = false
                    }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}