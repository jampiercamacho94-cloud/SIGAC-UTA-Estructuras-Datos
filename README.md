# SIGAC-UTA — Estructuras de Datos

Sistema Inteligente de Gestión Académica y Conectividad,
desarrollado para el examen práctico integrador de
Estructura de Datos de la Universidad Técnica de Ambato.

**Estudiante:** Camacho Monta Josue Jampier.  
**Facultad:** Ingeniería en Sistemas, Electrónica e Industrial.  
**Carrera:** Ingeniería en Software.  
**Lenguaje:** Java.  
**Modalidad de desarrollo:** Individual.

## Objetivo

Aplicar estructuras de datos implementadas manualmente
para integrar la gestión de estudiantes, solicitudes,
organización académica, conectividad entre equipos
y recomendaciones de colaboradores.

## Módulos implementados

| Módulo | Funcionalidad                                                                                     | Estructuras                  |
| ------ | ------------------------------------------------------------------------------------------------- | ---------------------------- |
| M1     | Registrar, consultar, actualizar y eliminar estudiantes; rechazar duplicados y comparar búsquedas | Vector, lista enlazada y ABB |
| M2     | Atender solicitudes y deshacer ediciones                                                          | Cola FIFO y pila LIFO        |
| M3     | Representar la organización académica y operar sobre el índice de estudiantes                     | Árbol general y ABB          |
| M4     | Administrar equipos, conexiones ponderadas y conectividad                                         | Grafo dirigido, BFS y DFS    |
| M5     | Registrar amistades y recomendar contactos de segundo grado                                       | Grafo no dirigido            |
| M6     | Integrar los módulos y ejecutar validaciones y pruebas                                            | Menú Java y servicios        |

Las estructuras centrales son manuales. No se utilizan
TreeMap, TreeSet ni bibliotecas de grafos para sustituirlas.

## Organización del proyecto

| Carpeta           | Contenido                                                                         |
| ----------------- | --------------------------------------------------------------------------------- |
| `src/modelo`      | Estudiante, Solicitud, OperacionReversible y Recomendacion                        |
| `src/estructuras` | VectorDinamico, ListaEnlazada, Pila, Cola, ArbolGeneral, ArbolABB y GrafoDinamico |
| `src/servicios`   | Reglas de negocio e integración                                                   |
| `src/app`         | Main y menús de interacción                                                       |
| `src/pruebas`     | PruebasSIGAC                                                                      |
| `docs`            | Matriz de pruebas, contribuciones y resultados                                    |
| `docs/capturas`   | Evidencias de ejecución                                                           |

Los servicios principales son GestorEstudiantes,
AtencionLaboratorio, OrganizacionAcademica,
RedLaboratorio, RedSocial, SistemaAcademico
y CasoIntegrador.

## Requisitos

- JDK con `java` y `javac` disponibles.
- Terminal o IDE compatible con Java.
- No requiere Maven, Gradle ni bibliotecas externas.

## Compilación y ejecución

