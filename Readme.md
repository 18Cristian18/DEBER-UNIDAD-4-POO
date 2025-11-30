# Sistema de Gestión de Contenidos Audiovisuales

Este proyecto es una aplicación Java diseñada para gestionar diferentes tipos de contenidos audiovisuales (Películas, Series, Documentales, Videos Musicales y Podcasts). Implementa principios de Programación Orientada a Objetos, Patrón MVC, Principios SOLID y Persistencia de datos mediante archivos CSV.

##  Características

*   **Arquitectura MVC:** Separación clara entre Modelo (Datos), Vista (Interfaz de Consola) y Controlador (Lógica).
*   **Persistencia de Datos:** Lectura y escritura automática de datos en formato CSV (`contenidos.csv`).
*   **Gestión de Listas:** Soporte para guardar múltiples temporadas por serie e investigadores por documental.
*   **Clean Code:** Código refactorizado para legibilidad y mantenibilidad.
*   **Pruebas Unitarias:** Cobertura de tests con **JUnit 5**.

##  Estructura del Proyecto

```text
src/
└── uni1a/
    ├── modelo/          # Clases POJO (Pelicula, Serie, etc.)
    ├── vista/           # Interfaz de usuario (ConsolaVista)
    ├── controlador/     # Lógica de negocio (ContenidoControlador)
    ├── persistencia/    # Manejo de archivos (ArchivoServicio)
    └── MainApp.java     # Punto de entrada
test/
└── uni1a/
    └── PruebasUnitarias.java # Tests JUnit 5
```

## Tecnologías Utilizadas
*   Java JDK 17+
*   JUnit 5 (Jupiter)
*   Visual Studio Code (Entorno de desarrollo)

##  Instalación y Ejecución

1.  **Clonar el repositorio** (o descargar los archivos):
    ```bash
    git clone https://github.com/18Cristian18/DEBER-UNIDAD-2-POO.git
    ```

2.  **Compilar y Ejecutar:**
    *   Abrir el proyecto en VS Code.
    *   Ejecutar el archivo `src/uni1a/MainApp.java`.

3.  **Ejecutar Pruebas:**
    *   Ir al panel de "Testing" (ícono de matraz) en VS Code.
    *   Presionar el botón de "Run All Tests" (▶).
    *   Asegurarse de que la carpeta `test` esté configurada como "Source Folder".

##  Principios SOLID Aplicados

*   **SRP (Single Responsibility):** Cada clase tiene una única función (ej. `ArchivoServicio` solo maneja archivos, no lógica de negocio).
*   **OCP (Open/Closed):** El sistema permite agregar nuevos tipos (ej. `Podcast`) extendiendo `ContenidoAudiovisual` sin modificar el código base de persistencia drásticamente.
*   **LSP (Liskov Substitution):** Cualquier subclase de `ContenidoAudiovisual` puede ser usada por el controlador indistintamente.
```