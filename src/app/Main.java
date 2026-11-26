package app;

import java.util.Scanner;
import java.util.NoSuchElementException;
import modelo.Estudiante;
import servicios.CasoIntegrador;
import servicios.SistemaAcademico;
import pruebas.PruebasSIGAC;

public class Main {
    private final Scanner entrada = new Scanner(System.in);
    private SistemaAcademico sistema = CasoIntegrador.cargar();

    public static void main(String[] args) {
        if (args.length > 0 && "--caso".equals(args[0])) {
            CasoIntegrador.demostrar(System.out);
            return;
        }
        if (args.length > 0 && "--pruebas".equals(args[0])) {
            PruebasSIGAC.main(new String[0]);
            return;
        }
        new Main().iniciar();
    }

    private void iniciar() {
        try {
            boolean salir = false;
            while (!salir) {
                principal();
                int opcion = entero("Seleccione una opcion: ");

                switch (opcion) {
                    case 1: estudiantes(); break;
                    case 2: atencion(); break;
                    case 3: arboles(); break;
                    case 4: laboratorios(); break;
                    case 5: social(); break;
                    case 6:
                        CasoIntegrador.demostrar(System.out);
                        pausa();
                        break;
                    case 7:
                        PruebasSIGAC.ejecutar(System.out);
                        pausa();
                        break;
                    case 8:
                        if (texto("Escriba SI para reiniciar: ")
                                .equalsIgnoreCase("SI")) {
                            sistema = CasoIntegrador.cargar();
                            System.out.println("Datos restaurados.");
                        }
                        break;
                    case 0: salir = true; break;
                    default:
                        System.out.println("Opcion fuera del menu.");
                }
            }
        } catch (FinEntrada fin) {
            System.out.println("\nEntrada finalizada.");
        } finally {
            entrada.close();
        }
        System.out.println("Gracias por utilizar SIGAC-UTA.");
    }

    private void principal() {
        System.out.println(
            "\n+==========================================================+");
        System.out.println(
            "|                       SIGAC - UTA                        |");
        System.out.println(
            "|     Gestion Academica y Conectividad - FISEI             |");
        System.out.println(
            "+==========================================================+");
        System.out.println("  Estudiantes: " + sistema.estudiantes().size()
            + " | Solicitudes pendientes: "
            + sistema.atencion().cantidadPendientes());
        System.out.println(
            "------------------------------------------------------------");
        System.out.println("  1. M1 | Gestion de estudiantes");
        System.out.println("  2. M2 | Solicitudes FIFO e historial LIFO");
        System.out.println("  3. M3 | Organizacion academica y ABB");
        System.out.println("  4. M4 | Red de laboratorios: BFS y DFS");
        System.out.println("  5. M5 | Amistades y recomendaciones");
        System.out.println("  6. M6 | Ejecutar caso integrador obligatorio");
        System.out.println("  7. M6 | Ejecutar pruebas automaticas");
        System.out.println("  8.    | Restaurar datos iniciales");
        System.out.println("  0.    | Salir");
        System.out.println(
            "+==========================================================+");
    }

    private void estudiantes() {
        while (true) {
            titulo("M1 - GESTION DE ESTUDIANTES");
            System.out.println("1. Listar vector");
            System.out.println("2. Listar lista enlazada");
            System.out.println("3. Registrar estudiante");
            System.out.println("4. Actualizar estudiante (reversible)");
            System.out.println("5. Eliminar estudiante");
            System.out.println("6. Buscar y comparar vector / ABB");
            System.out.println("0. Volver");

            int opcion = entero("Opcion: ");
            if (opcion == 0) return;

            seguro(() -> {
                switch (opcion) {
                    case 1:
                        tabla(sistema.estudiantes().getVector());
                        break;
                    case 2:
                        tabla(sistema.estudiantes().getLista());
                        break;
                    case 3:
                        sistema.registrarEstudiante(
                            entero("Matricula: "),
                            texto("Nombre: "),
                            texto("Carrera: "));
                        System.out.println("Estudiante registrado.");
                        break;
                    case 4:
                        sistema.actualizarEstudiante(
                            entero("Matricula: "),
                            texto("Nuevo nombre: "),
                            texto("Nueva carrera: "));
                        System.out.println(
                            "Actualizado. Puede deshacer desde M2.");
                        break;
                    case 5:
                        sistema.eliminarEstudiante(
                            entero("Matricula a eliminar: "));
                        System.out.println(
                            "Estudiante y referencias eliminados.");
                        break;
                    case 6:
                        System.out.println(
                            sistema.estudiantes().compararBusquedas(
                                entero("Matricula a buscar: ")));
                        break;
                    default:
                        System.out.println("Opcion fuera del menu.");
                }
            });
        }
    }

