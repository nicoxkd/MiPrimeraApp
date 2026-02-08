# Mi Primera App

## Descripción
Esta aplicación es una práctica para el módulo de Programación Multimedia y Dispositivos Móviles .
El objetivo es demostrar el uso de navegación entre actividades, paso de datos con Intents y el uso obligatorio de `ViewBinding`.

## Funcionalidades
1.  **Login:** Validación de campos y paso de usuario a la siguiente pantalla.
2.  **Inicio:** Menú principal que recibe el nombre del usuario y permite navegar.
3.  **Contacto:** Formulario que **devuelve datos** (nombre, email, mensaje) a la pantalla de Inicio usando `registerForActivityResult`.
4.  **Sobre Nosotros:** Pantalla informativa estática.
5.  **Localización:** Pantalla de ubicación estática.

## Tecnologías utilizadas
* **Lenguaje:** Kotlin
* **Entorno:** Android Studio
* **UI:** XML con ViewBinding (ActivityBinding.inflate)
* **Navegación:** Intents explícitos y Result API.

