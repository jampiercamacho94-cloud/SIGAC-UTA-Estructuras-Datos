package pruebas;

import estructuras.*;
import modelo.*;
import servicios.*;
import java.io.PrintStream;
import java.util.NoSuchElementException;
import java.util.Objects;

public final class PruebasSIGAC {
    private static int correctas;
    private static int fallidas;

    private PruebasSIGAC() { }

    public static void main(String[] args) {
        if (!ejecutar(System.out)) System.exit(1);
    }

    private static void igual(Object esperado, Object actual) {
        if (!Objects.equals(esperado, actual))
            throw new AssertionError(
                "Esperado: " + esperado + "; obtenido: " + actual);
    }

    private static void rechaza(
            Class<? extends RuntimeException> tipo, Runnable accion) {
        try {
            accion.run();
        } catch (RuntimeException error) {
            if (tipo.isInstance(error)) return;
            throw error;
        }
        throw new AssertionError("Se esperaba " + tipo.getSimpleName());
    }

    private static void probar(
            PrintStream salida, String nombre, Runnable prueba) {
        int numero = correctas + fallidas + 1;
        try {
            prueba.run();
            correctas++;
            salida.println("[OK] P" + numero + " | " + nombre);
        } catch (RuntimeException | AssertionError error) {
            fallidas++;
            salida.println("[FALLO] P" + numero + " | "
                + nombre + " | " + error.getMessage());
        }
    }

