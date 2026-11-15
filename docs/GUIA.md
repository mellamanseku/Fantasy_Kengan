# Guía del proyecto Kengan Fantasy

Esta guía describe el proyecto incluido en Fantasy_Kengan.zip. Las capturas de funcionamiento se han obtenido de la aplicación instalada en el móvil; las imágenes de código son reproducciones legibles de líneas exactas del ZIP, no capturas del editor de Android Studio.

## Recorrido de la aplicación

MainActivity carga el tema y Navigation. Navigation mantiene la lista y la pila de destinos. La pantalla principal recibe los registros y emite eventos de creación, detalle y borrado. El formulario devuelve un objeto nuevo y el detalle calcula sus estadísticas a partir de la lista compartida.

## Lista principal

La pantalla inicial muestra tres combates de ejemplo. Las tarjetas usan imágenes locales y colores diferentes para las tres empresas iniciales. Cada tarjeta abre el detalle. Añadir combate abre el formulario y Borrar activa la selección múltiple.

![Lista principal](capturas/01-lista.png)

## Detalle de Ohma

La captura muestra un combate registrado de Ohma y una media de 80,0 puntos, que coincide con el registro inicial del ZIP. Se muestran empresa, rival, fecha, puntos y estilos. La información del personaje continúa más abajo mediante desplazamiento.

![Detalle de Ohma](capturas/02-detalle.png)

## Creación de un combate

El formulario tiene desplegables de luchador y empresa, selección múltiple de categorías y puntuación. El resto de los campos se encuentra al desplazar la pantalla. La flecha valida y guarda; Cancelar vuelve sin crear un registro.

![Creación de un combate](capturas/03-formulario.png)

## Selección de fecha

El calendario permite elegir el día y confirmar con Aceptar. Cancelar cierra el diálogo sin modificar el campo. La fecha confirmada se convierte a texto para guardarla en el modelo.

![Selección de fecha](capturas/04-calendario.png)

## Confirmación del borrado

En modo borrado aparecen casillas y el botón de añadir deja de mostrarse. Al pulsar Confirmar borrado se abre este diálogo. Solo al confirmar se eliminan los identificadores seleccionados. Durante esta sesión se canceló el diálogo: no se borraron registros.

![Confirmación del borrado](capturas/05-confirmacion-borrado.png)

## Sugerencias de empresas

Al escribir Fu aparece Furumi Pharma. El filtrado de sugerencias utiliza startsWith e ignora mayúsculas. La lista de opciones procede del objeto LuchadoresData, no de una conexión a Internet.

![Sugerencias de empresas](capturas/06-busqueda.png)

## Resultado del filtro

Al seleccionar Furumi Pharma, la lista principal muestra únicamente a Takeshi Wakatsuki, asociado a esa empresa en los datos iniciales. Limpiar restablece la consulta y vuelve a mostrar la lista completa.

![Resultado del filtro](capturas/07-filtro.png)

## El modelo del combate

Luchador agrupa los datos de una actuación en un combate. El nombre puede repetirse en varios registros; el id identifica cada actuación. estilos es una lista porque admite varias categorías e imagen guarda un identificador de drawable.

