# Matriz de pruebas — SIGAC-UTA

Las pruebas se implementaron en `src/pruebas/PruebasSIGAC.java`.

Resultado de la ejecución: **28 correctas y 0 fallidas**.

| ID  | Tipo    | Caso y resultado esperado                                              | Estado   |
| --- | ------- | ---------------------------------------------------------------------- | -------- |
| P1  | Normal  | Inorden inicial: 20,30,40,50,60,70,80                                  | Correcto |
| P2  | Normal  | Preorden y posorden correspondientes al orden de inserción             | Correcto |
| P3  | Normal  | Eliminar 30 conservando el ABB y actualizando los módulos              | Correcto |
| P4  | Errónea | Rechazar matrícula duplicada sin modificar los registros               | Correcto |
| P5  | Errónea | Rechazar nulos y matrícula no positiva                                 | Correcto |
| P6  | Errónea | Controlar búsqueda y eliminación de matrícula inexistente              | Correcto |
| P7  | Extrema | Eliminar hoja, nodo con un hijo, raíz y vaciar el ABB                  | Correcto |
| P8  | Normal  | Buscar 80: 7 comparaciones secuenciales y 3 en el ABB inicial          | Correcto |
| P9  | Normal  | Atender tres solicitudes en orden FIFO: 1,2,3                          | Correcto |
| P10 | Extrema | Controlar extracciones de pila, cola e historial vacíos                | Correcto |
| P11 | Normal  | Editar 50 y 30; deshacer primero 30 y después 50                       | Correcto |
| P12 | Errónea | Rechazar solicitudes con referencias inexistentes o motivo vacío       | Correcto |
| P13 | Errónea | Bloquear eliminación de estudiante o equipo con solicitudes pendientes | Correcto |
| P14 | Normal  | Reflejar cambios de nombre y carrera en la jerarquía                   | Correcto |
| P15 | Normal  | Obtener los recorridos BFS y DFS esperados desde PC1                   | Correcto |
| P16 | Normal  | Identificar PC4 como único equipo inicialmente no alcanzable           | Correcto |
| P17 | Normal  | Eliminar SW1→SRV1 y obtener SRV1,PC2,PC4 como no alcanzables           | Correcto |
| P18 | Normal  | Eliminar un vértice retirando todas sus aristas entrantes              | Correcto |
| P19 | Errónea | Rechazar vértices y aristas duplicadas, nulos, lazos y pesos inválidos | Correcto |
| P20 | Extrema | Controlar grafo vacío, vértice aislado y dirección de conexiones       | Correcto |
| P21 | Normal  | Recomendar Diego con 2 amigos en común y Elena con 1                   | Correcto |
| P22 | Normal  | Excluir al usuario y sus amigos directos de las recomendaciones        | Correcto |
| P23 | Errónea | Rechazar amistades inválidas y comprobar eliminación bidireccional     | Correcto |
| P24 | Extrema | Ampliar el vector a 100 elementos y reutilizar una lista vaciada       | Correcto |
| P25 | Normal  | Eliminar solo el historial del estudiante dado de baja                 | Correcto |
| P26 | Extrema | ABB degenerado: buscar 100 requiere 100 comparaciones                  | Correcto |
| P27 | Extrema | BFS y DFS terminan sin repetir vértices en un ciclo                    | Correcto |
| P28 | Errónea | Una edición inválida no modifica parcialmente al estudiante            | Correcto |

## Resultados reproducibles

Orden de inserción de matrículas:

`50, 30, 70, 20, 40, 60, 80`

| Operación                             | Resultado esperado y obtenido |
| ------------------------------------- | ----------------------------- |
| Inorden inicial                       | 20,30,40,50,60,70,80          |
| Preorden inicial                      | 50,30,20,40,70,60,80          |
| Posorden inicial                      | 20,40,30,60,80,70,50          |
| Inorden después de eliminar 30        | 20,40,50,60,70,80             |
| BFS desde PC1                         | PC1,SW1,PC3,SRV1,PC2          |
| DFS desde PC1                         | PC1,SW1,SRV1,PC2,PC3          |
| No alcanzables inicialmente           | PC4                           |
| No alcanzables tras eliminar SW1→SRV1 | SRV1,PC2,PC4                  |
| Recomendaciones iniciales para Ana    | Diego: 2; Elena: 1            |

## Evidencias

Las capturas de interacción se encuentran en `capturas/`.

Incluyen el menú, estudiantes, comparación de búsquedas,
jerarquía, ABB, recomendaciones, BFS, DFS, conectividad,
solicitudes FIFO, operaciones LIFO, eliminación de matrícula
30 y ejecución de las pruebas.

Los resultados completos también están registrados en:

- `salida-caso.txt`
- `salida-pruebas.txt`

## Repetir las pruebas

Después de compilar el proyecto:

`java -cp out pruebas.PruebasSIGAC`

También pueden ejecutarse mediante la opción 7 del menú.
