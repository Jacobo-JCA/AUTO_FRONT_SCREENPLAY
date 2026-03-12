# Serenity Screenplay E2E Automation

Este es un framework de automatización End-to-End construido con Serenity BDD utilizando el patrón Screenplay.

## 1. Arquitectura y Diseño

El proyecto sigue el patrón **Screenplay** de Serenity BDD. Este patrón se basa en los principios de diseño SOLID y mejora la mantenibilidad, reutilización y legibilidad de las pruebas al separar las preocupaciones en:
- **Actores**: Los protagonistas de las pruebas.
- **Tareas**: Acciones de alto nivel (lo que el actor intenta lograr).
- **Interacciones**: Acciones de bajo nivel (cómo interactúa con el sistema, ej. clic, escribir).
- **Preguntas**: Verificaciones para obtener información del sistema.

## 2. Requisitos Previos

Para ejecutar este proyecto necesitarás:
- **Java 17** o superior.
- **Gradle** (se recomienda usar el wrapper `gradlew` incluido).

## 3. Ejecución de Pruebas

Puedes ejecutar las pruebas desde la raíz del proyecto usando los siguientes comandos:

**Linux / Mac:**
```bash
./gradlew clean test
```

**Windows:**
```bash
gradlew clean test
```

## 4. Reportes de Ejecución

Serenity genera reportes visuales detallados automáticamente después de cada ejecución. Puedes visualizarlos abriendo el siguiente archivo en tu navegador:

`target/site/serenity/index.html`

Estos reportes incluyen evidencia paso a paso, capturas de pantalla (si están configuradas), los pasos ejecutados y los resultados finales de las pruebas.
