# ContacAppJhoiner

ContacAppJhoiner es una aplicación móvil nativa para Android diseñada para la gestión eficiente de contactos. La aplicación permite a los usuarios almacenar, buscar y organizar sus contactos personales de manera local, ofreciendo una interfaz moderna y fluida.

## Características Principales

*   **Gestión de Contactos:** Permite añadir nuevos registros y editar los existentes con información detallada como nombre, teléfono y correo electrónico.
*   **Búsqueda en Tiempo Real:** Filtro dinámico que permite localizar contactos rápidamente por su nombre o teléfono conforme el usuario escribe.
*   **Sistema de Favoritos:** Opción para marcar contactos destacados mediante un botón dedicado y filtrar la lista principal para visualizar únicamente los elementos marcados.
*   **Persistencia de Datos:** Almacenamiento local robusto mediante Room que garantiza que la información se mantenga disponible incluso después de cerrar la aplicación.
*   **Eliminación de Registros:** Interfaz intuitiva para remover contactos de la base de datos de forma permanente.

## Tecnologías Utilizadas

El proyecto ha sido desarrollado siguiendo los estándares modernos de la industria para el ecosistema Android:

*   **Lenguaje:** Kotlin 1.9+
*   **Interfaz de Usuario:** Jetpack Compose (UI Declarativa)
*   **Arquitectura:** MVVM (Model-View-ViewModel)
*   **Base de Datos:** Room Persistence Library (SQLite)
*   **Componentes de Diseño:** Material Design 3 (Material3)
*   **Gestión de Estado:** Kotlin Coroutines y Flow para actualizaciones reactivas de la interfaz en tiempo real.

## Estructura del Proyecto

El código fuente está organizado de la siguiente manera:

*   `data/model/`: Definición de la entidad Contacto y esquemas de datos.
*   `data/database/`: Configuración de Room, DAOs y cliente de base de datos.
*   `ui/screens/`: Componentes de interfaz de usuario y pantallas principales.
*   `ui/viewmodel/`: Lógica de negocio y gestión del estado de la UI.
*   `ui/theme/`: Definiciones de colores, tipografías y estilos globales.

## Requisitos de Instalación

Para ejecutar este proyecto en un entorno de desarrollo, se requiere:

1.  Android Studio Iguana | 2023.2.1 o superior.
2.  JDK 17 instalado y configurado.
3.  SDK de Android con nivel de API 24 (Android 7.0) como mínimo.

### Pasos para la ejecución:

1.  Clonar este repositorio o descargar el código fuente.
2.  Abrir el proyecto desde Android Studio.
3.  Sincronizar el proyecto con los archivos Gradle.
4.  Ejecutar la aplicación en un emulador o dispositivo físico con Android 7.0+.

## Arquitectura y Buenas Prácticas

La aplicación implementa una separación clara de responsabilidades:
*   El **Modelo** se encarga de la estructura y persistencia de datos.
*   La **Vista** (Compose) es agnóstica a la lógica y solo reacciona a los estados.
*   El **ViewModel** actúa como intermediario, procesando los datos y exponiéndolos mediante Flows para asegurar que la UI siempre esté sincronizada con la fuente de verdad.

## Licencia

Este proyecto es de uso educativo y personal. Se permite la modificación y distribución bajo los términos de la licencia MIT.
