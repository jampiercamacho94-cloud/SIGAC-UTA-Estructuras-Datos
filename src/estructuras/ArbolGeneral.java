package estructuras;

import java.util.Objects;

public class ArbolGeneral<T> {
    public static class Nodo<T> {
        private final T dato;
        private final ListaEnlazada<Nodo<T>> hijos =
            new ListaEnlazada<>();

        private Nodo(T dato) {
            this.dato = Objects.requireNonNull(dato);
        }

        public T getDato() { return dato; }
        public Iterable<Nodo<T>> getHijos() { return hijos; }
    }

    private final Nodo<T> raiz;

    public ArbolGeneral(T dato) { raiz = new Nodo<>(dato); }
    public Nodo<T> getRaiz() { return raiz; }

    public Nodo<T> agregarHijo(Nodo<T> padre, T dato) {
        if (padre == null)
            throw new IllegalArgumentException("Padre nulo.");
        Nodo<T> hijo = new Nodo<>(dato);
        padre.hijos.agregar(hijo);
        return hijo;
    }

    public String mostrar() {
        StringBuilder salida = new StringBuilder();
        mostrar(raiz, 0, salida);
        return salida.toString();
    }

    private void mostrar(Nodo<T> nodo, int nivel,
                         StringBuilder salida) {
        for (int i = 0; i < nivel; i++) salida.append("    ");
        if (nivel > 0) salida.append("- ");
        salida.append(nodo.dato).append('\n');

        for (Nodo<T> hijo : nodo.hijos)
            mostrar(hijo, nivel + 1, salida);
    }
}