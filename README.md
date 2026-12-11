# Sistema de Gestión de Biblioteca (Java 23)

* **Estudiante:** Sofía Henríquez
* **Cédula:** 32.378.766
* **Materia:**  Lenguaje de Programación III
* **Sección:** 3401BM
* **Video demostrativo:** https://drive.google.com/file/d/1kd6VoI1yRGaFdgIz6A9TaXh6tPuwAMmz/view?usp=drivesdk

## Descripción y Diseño del Sistema
Aplicación de consola desarrollada en **Java 23** que gestiona el inventario y préstamo de materiales bibliográficos utilizando un arreglo estático con capacidad máxima de **50 elementos** (sin el uso de colecciones dinámicas, streams ni archivos externos).

### Estructura de Clases
* **`MaterialBiblioteca`:** Clase base que modela los atributos comunes (código, título, autor, estado de préstamo) y validaciones básicas.
* **`Libro`:** Subclase que hereda de `MaterialBiblioteca` e implementa el comportamiento específico para libros.
* **`Revista`:** Subclase que hereda de `MaterialBiblioteca` e incorpora el atributo de `periodicidad` y número de edición.
* **`Prestable`:** Interfaz que define los contratos de préstamo y devolución de materiales.
* **`Main`:** Clase principal con el menú interactivo por consola, control de capacidad, validación de entradas numéricas mayores a cero (`> 0`) y confirmación (`s/n`) antes de eliminar registros.

## Instrucciones de Ejecución
1. Asegurarse de tener instalado **JDK 23** (o superior compatible).
2. Compilar todos los archivos fuente ubicados en la carpeta `src/`:
   ```bash
   javac src/*.java
