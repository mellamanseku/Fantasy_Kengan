# Practica IV — Firebase y ViewModel

Esta rama amplía la práctica previa (Kengan Fantasy) en lugar de sustituirla.

## Configuración necesaria (pasos que debes completar en Firebase Console)

1. Abre tu proyecto Firebase, en este caso `pgl-joaquinalexander`.
2. En Configuración del proyecto, añade **una app Android** con exactamente este ID:
   `com.example.fantasy_kengan`.
   No uses el paquete de otra práctica (`com.example.estudioserio`).
3. Descarga el archivo **google-services.json** y cópialo en
   `app/google-services.json`. El archivo real está excluido por .gitignore.
4. En **Authentication > Sign-in method**, activa **Correo electrónico/contraseña**.
5. En **Firestore Database**, crea la base si no existe.
6. Abre **Reglas** en Firestore. Si reutilizas una base con otras colecciones, conserva sus reglas y añade únicamente el bloque `match /combates/{id}` del archivo `firestore.rules`. Comprueba que ninguna regla general permita editar combates ajenos antes de publicar.
   No dejes las reglas de prueba abiertas.
7. Abre el proyecto en Android Studio y sincroniza Gradle. Ejecuta en un teléfono/emulador.
8. Registra una cuenta desde la pantalla de acceso. Crea un combate y confirma que aparece
   en Firestore, en la colección **combates**. Cierra y abre la aplicación: debe seguir allí.
9. Prueba editar y borrar un combate propio. Con una segunda cuenta comprueba que no
   puede editar ni borrar los registros del primer usuario.
10. Para enviar un SMS, escribe un número y pulsa el botón. El teléfono debe tener
    capacidad de SMS y una SIM activa. Android pedirá permiso SEND_SMS.

## Qué hace cada parte

- `data/FirebaseRepository.kt`: convierte los documentos en Luchador y observa cambios
  con `addSnapshotListener`. Usa `await()` para guardar, actualizar y borrar.
- `shared/FantasyViewModel.kt`: contiene la lista observable (`StateFlow`), la carga
  en tiempo real y los estados de error/guardado; ejecuta operaciones con `viewModelScope`.
- `shared/AuthViewModel.kt`: iniciar sesión, crear cuenta, cerrar sesión, recuperar clave.
- `navigation/Navigation.kt`: observa los ViewModels; pasa **datos y callbacks** a las
  pantallas y no les pasa objetos ViewModel. Contiene la gestión del permiso de SMS.
- `ui/pantallas/PantallaAcceso.kt`: login y registro.
- `ui/pantallas/PantallaCrear.kt`: formulario para crear/editar; `imagenUrl` opcional.
- `ui/componentes/TarjetaLuchador.kt` y `PantallaDetalle.kt`: Glide carga la URL
  de la imagen si existe y muestra la imagen local si está vacía.

## Seguridad

Las reglas de Firestore impiden que otros usuarios editen o borren combates ajenos.
El campo `ownerUid` se asigna al usuario autenticado al crear un documento.
No subas contraseñas ni el JSON real de Firebase a GitHub.
No es suficiente proteger los botones en la interfaz; se deben publicar las reglas.

## Datos anteriores

Los ejemplos de la práctica III permanecen en `LuchadoresData.kt` como material de
referencia, pero no se insertan automáticamente en Firestore para evitar duplicados o
atribuirlos a un usuario equivocado. La colección nueva se inicia vacía y cada usuario
puede crear sus combates.

## Verificación

- **Android:** Gradle completó `assembleDebug` y `testDebugUnitTest`. El APK de
  depuración se instaló en un Redmi 13 y abrió la pantalla de acceso.
- **Firebase:** con dos cuentas temporales se comprobó el registro y el inicio de
  sesión. El propietario pudo crear, leer, editar y borrar un combate. La segunda
  cuenta pudo leerlo pero no editarlo; sin sesión, la lectura fue denegada.
  Se eliminaron ambas cuentas y el combate de prueba.
- **Por comprobar en el móvil:** el recorrido completo desde la interfaz y el envío
  de SMS. Las pruebas de Firebase se hicieron directamente contra el servicio,
  no desde las pantallas de la app.

Para compilar una copia nueva sigue los pasos de configuración anteriores. El archivo
`app/google-services.json` no está en el repositorio.
