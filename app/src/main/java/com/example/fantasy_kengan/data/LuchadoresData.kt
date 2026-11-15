package com.example.fantasy_kengan.data

import com.example.fantasy_kengan.R
import com.example.fantasy_kengan.model.Luchador

object LuchadoresData {

    val nombres = listOf(
        "Ohma Tokita",
        "Takeshi Wakatsuki",
        "Cosmo Imai"
    )

    val empresas = listOf(
        "Yamashita Corporation",
        "Furumi Pharma",
        "Nishihonji Security Services",
        "Nogi Group",
        "Motor Head Motors",
        "Gandai",
        "Murder Music",
        "Tochigi Destinyland",
        "United Clothing",
        "Iwami Heavy Industries",
        "Muji TV",
        "Koyo Academy"
    ).sorted()

    //Esto serían las categorías de selección para la app
    val estilosDisponibles = listOf(
        "Golpeo",
        "Agarres",
        "Proyecciones",
        "Sumisiones",
        "Contraataques",
    )

    fun imagenDe(nombre: String): Int {
        return when (nombre) {
            "Ohma Tokita" -> R.drawable.ohma
            "Takeshi Wakatsuki" -> R.drawable.wakatsuki
            "Cosmo Imai" -> R.drawable.cosmo
            else -> R.drawable.ohma
        }
    }

    fun biografiaDe(nombre: String): String {
        return when (nombre) {
            "Ohma Tokita" -> """
              Ohma Tokita es uno de los personajes centrales de
                Kengan Ashura. Su historia está vinculada a los
                combates Kengan y a su relación con Kazuo Yamashita.

                En KenganFantasy podemos registrar distintas
                actuaciones del personaje. Cada registro conserva
                la empresa representada, las categorías de combate,
                la puntuación y la fecha seleccionada.

                Las puntuaciones de esta aplicación son valoraciones
                introducidas por el usuario. Los registros iniciales
                son ejemplos y no representan resultados oficiales
                de la serie.
            """.trimIndent()

            "Takeshi Wakatsuki" -> """
               Takeshi Wakatsuki es un luchador de Kengan Ashura
                que representa a Furumi Pharma. Es conocido por su
                experiencia dentro de los combates Kengan y por su
                destacada fuerza física.

                En esta aplicación podemos registrar varias
                actuaciones del mismo luchador. Al abrir cualquiera
                de ellas se muestra su puntuación individual junto
                con el número de combates registrados y la media
                obtenida entre todos ellos.

                Las fechas y puntuaciones iniciales son datos
                ficticios utilizados para comprobar el funcionamiento
                de las pantallas y los cálculos. 
            """.trimIndent()

            "Cosmo Imai" -> """
                Cosmo Imai es un luchador de Kengan Ashura que
                representa a Nishihonji Security Services. Su perfil
                de combate está relacionado con los agarres y las
                técnicas de sumisión.

                KenganFantasy permite reunir sus actuaciones en
                una lista y consultar cada combate por separado.
                También permite filtrar los registros por empresa,
                añadir nuevas actuaciones y eliminar las que el
                usuario haya seleccionado.

                Las estadísticas de esta pantalla se calculan
                únicamente con los registros de nuestra aplicación.
                No representan el historial oficial del personaje.
            """.trimIndent()

            else -> "No hay información disponible."
        }
    }

    val luchadoresIniciales = listOf(
        Luchador(
            id = 1,
            nombre = "Ohma Tokita",
            empresa = "Yamashita Corporation",
            estilos = listOf("Golpeo", "Agarres", "Proyecciones"),
            puntos = 80,
            empresaRival = "Furumi Pharma",
            fecha = "01-11-2026",
            imagen = R.drawable.ohma
        ),

        Luchador(
            id = 2,
            nombre = "Takeshi Wakatsuki",
            empresa = "Furumi Pharma",
            estilos = listOf("Contraataques"),
            puntos = 88,
            empresaRival = "Nogi Group",
            fecha = "03-11-2026",
            imagen = R.drawable.wakatsuki

        ),

        Luchador(
            id = 3,
            nombre = "Cosmo Imai",
            empresa = "Nishihonji Security Services",
            estilos = listOf("Sumisiones", "Agarres"),
            puntos = 76,
            empresaRival = "Gandai",
            fecha = "05-11-2026",
            imagen = R.drawable.cosmo
        )
    )
}