@file:OptIn(com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi::class)

package com.example.fantasy_kengan.ui.pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.bumptech.glide.integration.compose.GlideImage
import androidx.compose.ui.unit.dp
import com.example.fantasy_kengan.data.LuchadoresData
import com.example.fantasy_kengan.model.Luchador
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalle(
    luchador: Luchador,
    registros: List<Luchador>,
    onVolver: () -> Unit,
    puedeEditar: Boolean,
    onEditar: () -> Unit
) {
    val combates = registros.filter {
        it.nombre == luchador.nombre
    }

    val media =
        if (combates.isEmpty()) {
            0.0
        } else {
            combates.map { it.puntos }.average()
        }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(luchador.nombre)
                },
                navigationIcon = {
                    TextButton(onClick = onVolver) {
                        Text("←")
                    }
                },
                actions = {
                    if (puedeEditar) TextButton(onClick = onEditar) { Text("Editar") }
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (luchador.imagenUrl.isNotBlank()) {
                GlideImage(
                    model = luchador.imagenUrl,
                    contentDescription = luchador.nombre,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxWidth().height(300.dp)
                )
            } else {
                Image(
                    painter = painterResource(luchador.imagen),
                    contentDescription = luchador.nombre,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxWidth().height(300.dp)
                )
            }

            Text(
                text = luchador.nombre,
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = "Empresa: ${luchador.empresa}",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "Combates registrados: ${combates.size}"
            )

            Text(
                text = "Media de puntos: " +
                        String.format(
                            Locale.getDefault(),
                            "%.1f",
                            media
                        )
            )

            HorizontalDivider()

            Text(
                text = "Combate seleccionado",
                style = MaterialTheme.typography.titleLarge
            )

            Text("Rival: ${luchador.empresaRival}")
            Text("Fecha: ${luchador.fecha}")
            Text("Puntos: ${luchador.puntos}")

            Text(
                text = "Estilos: " +
                        luchador.estilos.joinToString(", ")
            )

            HorizontalDivider()

            Text(
                text = "Información del luchador",
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = LuchadoresData.biografiaDe(luchador.nombre),
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}