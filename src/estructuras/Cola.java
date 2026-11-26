package estructuras;

import java.util.Iterator;

// FIFO. Encolar y desencolar: O(1).
public class Cola<T> implements Iterable<T> {
    private final ListaEnlazada<T> datos = new ListaEnlazada<>();

    public void encolar(T dato) { datos.agregar(dato); }
    public T desencolar() { return datos.quitarPrimero(); }
    public T frente() { return datos.primero(); }
    public boolean estaVacia() { return datos.estaVacia(); }
    public int size() { return datos.size(); }

    @Override
    public Iterator<T> iterator() { return datos.iterator(); }
}