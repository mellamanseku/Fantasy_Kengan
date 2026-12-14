@file:OptIn(com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi::class)

package com.example.fantasy_kengan.ui.componentes

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.bumptech.glide.integration.compose.GlideImage
import androidx.compose.ui.unit.dp
import com.example.fantasy_kengan.model.Luchador

@Composable
fun tarjetaLuchador(
    luchador: Luchador,
    modoBorrado: Boolean,
    seleccionado: Boolean,
    onSeleccionar: (Boolean) -> Unit,
    onVerDetalle: () -> Unit
) {
    val colores = MaterialTheme.colorScheme

    val fondo = when (luchador.empresa) {
        "Yamashita Corporation" -> colores.primaryContainer
        "Furumi Pharma" -> colores.secondaryContainer
        "Nishihonji Security Services" -> colores.tertiaryContainer
         else -> colores.surfaceVariant
    }

    val texto = when (luchador.empresa) {
        "Yamashita Corporation" -> colores.onPrimaryContainer
        "Furumi Pharma" -> colores.onSecondaryContainer
        "Nishihonji Security Services" -> colores.onTertiaryContainer
        else -> colores.onSurfaceVariant
    }

    Card(
        colors = CardDefaults.cardColors(
            containerColor = fondo,
            contentColor = texto
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                if(modoBorrado) {
                    onSeleccionar(!seleccionado)
                } else {
                    onVerDetalle()
                }
            }
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (luchador.imagenUrl.isNotBlank()) {
                GlideImage(
                    model = luchador.imagenUrl,
                    contentDescription = "Retrato de ${luchador.nombre}",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(76.dp)
                )
            } else {
                Image(
                    painter = painterResource(luchador.imagen),
                    contentDescription = "Retrato de ${luchador.nombre}",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(76.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = luchador.nombre,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = luchador.empresa,
                    style = MaterialTheme.typography.bodySmall
                )
                Text(
                    text = "Contra ${luchador.empresaRival}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = luchador.fecha,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            if(modoBorrado) {
                Checkbox(
                    checked = seleccionado,
                    onCheckedChange = {
                        onSeleccionar(it)
                    }
                )
            }
        }
    }
}
