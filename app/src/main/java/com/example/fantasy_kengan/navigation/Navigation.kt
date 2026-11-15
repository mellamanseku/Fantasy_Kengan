package com.example.fantasy_kengan.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.fantasy_kengan.data.LuchadoresData
import com.example.fantasy_kengan.model.Luchador
import com.example.fantasy_kengan.ui.pantallas.PantallaCrear
import com.example.fantasy_kengan.ui.pantallas.PantallaDetalle
import com.example.fantasy_kengan.ui.pantallas.PantallaLista

@Composable
fun Navigation() {
    val pila = rememberNavBackStack(Lista)

    val luchadores = remember {
        mutableStateListOf<Luchador>().apply {
            addAll(LuchadoresData.luchadoresIniciales)
        }
    }

    var siguienteId by remember {
        mutableStateOf(
            (luchadores.maxOfOrNull { it.id } ?: 0) + 1
        )
    }

    NavDisplay(
        backStack = pila,
        onBack = {
            if (pila.size > 1) {
                pila.removeLastOrNull()
            }
        },
        entryProvider = entryProvider {
            entry<Lista> {
                PantallaLista(
                    luchadores = luchadores,
                    onCrear = {
                        pila.add(Crear)
                    },
                    onDetalle = { id ->
                        pila.add(Detalle(id))
                    },
                    onBorrar = { ids ->
                        luchadores.removeAll { luchador ->
                            ids.contains(luchador.id)
                        }
                    }
                )
            }

            entry<Crear> {
                PantallaCrear(
                    onGuardar = { nuevo ->
                        luchadores.add(
                            nuevo.copy(
                                id = siguienteId
                            )
                        )

                        siguienteId++
                        pila.removeLastOrNull()
                    },
                    onCancelar = {
                        pila.removeLastOrNull()
                    }
                )
            }

            entry<Detalle> { destino ->
                val luchador = luchadores.firstOrNull {
                    it.id == destino.id
                }

                if (luchador != null) {
                    PantallaDetalle(
                        luchador = luchador,
                        registros = luchadores,
                        onVolver = {
                            pila.removeLastOrNull()
                        }
                    )
                } else {
                    Text("El registro ya no está disponible.")
                }
            }
        }
    )
}