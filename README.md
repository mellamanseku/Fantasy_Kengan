# Kengan Fantasy

Práctica de PGL desarrollada en Kotlin con Jetpack Compose. La aplicación permite registrar actuaciones de luchadores de Kengan Ashura en combates y consultar sus estadísticas.

Cada registro representa un combate de un luchador. Un mismo personaje puede aparecer varias veces. Los combates iniciales, las fechas y las puntuaciones son ficticios para probar la aplicación.

## Abrir y ejecutar

1. Clonar o descargar este repositorio.
2. Abrir la carpeta raíz en Android Studio, donde están settings.gradle.kts y gradlew.bat.
3. Sincronizar Gradle y permitir la instalación del SDK o JDK solicitado por el IDE.
4. Seleccionar un móvil o emulador con Android 7.0 / API 24 o superior.
5. Ejecutar el módulo app.

El proyecto utiliza compileSdk 37, Gradle 9.6.0, AGP 9.4.1, Kotlin 2.2.10, Navigation 3 1.2.1 y Material 3 1.5.0-rc01. La configuración del daemon solicita JDK 25. Se mantienen las versiones del ZIP suministrado.

## Documentación

- [Guía completa en PDF](docs/Guia_KenganFantasy.pdf)
- [Explicación del código y capturas](docs/GUIA.md)
- [Capturas reales del móvil](docs/capturas)
- [Imágenes de fragmentos del código](docs/codigo)

## Estructura

### Vista de la aplicación

<img src="docs/capturas/01-lista.png" alt="Lista de combates" width="240"> <img src="docs/capturas/02-detalle.png" alt="Detalle y estadísticas" width="240"> <img src="docs/capturas/03-formulario.png" alt="Formulario de creación" width="240">

```text
app/src/main/java/com/example/fantasy_kengan/
  MainActivity.kt                 Inicio de Compose
  model/Luchador.kt              Datos de una actuación
  data/LuchadoresData.kt         Listas y registros iniciales
  navigation/Keys.kt             Destinos
  navigation/Navigation.kt       Pila, lista compartida y eventos
  ui/componentes/               Búsqueda, desplegable y tarjeta
  ui/pantallas/Pantallas.kt      PantallaLista
  ui/pantallas/PantallaCrear.kt  Formulario
  ui/pantallas/PantallaDetalle.kt Estadísticas e información
  ui/theme/                     Colores y tipografía
```

## Comprobaciones realizadas el 15 de noviembre de 2026

- Compilación `assembleDebug`: correcta.
- `testDebugUnitTest`: correcta. La prueba existente es la comprobación aritmética de la plantilla, no una prueba funcional de toda la aplicación.
- Capturas reales de lista, detalle, formulario, calendario, borrado y búsqueda obtenidas en un móvil conectado. El usuario realizó las pulsaciones y se capturaron las pantallas por ADB.
- Se comprobó visualmente el filtro Fu → Furumi Pharma y el detalle de Ohma con un registro y media de 80,0.
- No se confirmó ningún borrado ni se creó un combate durante esta sesión de capturas.

## Límites de esta versión

Los registros se mantienen en memoria mediante remember y mutableStateListOf. Los cambios no se conservan al reiniciar la aplicación ni se garantiza conservarlos al recrear la actividad. No hay base de datos, API ni conexión con estadísticas reales.

Las tarjetas del ZIP muestran retrato, nombre, empresa, rival y fecha; los puntos se consultan en el detalle. Tres empresas iniciales tienen colores propios y las demás comparten el color alternativo del tema. Las biografías son breves y contienen también explicaciones de la aplicación: conviene ampliarlas si el profesor exige una biografía extensa. Los ejemplos iniciales usan guiones en la fecha y el formulario genera fechas con barras.

Se conserva el código de aplicación del ZIP. Solo se añade documentación y se amplían las exclusiones de .gitignore para no publicar cachés, compilaciones ni configuración local.

Las imágenes y los personajes pertenecen a sus respectivos titulares. Este repositorio es una práctica educativa; no se declara una licencia sobre material ajeno.
