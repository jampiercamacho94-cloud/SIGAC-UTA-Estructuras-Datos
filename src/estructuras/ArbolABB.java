package estructuras;

import modelo.Estudiante;

public class ArbolABB {
    private static class Nodo {
        Estudiante dato;
        Nodo izquierdo;
        Nodo derecho;
        Nodo(Estudiante dato) { this.dato = dato; }
    }

    private Nodo raiz;
    private int cantidad;

    public int size() { return cantidad; }

    // O(h); peor caso O(n), porque no hay balanceo.
    public void insertar(Estudiante estudiante) {
        if (estudiante == null)
            throw new IllegalArgumentException("Estudiante nulo.");
        if (buscar(estudiante.getMatricula()) != null)
            throw new IllegalArgumentException("Matricula duplicada.");
        raiz = insertar(raiz, estudiante);
        cantidad++;
    }

    private Nodo insertar(Nodo nodo, Estudiante dato) {
        if (nodo == null) return new Nodo(dato);

        if (dato.getMatricula() < nodo.dato.getMatricula())
            nodo.izquierdo = insertar(nodo.izquierdo, dato);
        else
            nodo.derecho = insertar(nodo.derecho, dato);

        return nodo;
    }

    public Estudiante buscar(int matricula) {
        Nodo actual = raiz;
        while (actual != null) {
            int clave = actual.dato.getMatricula();
            if (matricula == clave) return actual.dato;
            actual = matricula < clave
                ? actual.izquierdo : actual.derecho;
        }
        return null;
    }

    public int comparacionesBusqueda(int matricula) {
        int comparaciones = 0;
        Nodo actual = raiz;
        while (actual != null) {
            comparaciones++;
            if (matricula == actual.dato.getMatricula()) break;
            actual = matricula < actual.dato.getMatricula()
                ? actual.izquierdo : actual.derecho;
        }
        return comparaciones;
    }

    public boolean eliminar(int matricula) {
        if (buscar(matricula) == null) return false;
        raiz = eliminar(raiz, matricula);
        cantidad--;
        return true;
    }

    private Nodo eliminar(Nodo nodo, int matricula) {
        if (nodo == null) return null;

        if (matricula < nodo.dato.getMatricula()) {
            nodo.izquierdo = eliminar(nodo.izquierdo, matricula);
        } else if (matricula > nodo.dato.getMatricula()) {
            nodo.derecho = eliminar(nodo.derecho, matricula);
        } else {
            if (nodo.izquierdo == null) return nodo.derecho;
            if (nodo.derecho == null) return nodo.izquierdo;

            // Dos hijos: usar el sucesor inorden.
            Nodo sucesor = nodo.derecho;
            while (sucesor.izquierdo != null)
                sucesor = sucesor.izquierdo;

            nodo.dato = sucesor.dato;
            nodo.derecho = eliminar(
                nodo.derecho, sucesor.dato.getMatricula());
        }
        return nodo;
    }

    public ListaEnlazada<Estudiante> inorden() {
        return recorrido(0);
    }

    public ListaEnlazada<Estudiante> preorden() {
        return recorrido(1);
    }

    public ListaEnlazada<Estudiante> posorden() {
        return recorrido(2);
    }

    private ListaEnlazada<Estudiante> recorrido(int orden) {
        ListaEnlazada<Estudiante> salida = new ListaEnlazada<>();
        recorrer(raiz, orden, salida);
        return salida;
    }

    // Cada recorrido visita n nodos: O(n).
    private void recorrer(Nodo nodo, int orden,
                          ListaEnlazada<Estudiante> salida) {
        if (nodo == null) return;
        if (orden == 1) salida.agregar(nodo.dato);
        recorrer(nodo.izquierdo, orden, salida);
        if (orden == 0) salida.agregar(nodo.dato);
        recorrer(nodo.derecho, orden, salida);
        if (orden == 2) salida.agregar(nodo.dato);
    }
}