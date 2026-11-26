package estructuras;

import java.util.Iterator;

// LIFO. Apilar y desapilar: O(1).
public class Pila<T> implements Iterable<T> {
    private final ListaEnlazada<T> datos = new ListaEnlazada<>();

    public void apilar(T dato) { datos.agregarPrimero(dato); }
    public T desapilar() { return datos.quitarPrimero(); }
    public T cima() { return datos.primero(); }
    public boolean estaVacia() { return datos.estaVacia(); }
    public int size() { return datos.size(); }

    @Override
    public Iterator<T> iterator() { return datos.iterator(); }
}