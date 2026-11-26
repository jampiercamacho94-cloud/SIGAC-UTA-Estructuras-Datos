package servicios;

import estructuras.ListaEnlazada;
import modelo.Estudiante;
import modelo.Recomendacion;
import java.io.PrintStream;

public final class CasoIntegrador {
    private CasoIntegrador() { }

    public static SistemaAcademico cargar() {
        SistemaAcademico sistema = new SistemaAcademico();

        int[] matriculas = {50, 30, 70, 20, 40, 60, 80};
        String[] nombres = {
            "Ana", "Beto", "Carla", "Diego",
            "Elena", "Fabian", "Gabriela"
        };

        for (int i = 0; i < matriculas.length; i++)
            sistema.registrarEstudiante(
                matriculas[i], nombres[i], "Ingenieria en Software");

        String[] equipos = {
            "PC1", "SW1", "SRV1", "PC2", "PC3", "PC4"
        };

        for (String equipo : equipos)
            sistema.laboratorio().agregarEquipo(equipo);

        sistema.laboratorio().conectar("PC1", "SW1", 1);
        sistema.laboratorio().conectar("SW1", "SRV1", 2);
        sistema.laboratorio().conectar("SRV1", "PC2", 3);
        sistema.laboratorio().conectar("PC1", "PC3", 4);

        sistema.social().agregarAmistad(50, 30);
        sistema.social().agregarAmistad(50, 70);
        sistema.social().agregarAmistad(30, 20);
        sistema.social().agregarAmistad(70, 20);
        sistema.social().agregarAmistad(70, 40);

        return sistema;
    }

    public static String matriculas(Iterable<Estudiante> estudiantes) {
        ListaEnlazada<Integer> ids = new ListaEnlazada<>();
        for (Estudiante estudiante : estudiantes)
            ids.agregar(estudiante.getMatricula());
        return ids.toString();
    }

    public static void demostrar(PrintStream salida) {
        SistemaAcademico s = cargar();

        salida.println("\n========== CASO INTEGRADOR ==========");

        salida.println("\n1. RECORRIDOS DEL ABB");
        salida.println("Inorden: "
            + matriculas(s.estudiantes().getABB().inorden()));
        salida.println("Preorden: "
            + matriculas(s.estudiantes().getABB().preorden()));
        salida.println("Posorden: "
            + matriculas(s.estudiantes().getABB().posorden()));

        salida.println("\n2. ORGANIZACION ACADEMICA");
        salida.println(s.organizacion().mostrar());

        salida.println("3. BUSQUEDA DE MATRICULA 80");
        salida.println(s.estudiantes().compararBusquedas(80));

        salida.println("\n4. RECOMENDACIONES INICIALES PARA ANA");
        for (Recomendacion r : s.social().recomendar(50))
            salida.println(r);

        salida.println("\n5. TRES SOLICITUDES FIFO");
        s.atencion().solicitar(50, "PC1", "Practica de estructuras");
        s.atencion().solicitar(30, "PC2", "Consulta academica");
        s.atencion().solicitar(70, "PC3", "Trabajo de laboratorio");

        for (int i = 0; i < 3; i++)
            salida.println("Atendida: " + s.atencion().atender());

        salida.println("\n6. DOS OPERACIONES LIFO");
        s.actualizarEstudiante(
            50, "Ana temporal", "Ingenieria en Software");
        s.actualizarEstudiante(
            30, "Beto temporal", "Ingenieria en Software");

        salida.println("Deshacer 1: " + s.atencion().deshacer());
        salida.println("Deshacer 2: " + s.atencion().deshacer());
        salida.println("Nombres recuperados: "
            + s.estudiantes().exigir(50).getNombre() + ", "
            + s.estudiantes().exigir(30).getNombre());

        salida.println("\n7. RED DIRIGIDA Y PONDERADA");
        salida.println(s.laboratorio().mostrar());
        salida.println("BFS desde PC1: " + s.laboratorio().bfs("PC1"));
        salida.println("DFS desde PC1: " + s.laboratorio().dfs("PC1"));
        salida.println("No alcanzables: "
            + s.laboratorio().noAlcanzables("PC1"));

        salida.println("\n8. ELIMINAR SW1 -> SRV1");
        s.laboratorio().eliminarConexion("SW1", "SRV1");
        salida.println("BFS actualizado: "
            + s.laboratorio().bfs("PC1"));
        salida.println("No alcanzables: "
            + s.laboratorio().noAlcanzables("PC1"));

        salida.println("\n9. ELIMINAR MATRICULA 30");
        salida.println("Dos hijos: sucesor inorden = 40.");
        s.eliminarEstudiante(30);
        salida.println("Inorden: "
            + matriculas(s.estudiantes().getABB().inorden()));
        salida.println("Vector: "
            + matriculas(s.estudiantes().getVector()));
        salida.println("Lista: "
            + matriculas(s.estudiantes().getLista()));

        salida.println("Amigos actuales de Ana: "
            + s.social().amigos(50));
        salida.println("Recomendaciones actualizadas:");
        for (Recomendacion r : s.social().recomendar(50))
            salida.println(r);

        salida.println("\n========== CASO COMPLETADO ==========\n");
    }
}