# Estructuras de Datos: Colas en Java 

Implementación práctica de tres variantes de la estructura de datos **Cola** (*Queue*) en **Java**, desarrolladas bajo el principio **FIFO** (*First-In, First-Out* / Primero en entrar, primero en salir).

## Descripción de los proyectos

El repositorio está dividido en tres implementaciones independientes, cada una con su respectiva clase principal (`Main`) para ejecutar pruebas de funcionamiento:

1. **Cola Dinámica (`ColaDinamica.java` / `MainDinamica.java`)**
   * Implementación basada en memoria dinámica mediante nodos enlazados (`Nodo`).
   * No tiene un límite fijo de capacidad; crece y se reduce conforme se agregan o eliminan elementos.
   * **Métodos incluidos:** `encolar()`, `desencolar()`, `peek()`, `estaVacia()`, `contarElementos()` y `mostrar()`.

2. **Cola Estática (`ColaEstatica.java` / `MainEstatica.java`)**
   * Implementación basada en un arreglo de tamaño fijo definido al instanciar la cola.
   * Controla el desbordamiento (*overflow*) y el subdesbordamiento (*underflow*).
   * **Métodos incluidos:** `encolar()`, `desencolar()`, `peek()`, `estaVacia()`, `estaLlena()` y `mostrar()`.

3. **Cola Estática Circular (`ColaEstaticaCircular.java` / `MainCircular.java`)**
   * Optimización de la cola estática sobre arreglo utilizando aritmética modular (`% capacidad`) para reutilizar los espacios liberados al desencolar elementos.
   * **Métodos incluidos:** `encolar()`, `desencolar()`, `peek()`, `estaVacia()`, `estaLlena()` y `mostrar()`.

## Estructura del repositorio

```text
Colas/
└── Cola/
    ├── Nodo.java
    ├── ColaDinamica.java
    ├── MainDinamica.java
    ├── ColaEstatica.java
    ├── MainEstatica.java
    ├── ColaEstaticaCircular.java
    └── MainCircular.java
```

## Requisitos
* **Java Development Kit (JDK)** 8 o superior.

## Instalación y ejecución

1. **Clona el repositorio:**
   ```bash
   git clone https://github.com
   ```

2. **Ingresa al directorio del código fuente:**
   ```bash
   cd Colas/Cola
   ```

3. **Compila los archivos `.java`:**
   ```bash
   javac *.java
   ```

4. **Ejecuta la implementación que desees probar:**
   * **Cola Dinámica:**
     ```bash
     java MainDinamica
     ```
   * **Cola Estática:**
     ```bash
     java MainEstatica
     ```
   * **Cola Circular:**
     ```bash
     java MainCircular
     ```

## 👤 Autor
* **Lalo-Loz** - [Perfil de GitHub](https://github.com)