Desde PowerShell, en la raíz del repositorio:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
$fuentes = Get-ChildItem .\src -Recurse -Filter *.java | Select-Object -ExpandProperty FullName
javac -encoding UTF-8 -d out $fuentes
java -cp out app.Main
```

En un IDE, configurar `src` como carpeta de código fuente
y ejecutar la clase `app.Main`.

La carpeta `out` contiene archivos compilados y está
excluida del repositorio mediante `.gitignore`.

## Menú principal

| Opción | Función                           |
| ------ | --------------------------------- |
| 1      | Gestión de estudiantes            |
| 2      | Solicitudes FIFO e historial LIFO |
| 3      | Organización académica y ABB      |
| 4      | Red de laboratorios               |
| 5      | Amistades y recomendaciones       |
| 6      | Caso integrador obligatorio       |
| 7      | Pruebas automáticas               |
| 8      | Restaurar datos iniciales         |
| 0      | Salir                             |

Dentro de cada submenú, la opción 0 regresa al principal.

Las opciones 6 y 7 utilizan instancias independientes
para conservar los datos del trabajo interactivo.

## Integración y validaciones

Vector, lista y ABB almacenan referencias a los mismos
objetos Estudiante. La red social utiliza sus matrículas.
La jerarquía académica se sincroniza tras las modificaciones.

Se validan matrículas duplicadas y no positivas, datos
obligatorios vacíos o nulos, identificadores inexistentes,
estructuras vacías, conexiones duplicadas, pesos
no positivos y autoamistades.

Un estudiante o equipo con solicitudes pendientes no
puede eliminarse hasta atenderlas.

Eliminar un estudiante actualiza vector, lista, ABB,
jerarquía, amistades e historial asociado.

Las ediciones del nombre y la carrera son reversibles.
Las otras operaciones no se registran como reversibles.

Los datos permanecen en memoria durante la ejecución.
Al cerrar y volver a ejecutar el programa se cargan
los datos iniciales.

## Caso integrador obligatorio

### Estudiantes y ABB

Orden de inserción:

`50, 30, 70, 20, 40, 60, 80`

| Matrícula | Nombre   |
| --------- | -------- |
| 50        | Ana      |
| 30        | Beto     |
| 70        | Carla    |
| 20        | Diego    |
| 40        | Elena    |
| 60        | Fabian   |
| 80        | Gabriela |

La asociación entre nombres y matrículas y los nombres
adicionales son decisiones del prototipo.

Todos pertenecen inicialmente a Ingeniería en Software.

| Operación         | Resultado                        |
| ----------------- | -------------------------------- |
| Inorden           | 20,30,40,50,60,70,80             |
| Preorden          | 50,30,20,40,70,60,80             |
| Posorden          | 20,40,30,60,80,70,50             |
| Eliminar 30       | Se utiliza el sucesor inorden 40 |
| Inorden posterior | 20,40,50,60,70,80                |

El ABB no se balancea automáticamente. Para eliminar
un nodo con dos hijos se utiliza el menor elemento
de su subárbol derecho.

Buscar 80 en el estado inicial requiere 7 comparaciones
secuenciales y 3 en el ABB.

### Organización académica

El árbol general representa:

Universidad → Facultad → Carrera → Estudiantes.

La jerarquía se actualiza después de registrar,
editar o eliminar estudiantes.

### Cola FIFO y pila LIFO

Se registran solicitudes para 50, 30 y 70.
Se atienden en el mismo orden de llegada.

Para demostrar LIFO, se edita primero 50 y después 30.
Al deshacer, se restaura primero 30 y luego 50.

La extracción de una estructura vacía genera una
validación controlada en el menú.

### Red de laboratorios

El grafo es dirigido y ponderado.

Orden de inserción de equipos:

`PC1, SW1, SRV1, PC2, PC3, PC4`

Conexiones en orden de inserción:

| Origen | Destino | Peso |
| ------ | ------- | ---- |
| PC1    | SW1     | 1    |
| SW1    | SRV1    | 2    |
| SRV1   | PC2     | 3    |
| PC1    | PC3     | 4    |

Los vecinos se recorren en orden de inserción.
Los pesos son costos positivos elegidos para el prototipo.

BFS y DFS analizan conectividad; no calculan rutas
de costo mínimo.

| Operación                   | Resultado            |
| --------------------------- | -------------------- |
| BFS desde PC1               | PC1,SW1,PC3,SRV1,PC2 |
| DFS desde PC1               | PC1,SW1,SRV1,PC2,PC3 |
| No alcanzables inicialmente | PC4                  |
| BFS tras borrar SW1→SRV1    | PC1,SW1,PC3          |
| No alcanzables posteriores  | SRV1,PC2,PC4         |

La condición de no alcanzable depende del origen
y de la dirección de las conexiones.

Eliminar un equipo retira sus conexiones entrantes
y salientes.

### Red social y recomendaciones

Las amistades son bidireccionales:

- Ana con Beto y Carla.
- Beto con Diego.
- Carla con Diego y Elena.

Para Ana se recomiendan:

1. Diego: 2 amigos en común, Beto y Carla.
2. Elena: 1 amiga en común, Carla.

Se excluyen el propio usuario y sus amigos directos.
El orden es descendente por amigos en común.
Los empates se resuelven por matrícula ascendente.

Estas recomendaciones corresponden al estado anterior
a eliminar a Beto, matrícula 30. Después de esa baja,
Diego y Elena tienen un amigo en común cada uno con Ana.

## Complejidad temporal

| Operación individual               | Complejidad                     |
| ---------------------------------- | ------------------------------- |
| Acceder por índice al vector       | O(1)                            |
| Agregar al vector                  | O(1) amortizado; O(n) al crecer |
| Búsqueda secuencial                | O(n)                            |
| Eliminar del vector                | O(n)                            |
| Agregar al final de la lista       | O(1)                            |
| Apilar y desapilar                 | O(1)                            |
| Encolar y desencolar               | O(1)                            |
| Buscar, insertar o eliminar en ABB | O(h)                            |
| Recorrer el ABB                    | O(n)                            |
| BFS y DFS                          | O(V + E)                        |
| Eliminar un vértice del grafo      | O(V + E)                        |

h es la altura del ABB. En un árbol aproximadamente
equilibrado es O(log n); en el peor caso es O(n).

Los costos anteriores corresponden a las estructuras.
Las operaciones integradas también actualizan otros
módulos. Reconstruir la jerarquía cuesta O(n·c),
donde c es la cantidad de carreras.

## Pruebas

Se ejecutaron 28 pruebas automáticas:

**28 correctas y 0 fallidas.**

Incluyen casos normales, extremos y erróneos:
duplicados, nulos, estructuras vacías, eliminaciones
del ABB, FIFO, LIFO, grafos con ciclos, conectividad,
recomendaciones y sincronización entre módulos.

Para repetirlas:

```powershell
java -cp out pruebas.PruebasSIGAC
```

Para ejecutar el caso completo:

```powershell
java -cp out app.Main --caso
```

## Documentación y evidencias

- [Matriz de pruebas](docs/matriz-pruebas.md)
- [Contribuciones](docs/contribuciones.md)
- [Capturas de ejecución](docs/capturas/)
- [Salida del caso integrador](docs/salida-caso.txt)
- [Salida de las pruebas](docs/salida-pruebas.txt)

## Repositorio

https://github.com/jampiercamacho94-cloud/SIGAC-UTA-Estructuras-Datos
