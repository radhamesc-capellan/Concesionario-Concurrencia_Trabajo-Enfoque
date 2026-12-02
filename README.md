# Concesionario Concurrente

Simulación concurrente de un concesionario de coches desarrollada en Java para la asignatura **Programación de Servicios y Procesos** (Davante DAM Curso 2026-2027).

## Descripción

En un concesionario hay **4 vehículos de exposición** que los clientes pueden probar. El programa simula **9 clientes** (hilos) que quieren probar un vehículo, pero solo **4 pueden hacerlo al mismo tiempo**. El acceso se controla con un **semáforo de 4 permisos**.

## Objetivos

- Aplicar programación multihilo en Java.
- Controlar el acceso a recursos limitados mediante semáforos.
- Garantizar la devolución del recurso y evitar condiciones de carrera.
- Depurar y documentar una solución concurrente.

## Conceptos aplicados

- Hilos mediante `Thread`.
- Semáforo contador (`Semaphore`) con 4 permisos y modo justo (FIFO).
- Recurso compartido (`Stack<Vehiculo>`).
- Sincronización y gestión de interrupciones con `try/finally`.
- Tiempos de prueba aleatorios para simular el uso real.

## Estructura del proyecto

| Archivo | Responsabilidad |
|---|---|
| `src/concesionariohilo/Main.java` | Crea el concesionario y lanza los 9 hilos cliente. |
| `src/concesionariohilo/Concesionario.java` | Contiene los 4 vehículos y el semáforo; entrega y recibe vehículos. |
| `src/concesionariohilo/Cliente.java` | Hilo que simula a un cliente probando un vehículo. |
| `src/concesionariohilo/Vehiculo.java` | Recurso compartido: identificador, marca y modelo. |
| `src/concesionariohilo/EModeloVehiculo.java` | Catálogo de modelos disponibles. |

## Cómo funciona

1. `Concesionario` crea 4 vehículos y un `Semaphore(4, true)`.
2. Cada `Cliente` llama a `obtenerVehiculo()`: `acquire()` toma un permiso y `pop()` retira un vehículo del `Stack`.
3. Si los 4 permisos están ocupados, los demás clientes esperan en cola.
4. Al terminar la prueba, `devolverVehiculo()` devuelve el vehículo al `Stack` y hace `release()`.
5. El bloque `finally` garantiza que el vehículo se devuelva aunque el hilo sea interrumpido.

El semáforo controla **cuántos** clientes entran a la vez; el `Stack` decide **qué vehículo** concreto se entrega.

## Requisitos

- JDK 21 (versión configurada en el proyecto).
- NetBeans (proyecto Ant) o consola.

## Cómo ejecutar

### NetBeans

1. Abrir el proyecto.
2. Ejecutar con **Run (F6)**. Clase principal: `concesionariohilo.Main`.

### Consola

```bash
javac -encoding UTF-8 -d out src/concesionariohilo/*.java
java -cp out concesionariohilo.Main
```

## Salida esperada

```text
Cliente 4 ... probando vehiculo ... 1
Cliente 1 ... probando vehiculo ... 4
Cliente 3 ... probando vehiculo ... 2
Cliente 2 ... probando vehiculo ... 3
Cliente 1 ... termino de probar el vehiculo ... 4
Cliente 5 ... probando vehiculo ... 4
...
```

Cada cliente imprime un mensaje al empezar y otro al terminar. En ningún momento hay más de 4 mensajes `probando` sin su correspondiente `termino`.

## Decisiones de diseño

- **`Semaphore(4, true)`**: 4 permisos y reparto FIFO para evitar que un cliente se quede sin probar nunca.
- **`Stack`**: se mantiene porque sus operaciones son `synchronized` y el semáforo ya limita el acceso concurrente.
- **`try/finally`**: asegura la devolución del vehículo incluso si el hilo se interrumpe.


## Documentación

El informe del trabajo de enfoque se entrega por separado en el Aula Virtual.

## Autor
Radhames Capellan Molina
