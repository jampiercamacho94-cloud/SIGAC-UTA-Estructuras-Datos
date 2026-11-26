package estructuras;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class ListaEnlazada<T> implements Iterable<T> {
    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;
        Nodo(T dato) { this.dato = dato; }
    }

    private Nodo<T> cabeza;
    private Nodo<T> cola;
    private int cantidad;

    public int size() { return cantidad; }
    public boolean estaVacia() { return cabeza == null; }

    // O(1): conserva referencia al ultimo nodo.
    public void agregar(T dato) {
        Nodo<T> nodo = new Nodo<>(Objects.requireNonNull(dato));
        if (cola == null) cabeza = nodo;
        else cola.siguiente = nodo;
        cola = nodo;
        cantidad++;
    }

    public void agregarPrimero(T dato) {
        Nodo<T> nodo = new Nodo<>(Objects.requireNonNull(dato));
        nodo.siguiente = cabeza;
        cabeza = nodo;
        if (cola == null) cola = nodo;
        cantidad++;
    }

    public T primero() {
        if (estaVacia())
            throw new NoSuchElementException("Estructura vacia.");
        return cabeza.dato;
    }

    public T quitarPrimero() {
        T dato = primero();
        cabeza = cabeza.siguiente;
        cantidad--;
        if (cabeza == null) cola = null;
        return dato;
    }

    public boolean contiene(T dato) {
        for (T actual : this)
            if (Objects.equals(actual, dato)) return true;
        return false;
    }

    public boolean eliminar(T dato) {
        Nodo<T> anterior = null;
        Nodo<T> actual = cabeza;

        while (actual != null) {
            if (Objects.equals(actual.dato, dato)) {
                if (anterior == null) cabeza = actual.siguiente;
                else anterior.siguiente = actual.siguiente;

                if (actual == cola) cola = anterior;
                cantidad--;
                return true;
            }
            anterior = actual;
            actual = actual.siguiente;
        }
        return false;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Nodo<T> actual = cabeza;
            public boolean hasNext() { return actual != null; }
            public T next() {
                if (actual == null) throw new NoSuchElementException();
                T dato = actual.dato;
                actual = actual.siguiente;
                return dato;
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder salida = new StringBuilder();
        for (T dato : this) {
            if (salida.length() > 0) salida.append(", ");
            salida.append(dato);
        }
        return salida.length() == 0 ? "(vacio)" : salida.toString();
    }
}