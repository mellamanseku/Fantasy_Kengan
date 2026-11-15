package com.example.fantasy_kengan.ui.componentes

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BuscadorEmpresa(
    empresas: List<String>,
    texto: TextFieldState,
    onEmpresaSeleccionada: (String) -> Unit
) {
    val estadoBusqueda = rememberSearchBarState()
    val scope = rememberCoroutineScope()

    val consulta = texto.text.toString().trim()

    val sugerencias = empresas.filter { empresa ->
        empresa.startsWith(
            prefix = consulta,
            ignoreCase = true
        )
    }

    val campo: @Composable () -> Unit = {
        SearchBarDefaults.InputField(
            textFieldState = texto,
            searchBarState = estadoBusqueda,
            onSearch = {
                val empresa = empresas.firstOrNull {
                    it.equals(consulta, ignoreCase = true)
                }

                if (empresa != null) {
                    onEmpresaSeleccionada(empresa)

                    scope.launch {
                        estadoBusqueda.animateToCollapsed()
                    }
                }
            },
            placeholder = {
                Text("Buscar por empresa")
            },
            trailingIcon = {
                if (texto.text.isNotEmpty()) {
                    TextButton(
                        onClick = {
                            texto.setTextAndPlaceCursorAtEnd("")
                            onEmpresaSeleccionada("")
                        }
                    ) {
                        Text("Limpiar")
                    }
                }
            }
        )
    }

    SearchBar(
        state = estadoBusqueda,
        inputField = campo,
        modifier = Modifier.fillMaxWidth()
    )

    ExpandedFullScreenSearchBar(
        state = estadoBusqueda,
        inputField = campo
    ) {
        androidx.compose.foundation.layout.Column(
            modifier = Modifier.verticalScroll(
                rememberScrollState()
            )
        ) {
            if (sugerencias.isEmpty()) {
                Text("No hay empresas con ese comienzo.")
            }

            sugerencias.forEach { empresa ->
                TextButton(
                    onClick = {
                        texto.setTextAndPlaceCursorAtEnd(empresa)
                        onEmpresaSeleccionada(empresa)

                        scope.launch {
                            estadoBusqueda.animateToCollapsed()
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(empresa)
                }
            }
        }
    }
}