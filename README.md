# Manejo de Múltiples Eventos Independientes (Ejercicio 18)

Este proyecto demuestra cómo gestionar y diferenciar las acciones de múltiples controles interactivos dentro de una misma interfaz, asignando comportamientos únicos a cada componente.

## 🚀 Funcionalidades
* **Múltiples Puntos de Interacción:** Presenta una interfaz con tres botones distintos, ofreciendo al usuario diversas opciones de acción.
* **Manejadores de Eventos Aislados:** Cada botón cuenta con su propio controlador de eventos, asegurando que las acciones se ejecuten de manera independiente según el origen del clic.
* **Salida por Consola:** Registra la actividad del usuario enviando mensajes específicos a la consola del sistema para cada botón pulsado, ideal para depuración de flujos lógicos.
* **Layouts Anidados:** Reutiliza la composición estructural anidando un contenedor horizontal (`HBox`) dentro de uno vertical (`VBox`).

## 🛠️ Estructura técnica
El código destaca por la asignación directa de comportamientos:
* **Asignación Múltiple de Lambdas:** Utiliza tres expresiones lambda separadas (`e -> System.out.println(...)`) vinculadas al método `setOnAction` de cada instancia de `Button`.
* **Independencia de Nodos:** Demuestra que, aunque los botones compartan los mismos contenedores padres (`HBox` y `VBox`), su capa lógica y de eventos permanece completamente encapsulada.
* **Composición del Grafo de Escena:** Construye la jerarquía pasando los hijos directamente en el constructor de los contenedores (`new HBox(button1, button2)`).