    private void atencion() {
        while (true) {
            titulo("M2 - SOLICITUDES FIFO E HISTORIAL LIFO");
            System.out.println("1. Crear solicitud");
            System.out.println("2. Ver solicitudes pendientes");
            System.out.println("3. Atender primera solicitud");
            System.out.println("4. Ver historial: cima primero");
            System.out.println("5. Deshacer ultima edicion");
            System.out.println("0. Volver");

            int opcion = entero("Opcion: ");
            if (opcion == 0) return;

            seguro(() -> {
                switch (opcion) {
                    case 1:
                        System.out.println(sistema.atencion().solicitar(
                            entero("Matricula: "),
                            texto("Equipo: "),
                            texto("Motivo: ")));
                        break;
                    case 2:
                        listar(sistema.atencion().pendientes());
                        break;
                    case 3:
                        System.out.println("Atendida: "
                            + sistema.atencion().atender());
                        break;
                    case 4:
                        listar(sistema.atencion().historial());
                        break;
                    case 5:
                        System.out.println("Deshecho: "
                            + sistema.atencion().deshacer());
                        break;
                    default:
                        System.out.println("Opcion fuera del menu.");
                }
            });
        }
    }

    private void arboles() {
        while (true) {
            titulo("M3 - ARBOL GENERAL Y ABB");
            System.out.println("1. Ver jerarquia academica");
            System.out.println("2. Preorden");
            System.out.println("3. Inorden");
            System.out.println("4. Posorden");
            System.out.println("5. Buscar matricula en ABB");
            System.out.println("6. Insertar estudiante");
            System.out.println("7. Eliminar estudiante");
            System.out.println("0. Volver");

            int opcion = entero("Opcion: ");
            if (opcion == 0) return;

            seguro(() -> {
                switch (opcion) {
                    case 1:
                        System.out.println(
                            sistema.organizacion().mostrar());
                        break;
                    case 2:
                        System.out.println(CasoIntegrador.matriculas(
                            sistema.estudiantes().getABB().preorden()));
                        break;
                    case 3:
                        System.out.println(CasoIntegrador.matriculas(
                            sistema.estudiantes().getABB().inorden()));
                        break;
                    case 4:
                        System.out.println(CasoIntegrador.matriculas(
                            sistema.estudiantes().getABB().posorden()));
                        break;
                    case 5:
                        System.out.println(
                            sistema.estudiantes().exigir(
                                entero("Matricula: ")));
                        break;
                    case 6:
                        sistema.registrarEstudiante(
                            entero("Matricula: "),
                            texto("Nombre: "),
                            texto("Carrera: "));
                        System.out.println("Insertado en el sistema.");
                        break;
                    case 7:
                        sistema.eliminarEstudiante(
                            entero("Matricula: "));
                        System.out.println(
                            "Eliminado. Dos hijos: sucesor inorden.");
                        break;
                    default:
                        System.out.println("Opcion fuera del menu.");
                }
            });
        }
    }