[Ver código fuente](../app/src/main/java/com/example/fantasy_kengan/model/Luchador.kt#L3)

![El modelo del combate](codigo/01-modelo.png)

## Estado compartido

Navigation es el padre de las pantallas. rememberNavBackStack conserva la pila de destinos y mutableStateListOf crea la lista observable. addAll copia los datos iniciales. siguienteId comienza después del identificador más alto y aumenta al guardar.

[Ver código fuente](../app/src/main/java/com/example/fantasy_kengan/navigation/Navigation.kt#L16)

![Estado compartido](codigo/02-estado.png)

## Guardar y volver

El formulario envía el registro mediante onGuardar. El padre crea una copia con un id nuevo, añade el registro a la lista y retira Crear de la pila. Cancelar solo retira el destino. Las pantallas no reciben ni modifican la pila directamente.

[Ver código fuente](../app/src/main/java/com/example/fantasy_kengan/navigation/Navigation.kt#L55)

![Guardar y volver](codigo/03-navegacion.png)

## Sugerencias por prefijo

El texto se convierte a String y se eliminan espacios externos. filter recorre las empresas y startsWith selecciona las que empiezan por la consulta, ignorando mayúsculas. Cuando la consulta está vacía, todas las empresas cumplen el criterio.

[Ver código fuente](../app/src/main/java/com/example/fantasy_kengan/ui/componentes/BuscadorEmpresa.kt#L23)

![Sugerencias por prefijo](codigo/04-busqueda.png)

## Lista perezosa y selección

LazyColumn compone los registros según se necesitan. items recorre la lista visible y key utiliza el id para mantener la identidad de cada tarjeta. Las casillas se controlan con una lista de identificadores seleccionados y cada tarjeta comunica los eventos al padre.

[Ver código fuente](../app/src/main/java/com/example/fantasy_kengan/ui/pantallas/Pantallas.kt#L139)

![Lista perezosa y selección](codigo/05-lista.png)

## Validación del formulario

Antes de guardar se comprueba que exista luchador, empresa, rival, fecha y algún estilo. Se impide seleccionar la misma empresa como rival. El registro se crea con id provisional 0: Navigation asigna el definitivo. Los puntos se convierten a entero.

[Ver código fuente](../app/src/main/java/com/example/fantasy_kengan/ui/pantallas/PantallaCrear.kt#L61)

![Validación del formulario](codigo/06-validacion.png)

## Conversión de la fecha

DatePicker proporciona el día seleccionado como milisegundos. SimpleDateFormat genera el texto dd/MM/yyyy. La zona UTC evita desplazar el día al convertir ese valor. El diálogo se cierra después de confirmar una selección válida.

[Ver código fuente](../app/src/main/java/com/example/fantasy_kengan/ui/pantallas/PantallaCrear.kt#L249)

![Conversión de la fecha](codigo/07-calendario.png)

## Estadísticas del personaje

filter reúne los registros con el mismo nombre. map obtiene sus puntos y average calcula la media. Si la lista está vacía se usa 0.0. Se calcula con los datos de la aplicación, no con un historial oficial de la serie.

[Ver código fuente](../app/src/main/java/com/example/fantasy_kengan/ui/pantallas/PantallaDetalle.kt#L24)

![Estadísticas del personaje](codigo/08-estadisticas.png)

## Imágenes locales

painterResource carga la imagen del proyecto a partir de su identificador. contentDescription describe el retrato para accesibilidad. ContentScale.Crop recorta la imagen para rellenar el área cuadrada de 76 dp.

[Ver código fuente](../app/src/main/java/com/example/fantasy_kengan/ui/componentes/TarjetaLuchador.kt#L59)

![Imágenes locales](codigo/09-imagenes.png)

## Destinos de Navigation 3

Lista y Crear son objetos porque no necesitan parámetros. Detalle es una clase con id para localizar el combate seleccionado. Serializable permite guardar las claves de navegación. El modelo Luchador no se pasa completo dentro de la clave.

[Ver código fuente](../app/src/main/java/com/example/fantasy_kengan/navigation/Keys.kt#L6)

![Destinos de Navigation 3](codigo/10-claves.png)

## Componentes y responsabilidades

MainActivity solo inicia la aplicación. LuchadoresData contiene tres nombres, doce empresas, cinco categorías y tres registros iniciales. Desplegable encapsula un menú con campo de solo lectura. tarjetaLuchador combina Row, Column, Image, Text y Checkbox. BuscadorEmpresa comparte el campo de entrada entre SearchBar y ExpandedFullScreenSearchBar.

PantallaLista conserva su estado local de búsqueda, selección y diálogo, pero recibe la lista del padre. PantallaCrear conserva los campos con rememberSaveable, utiliza Slider de 0 a 100 con 99 valores interiores y DatePickerDialog. PantallaDetalle calcula el número de registros y la media de puntos del mismo personaje. Color.kt, Theme.kt y Type.kt definen la apariencia.

## Datos y eventos

El padre baja los datos mediante parámetros. Las pantallas suben eventos mediante funciones lambda. Por ejemplo, PantallaCrear ejecuta onGuardar(nuevo); Navigation asigna el id y añade el objeto a la lista observable. El botón de borrado no elimina por nombre: envía los ids seleccionados. Una eliminación no afecta a todos los combates del mismo personaje salvo que se hayan marcado todos.

## Preguntas para la defensa

**¿Por qué se puede repetir un luchador?** Porque cada objeto describe una actuación en un combate, con sus propios puntos, rival y fecha.

**¿Por qué no está todo en MainActivity?** Cada archivo tiene una función: datos, navegación, pantalla o componente reutilizable.

**¿Por qué mutableStateListOf?** Compose observa las modificaciones de la lista y actualiza la interfaz al añadir o eliminar.

**¿Qué diferencia hay entre remember y rememberSaveable?** remember conserva valores entre recomposiciones; rememberSaveable permite restaurar ciertos valores del formulario al recrear la pantalla. Ninguno implica una base de datos permanente.

**¿Cómo se obtiene la media?** Se filtran todos los registros con el mismo nombre, se extraen los puntos y se calcula average.

**¿Cómo se muestran las imágenes?** Son recursos locales de drawable. El modelo guarda su identificador y painterResource carga el recurso.

**¿Qué cambia al borrar?** El padre elimina los registros cuyos ids estén en la selección recibida, únicamente al confirmar el diálogo.

## Validación y límites

La compilación assembleDebug y la prueba unitaria existente finalizaron correctamente el 15/11/2026. Las pantallas de las imágenes se observaron en un móvil real. No se verificó durante las capturas un ciclo completo de alta o eliminación, y la prueba de plantilla no acredita esos flujos.

Se conservó el código del ZIP. Las tarjetas aún no muestran puntos, las empresas adicionales reutilizan un color alternativo, las biografías requieren ampliación para cubrir plenamente el texto extenso del enunciado y los cambios de la lista no son persistentes. La compilación emite un aviso de obsolescencia del overload de Slider, sin impedir generar el APK.
