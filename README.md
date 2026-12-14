# Kengan Fantasy — Practica IV (Firebase + ViewModel)

Aplicacion educativa Android con Kotlin y Jetpack Compose, basada en la practica anterior
de Kengan Fantasy. Los combates se guardan en Cloud Firestore y se sincronizan en tiempo real.

## Funciones

- Lista de combates, filtro por empresa, detalle y media de puntos por luchador.
- Alta y borrado en Firestore, con escucha automatica de modificaciones.
- Estado central de los combates en `FantasyViewModel` con `StateFlow`.
- Registro, inicio de sesion y recuperacion de contrasena por Firebase Authentication.
- Edicion y borrado de registros propios, con validacion en cliente y reglas del servidor.
- Imagenes locales o imagenes mediante URL con Glide.
- SMS con informacion del mejor luchador, bajo pulsacion del usuario y permiso Android.

## Configuracion obligatoria

**Lee [docs/PRACTICA_IV_CONFIGURACION.md](docs/PRACTICA_IV_CONFIGURACION.md)**.
Es necesario añadir manualmente `app/google-services.json` desde el proyecto Firebase,
activar Email/Password y publicar las reglas de `firestore.rules`. El JSON real no se
incluye en este repositorio.

## Estructura

```text
app/src/main/java/com/example/fantasy_kengan/
  MainActivity.kt
  model/Luchador.kt
  data/LuchadoresData.kt
  data/FirebaseRepository.kt
  shared/FantasyViewModel.kt
  shared/AuthViewModel.kt
  navigation/Keys.kt
  navigation/Navigation.kt
  ui/pantallas/PantallaAcceso.kt
  ui/pantallas/Pantallas.kt
  ui/pantallas/PantallaCrear.kt
  ui/pantallas/PantallaDetalle.kt
  ui/componentes/
```

La documentacion y capturas de la practica anterior siguen disponibles en `docs/`.
Esas capturas pertenecen a la version anterior, no a la version con Firebase.

## Verificación

La aplicación compiló con la configuración local de Firebase y se abrió en un Redmi 13.
Con dos cuentas temporales se comprobó directamente en Firebase el registro, el inicio
de sesión y que otra cuenta no puede editar un combate ajeno. La
[guía de configuración](docs/PRACTICA_IV_CONFIGURACION.md#verificación) detalla lo
probado y lo que queda por comprobar desde la interfaz.