    public static boolean ejecutar(PrintStream salida) {
        correctas = 0;
        fallidas = 0;
        salida.println("\n========== PRUEBAS SIGAC-UTA ==========");

        probar(salida, "Inorden obligatorio", () -> {
            igual("20, 30, 40, 50, 60, 70, 80",
                CasoIntegrador.matriculas(
                    CasoIntegrador.cargar().estudiantes()
                        .getABB().inorden()));
        });

        probar(salida, "Preorden y posorden", () -> {
            ArbolABB a = CasoIntegrador.cargar().estudiantes().getABB();
            igual("50, 30, 20, 40, 70, 60, 80",
                CasoIntegrador.matriculas(a.preorden()));
            igual("20, 40, 30, 60, 80, 70, 50",
                CasoIntegrador.matriculas(a.posorden()));
        });

        probar(salida, "Eliminar nodo con dos hijos e integrar", () -> {
            SistemaAcademico s = CasoIntegrador.cargar();
            s.eliminarEstudiante(30);
            igual("20, 40, 50, 60, 70, 80",
                CasoIntegrador.matriculas(
                    s.estudiantes().getABB().inorden()));
            igual(6, s.estudiantes().size());
            igual(6, s.estudiantes().getABB().size());
            igual(null, s.estudiantes().buscarSecuencial(30));
            igual(false, CasoIntegrador.matriculas(
                s.estudiantes().getLista()).contains("30"));
            igual(false, s.organizacion().mostrar().contains("30 - Beto"));
            igual("70", s.social().amigos(50).toString());
        });

        probar(salida, "Duplicados", () -> {
            SistemaAcademico s = CasoIntegrador.cargar();
            rechaza(IllegalArgumentException.class,
                () -> s.registrarEstudiante(50, "Otro", "Software"));
            igual(7, s.estudiantes().size());
        });

        probar(salida, "Nulos y datos invalidos", () -> {
            SistemaAcademico s = new SistemaAcademico();
            rechaza(IllegalArgumentException.class,
                () -> s.registrarEstudiante(0, "A", "B"));
            rechaza(IllegalArgumentException.class,
                () -> s.registrarEstudiante(1, null, "B"));
            rechaza(IllegalArgumentException.class,
                () -> s.estudiantes().insertar(null));
            igual(0, s.estudiantes().size());
        });

        probar(salida, "Identificador inexistente", () -> {
            SistemaAcademico s = CasoIntegrador.cargar();
            igual(null, s.estudiantes().buscar(999));
            rechaza(IllegalArgumentException.class,
                () -> s.eliminarEstudiante(999));
            igual(7, s.estudiantes().size());
        });

        probar(salida, "Eliminar hoja, un hijo y raiz", () -> {
            ArbolABB a = CasoIntegrador.cargar().estudiantes().getABB();
            a.eliminar(20);
            a.eliminar(30);
            a.eliminar(50);
            igual("40, 60, 70, 80",
                CasoIntegrador.matriculas(a.inorden()));
            for (int id : new int[]{40, 60, 70, 80}) a.eliminar(id);
            igual(0, a.size());
            igual("(vacio)", CasoIntegrador.matriculas(a.inorden()));
        });

        probar(salida, "Comparacion de busquedas", () -> {
            GestorEstudiantes g = CasoIntegrador.cargar().estudiantes();
            igual(g.buscarSecuencial(80), g.buscar(80));
            igual(3, g.getABB().comparacionesBusqueda(80));
            igual(true, g.compararBusquedas(80)
                .contains("7 comparaciones"));
        });

        probar(salida, "Tres solicitudes FIFO", () -> {
            SistemaAcademico s = CasoIntegrador.cargar();
            for (int id : new int[]{50, 30, 70})
                s.atencion().solicitar(id, "PC1", "Practica");
            for (int id = 1; id <= 3; id++)
                igual(id, s.atencion().atender().getId());
            igual(0, s.atencion().cantidadPendientes());
        });

        probar(salida, "Pila y cola vacias", () -> {
            rechaza(NoSuchElementException.class,
                () -> new Pila<Integer>().desapilar());
            rechaza(NoSuchElementException.class,
                () -> new Cola<Integer>().desencolar());
            rechaza(NoSuchElementException.class,
                () -> new SistemaAcademico().atencion().deshacer());
        });

        probar(salida, "Dos operaciones LIFO", () -> {
            SistemaAcademico s = CasoIntegrador.cargar();
            s.actualizarEstudiante(50, "Ana X", "Otra");
            s.actualizarEstudiante(30, "Beto X", "Otra");
            igual(true, s.atencion().deshacer().contains("30"));
            igual("Beto", s.estudiantes().exigir(30).getNombre());
            igual("Ana X", s.estudiantes().exigir(50).getNombre());
            igual(true, s.atencion().deshacer().contains("50"));
            igual("Ana", s.estudiantes().exigir(50).getNombre());
            igual(false, s.organizacion().mostrar().contains("Otra"));
        });

        probar(salida, "Solicitudes invalidas", () -> {
            SistemaAcademico s = CasoIntegrador.cargar();
            rechaza(IllegalArgumentException.class,
                () -> s.atencion().solicitar(999, "PC1", "X"));
            rechaza(IllegalArgumentException.class,
                () -> s.atencion().solicitar(50, "PC99", "X"));
            rechaza(IllegalArgumentException.class,
                () -> s.atencion().solicitar(50, "PC1", " "));
            igual(0, s.atencion().cantidadPendientes());
        });

        probar(salida, "Borrado con solicitudes pendientes", () -> {
            SistemaAcademico s = CasoIntegrador.cargar();
            s.atencion().solicitar(50, "PC1", "X");
            rechaza(IllegalStateException.class,
                () -> s.eliminarEstudiante(50));
            rechaza(IllegalStateException.class,
                () -> s.eliminarEquipo("PC1"));
            s.atencion().atender();
            s.eliminarEstudiante(50);
            s.eliminarEquipo("PC1");
            igual(null, s.estudiantes().buscar(50));
            igual(false, s.laboratorio().existe("PC1"));
        });

        probar(salida, "Jerarquia sincronizada", () -> {
            SistemaAcademico s = new SistemaAcademico();
            s.registrarEstudiante(1, "Uno", "Software");
            s.registrarEstudiante(2, "Dos", "Electronica");
            igual(true, s.organizacion().mostrar().contains("Electronica"));
            s.actualizarEstudiante(2, "Dos actualizado", "Software");
            igual(false, s.organizacion().mostrar().contains("Electronica"));
            igual("Dos actualizado",
                s.estudiantes().buscarSecuencial(2).getNombre());
        });

        probar(salida, "BFS y DFS", () -> {
            RedLaboratorio r = CasoIntegrador.cargar().laboratorio();
            igual("PC1, SW1, PC3, SRV1, PC2", r.bfs("PC1").toString());
            igual("PC1, SW1, SRV1, PC2, PC3", r.dfs("PC1").toString());
        });

        probar(salida, "PC4 no alcanzable", () -> {
            igual("PC4", CasoIntegrador.cargar().laboratorio()
                .noAlcanzables("PC1").toString());
        });

        probar(salida, "Eliminar conexion", () -> {
            RedLaboratorio r = CasoIntegrador.cargar().laboratorio();
            igual(true, r.eliminarConexion("SW1", "SRV1"));
            igual("PC1, SW1, PC3", r.bfs("PC1").toString());
            igual("SRV1, PC2, PC4",
                r.noAlcanzables("PC1").toString());
            igual(false, r.eliminarConexion("SW1", "SRV1"));
        });

        probar(salida, "Eliminar aristas entrantes", () -> {
            GrafoDinamico<String> g = new GrafoDinamico<>(true);
            for (String id : new String[]{"A", "B", "C"})
                g.agregarVertice(id);
            g.conectar("A", "B", 1);
            g.conectar("C", "B", 2);
            g.conectar("B", "C", 3);
            g.eliminarVertice("B");
            igual(0, g.vecinos("A").size());
            igual(0, g.vecinos("C").size());
            igual("A", g.bfs("A").toString());
        });

        probar(salida, "Validaciones del grafo", () -> {
            GrafoDinamico<String> g = new GrafoDinamico<>(true);
            g.agregarVertice("A");
            g.agregarVertice("B");
            rechaza(IllegalArgumentException.class,
                () -> g.agregarVertice(null));
            rechaza(IllegalArgumentException.class,
                () -> g.agregarVertice("A"));
            rechaza(IllegalArgumentException.class,
                () -> g.conectar("A", "C", 1));
            rechaza(IllegalArgumentException.class,
                () -> g.conectar("A", "B", 0));
            rechaza(IllegalArgumentException.class,
                () -> g.conectar("A", "A", 1));
            g.conectar("A", "B", 1);
            rechaza(IllegalArgumentException.class,
                () -> g.conectar("A", "B", 2));
        });

        probar(salida, "Grafo vacio y vertice aislado", () -> {
            GrafoDinamico<String> g = new GrafoDinamico<>(true);
            rechaza(IllegalArgumentException.class, () -> g.bfs("X"));
            g.agregarVertice("X");
            igual("X", g.bfs("X").toString());
            igual("(vacio)", g.noAlcanzables("X").toString());
            igual("PC2", CasoIntegrador.cargar().laboratorio()
                .bfs("PC2").toString());
        });

        probar(salida, "Diego dos comunes; Elena uno", () -> {
            VectorDinamico<Recomendacion> r =
                CasoIntegrador.cargar().social().recomendar(50);
            igual(2, r.size());
            igual("Diego", r.obtener(0).getEstudiante().getNombre());
            igual(2, r.obtener(0).getAmigosEnComun());
            igual("Elena", r.obtener(1).getEstudiante().getNombre());
            igual(1, r.obtener(1).getAmigosEnComun());
        });

        probar(salida, "Excluir usuario y amigos directos", () -> {
            SistemaAcademico s = CasoIntegrador.cargar();
            s.social().agregarAmistad(50, 20);
            VectorDinamico<Recomendacion> r = s.social().recomendar(50);
            igual(1, r.size());
            igual(40, r.obtener(0).getEstudiante().getMatricula());
            igual(0, s.social().recomendar(80).size());
        });

        probar(salida, "Amistades invalidas y bidireccionales", () -> {
            SistemaAcademico s = CasoIntegrador.cargar();
            rechaza(IllegalArgumentException.class,
                () -> s.social().agregarAmistad(30, 50));
            rechaza(IllegalArgumentException.class,
                () -> s.social().agregarAmistad(50, 50));
            rechaza(IllegalArgumentException.class,
                () -> s.social().agregarAmistad(50, 999));
            igual(true, s.social().eliminarAmistad(50, 30));
            igual(false, s.social().amigos(30).contiene(50));
        });

        probar(salida, "Crecimiento vector y extremos lista", () -> {
            VectorDinamico<Integer> v = new VectorDinamico<>();
            for (int i = 0; i < 100; i++) v.agregar(i);
            igual(99, v.obtener(99));
            v.eliminar(0);
            igual(1, v.obtener(0));
            rechaza(IndexOutOfBoundsException.class,
                () -> v.obtener(999));
            ListaEnlazada<Integer> l = new ListaEnlazada<>();
            l.agregar(1);
            l.agregar(2);
            l.eliminar(2);
            l.eliminar(1);
            l.agregar(3);
            igual(3, l.quitarPrimero());
            igual(true, l.estaVacia());
        });

        probar(salida, "Baja conserva historial ajeno", () -> {
            SistemaAcademico s = CasoIntegrador.cargar();
            s.actualizarEstudiante(50, "A1", "Software");
            s.actualizarEstudiante(30, "B1", "Software");
            s.actualizarEstudiante(70, "C1", "Software");
            s.eliminarEstudiante(30);
            igual(true, s.atencion().deshacer().contains("70"));
            igual(true, s.atencion().deshacer().contains("50"));
            rechaza(NoSuchElementException.class,
                () -> s.atencion().deshacer());
        });

        probar(salida, "ABB degenerado", () -> {
            ArbolABB a = new ArbolABB();
            for (int i = 1; i <= 100; i++)
                a.insertar(new Estudiante(i, "E" + i, "C"));
            igual(100, a.comparacionesBusqueda(100));
            igual(100, a.buscar(100).getMatricula());
            a.eliminar(1);
            igual(99, a.size());
        });

        probar(salida, "Grafo con ciclo termina", () -> {
            GrafoDinamico<Integer> g = new GrafoDinamico<>(true);
            for (int i = 1; i <= 3; i++) g.agregarVertice(i);
            g.conectar(1, 2, 1);
            g.conectar(2, 3, 1);
            g.conectar(3, 1, 1);
            igual("1, 2, 3", g.bfs(1).toString());
            igual("1, 2, 3", g.dfs(1).toString());
        });

        probar(salida, "Edicion invalida es atomica", () -> {
            SistemaAcademico s = CasoIntegrador.cargar();
            rechaza(IllegalArgumentException.class,
                () -> s.actualizarEstudiante(50, "Nuevo", " "));
            igual("Ana", s.estudiantes().exigir(50).getNombre());
            rechaza(NoSuchElementException.class,
                () -> s.atencion().deshacer());
        });

        salida.println("\nRESULTADO: " + correctas
            + " correctas | " + fallidas + " fallidas\n");
        return fallidas == 0;
    }
}