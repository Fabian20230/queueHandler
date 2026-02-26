#  Sistema de Simulación con Cola Enlazada (Maven)
---
## 1. Cómo compilar la librería

Para procesar el código fuente del módulo base donde reside la estructura de datos:

# Navegar a la carpeta 'queue'
mvn clean compile

### Explicación

Este comando utiliza el ciclo de vida de Maven para limpiar compilaciones anteriores y compilar el proyecto. Valida la sintaxis de la clase `QueueLinked<T>` y sus nodos, generando los archivos binarios `.class` que servirán como base para el resto del sistema.

---
## 2. Cómo instalar en local

Para registrar la estructura de datos en el repositorio local de la máquina:

# Ejecutar dentro de la carpeta 'queue'
mvn install

### Explicación

El comando `install` empaqueta la librería en un archivo `.jar` y la almacena en el repositorio local de Maven (directorio `.m2`). Esto permite que el módulo `queueHandler` pueda importar la estructura de datos como una dependencia válida sin necesidad de copiar manualmente los archivos fuente.

---
## 3. Cómo compilar el handler

Para preparar el simulador de música vinculando la lógica de negocio con la librería instalada:

# Navegar a la carpeta 'queueHandler'
mvn clean compile

### Explicación
Durante esta fase, Maven resuelve dependencias externas y busca en el repositorio local el artefacto correspondiente a la librería `queue`. Esto asegura que el simulador tenga acceso a todos los métodos de la cola antes de ejecutarse.

---
## 4. Cómo ejecutar desde consola

Para iniciar la aplicación principal y comenzar la simulación:

# Ejecutar desde la raíz de 'queueHandler'
mvn exec:java "-Dexec.mainClass=umg.edu.gt.simulator.MusicSimulator"

### Explicación
Se utiliza el plugin `exec-maven-plugin` para levantar la Máquina Virtual de Java (JVM) con el Classpath configurado automáticamente. De esta manera se ejecuta el punto de entrada principal del programa (`MusicSimulator`) junto con todas sus dependencias.

---
## 5. Explicación del diseño

El sistema se basa en un modelo de desacoplamiento modular.

### Módulo de Datos

Contiene la implementación propia de una Cola Enlazada. Gestiona la memoria de forma dinámica mediante nodos y referencias. Este módulo es completamente independiente de la lógica del reproductor.

### Módulo de Aplicación

Contiene el motor de simulación que procesa objetos de la clase `Song`. Se encarga del flujo de reproducción y del control de prioridades.

### Beneficios del diseño

- Separación clara de responsabilidades.
- Mayor facilidad de mantenimiento.
- Reutilización de la estructura de datos en otros proyectos.

---
## 6. Decisiones técnicas

### Uso de Tipos Genéricos `<T>`

La estructura fue diseñada como `QueueLinked<T>` para garantizar polimorfismo. Esto permite que la cola pueda almacenar cualquier tipo de objeto en el futuro, no solamente canciones.

### Complejidad O(1)

Se seleccionó una cola enlazada para asegurar que las operaciones:

- `enqueue()` → O(1)
- `dequeue()` → O(1)

se realicen en tiempo constante, evitando el costo de redimensionamiento que presentan los arreglos dinámicos.

### Gestión con Maven

Se adoptó Maven para:

- Estandarizar el proceso de compilación.
- Automatizar la gestión de dependencias externas.
- Facilitar el empaquetado y la ejecución del proyecto.

---
## 7. Implementación de Prioridades

La gestión de prioridades se resolvió mediante una estrategia de colas múltiples jerarquizadas.

### Clasificación

Se utilizan dos instancias de la cola:

- `highPriorityQueue` (P1)
- `normalPriorityQueue` (P2)

### Jerarquía de salida

El motor de reproducción aplica la siguiente lógica:

1. Vaciar completamente la cola de alta prioridad (P1).
2. Cuando P1 se encuentra vacía, comenzar a procesar la cola normal (P2).

### Principio FIFO

Dentro de cada nivel de prioridad, se respeta estrictamente el orden de llegada de las canciones.

---

## 8. Manejo de la simulación de duración

Para lograr una experiencia realista en la terminal se implementaron dos mecanismos.

### Sincronización de tiempo

Thread.sleep(1000);

Este método pausa el hilo de ejecución exactamente un segundo por cada unidad de tiempo definida en la duración de la canción, simulando el paso del tiempo real.

### Interfaz dinámica

Se implementó una barra de progreso visual utilizando el símbolo `[*]`. La barra se actualiza sobre la misma línea de la consola, simulando una animación sin saturar la pantalla con texto repetitivo.



