package servicios;

import estructuras.GrafoDinamico;
import estructuras.ListaEnlazada;
import java.util.Locale;

public class RedLaboratorio {
    private final GrafoDinamico<String> grafo =
        new GrafoDinamico<>(true);

    public static String normalizar(String equipo) {
        if (equipo == null || equipo.trim().isEmpty())
            throw new IllegalArgumentException(
                "Identificador de equipo obligatorio.");
        return equipo.trim().toUpperCase(Locale.ROOT);
    }

    public void agregarEquipo(String equipo) {
        grafo.agregarVertice(normalizar(equipo));
    }

    public boolean existe(String equipo) {
        return grafo.contieneVertice(normalizar(equipo));
    }

    public void conectar(String origen, String destino, int peso) {
        grafo.conectar(normalizar(origen), normalizar(destino), peso);
    }

    public boolean eliminarConexion(String origen, String destino) {
        return grafo.eliminarArista(
            normalizar(origen), normalizar(destino));
    }

    public void eliminarEquipo(String equipo) {
        grafo.eliminarVertice(normalizar(equipo));
    }

    public ListaEnlazada<String> bfs(String origen) {
        return grafo.bfs(normalizar(origen));
    }

    public ListaEnlazada<String> dfs(String origen) {
        return grafo.dfs(normalizar(origen));
    }

    public ListaEnlazada<String> noAlcanzables(String origen) {
        return grafo.noAlcanzables(normalizar(origen));
    }

    public String mostrar() { return grafo.mostrar(); }
}