    private void laboratorios() {
        while (true) {
            titulo("M4 - RED DIRIGIDA Y PONDERADA");
            System.out.println("1. Mostrar red");
            System.out.println("2. Agregar equipo");
            System.out.println("3. Conectar equipos");
            System.out.println("4. Eliminar conexion");
            System.out.println("5. BFS");
            System.out.println("6. DFS");
            System.out.println("7. Equipos no alcanzables");
            System.out.println("8. Eliminar equipo y sus conexiones");
            System.out.println("0. Volver");

            int opcion = entero("Opcion: ");
            if (opcion == 0) return;

            seguro(() -> {
                switch (opcion) {
                    case 1:
                        System.out.println(
                            sistema.laboratorio().mostrar());
                        break;
                    case 2:
                        sistema.laboratorio().agregarEquipo(
                            texto("Identificador: "));
                        System.out.println("Equipo agregado.");
                        break;
                    case 3:
                        sistema.laboratorio().conectar(
                            texto("Origen: "),
                            texto("Destino: "),
                            entero("Peso positivo: "));
                        System.out.println("Conexion agregada.");
                        break;
                    case 4:
                        System.out.println(
                            sistema.laboratorio().eliminarConexion(
                                texto("Origen: "), texto("Destino: "))
                            ? "Conexion eliminada."
                            : "La conexion no existe.");
                        break;
                    case 5:
                        System.out.println("BFS: "
                            + sistema.laboratorio().bfs(
                                texto("Origen: ")));
                        break;
                    case 6:
                        System.out.println("DFS: "
                            + sistema.laboratorio().dfs(
                                texto("Origen: ")));
                        break;
                    case 7:
                        System.out.println("No alcanzables: "
                            + sistema.laboratorio().noAlcanzables(
                                texto("Origen: ")));
                        break;
                    case 8:
                        sistema.eliminarEquipo(texto("Equipo: "));
                        System.out.println(
                            "Equipo y conexiones eliminados.");
                        break;
                    default:
                        System.out.println("Opcion fuera del menu.");
                }
            });
        }
    }

    private void social() {
        while (true) {
            titulo("M5 - RED SOCIAL ACADEMICA");
            System.out.println("1. Mostrar amistades");
            System.out.println("2. Registrar amistad");
            System.out.println("3. Eliminar amistad");
            System.out.println("4. Ver amigos directos");
            System.out.println("5. Recomendar colaboradores");
            System.out.println("0. Volver");

            int opcion = entero("Opcion: ");
            if (opcion == 0) return;

            seguro(() -> {
                switch (opcion) {
                    case 1:
                        System.out.println(sistema.social().mostrar());
                        break;
                    case 2:
                        sistema.social().agregarAmistad(
                            entero("Primera matricula: "),
                            entero("Segunda matricula: "));
                        System.out.println("Amistad registrada.");
                        break;
                    case 3:
                        System.out.println(
                            sistema.social().eliminarAmistad(
                                entero("Primera matricula: "),
                                entero("Segunda matricula: "))
                            ? "Amistad eliminada."
                            : "La amistad no existe.");
                        break;
                    case 4:
                        int id = entero("Matricula: ");
                        boolean hay = false;
                        for (int amigo : sistema.social().amigos(id)) {
                            System.out.println(
                                sistema.estudiantes().exigir(amigo));
                            hay = true;
                        }
                        if (!hay) System.out.println("Sin amistades.");
                        break;
                    case 5:
                        System.out.println(
                            "RECOMENDACIONES: mas comunes primero");
                        listar(sistema.social().recomendar(
                            entero("Matricula: ")));
                        break;
                    default:
                        System.out.println("Opcion fuera del menu.");
                }
            });
        }
    }

    private void tabla(Iterable<Estudiante> estudiantes) {
        System.out.printf("%-10s %-24s %s%n",
            "MATRICULA", "NOMBRE", "CARRERA");
        System.out.println(
            "------------------------------------------------------------");
        boolean hay = false;
        for (Estudiante e : estudiantes) {
            hay = true;
            System.out.printf("%-10d %-24s %s%n",
                e.getMatricula(), e.getNombre(), e.getCarrera());
        }
        if (!hay) System.out.println("Sin estudiantes.");
    }

    private void listar(Iterable<?> valores) {
        boolean hay = false;
        for (Object valor : valores) {
            System.out.println("  " + valor);
            hay = true;
        }
        if (!hay) System.out.println("  Sin resultados / estructura vacia.");
    }

    private void seguro(Runnable accion) {
        try {
            accion.run();
        } catch (IllegalArgumentException
                 | IllegalStateException
                 | NoSuchElementException error) {
            System.out.println("[VALIDACION] " + error.getMessage());
        }
    }

    private void titulo(String titulo) {
        System.out.println(
            "\n------------------------------------------------------------");
        System.out.println(titulo);
    }

    private String texto(String mensaje) {
        System.out.print(mensaje);
        if (!entrada.hasNextLine()) throw new FinEntrada();
        return entrada.nextLine().trim();
    }

    private int entero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(texto(mensaje));
            } catch (NumberFormatException error) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    private void pausa() {
        texto("Presione ENTER para volver al menu...");
    }

    private static class FinEntrada extends RuntimeException {
        private static final long serialVersionUID = 1L;
    }
}