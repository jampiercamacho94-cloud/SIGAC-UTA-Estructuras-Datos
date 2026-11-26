package estructuras;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class VectorDinamico<T> implements Iterable<T> {
    private Object[] datos = new Object[4];
    private int cantidad;

    public int size() { return cantidad; }
    public boolean estaVacio() { return cantidad == 0; }

    // O(1) amortizado; O(n) cuando aumenta la capacidad.
    public void agregar(T dato) {
        Objects.requireNonNull(dato, "Dato nulo.");
        if (cantidad == datos.length) {
            Object[] nuevo = new Object[datos.length * 2];
            for (int i = 0; i < cantidad; i++)
                nuevo[i] = datos[i];
            datos = nuevo;
        }
        datos[cantidad++] = dato;
    }

    @SuppressWarnings("unchecked")
    public T obtener(int indice) {
        validar(indice);
        return (T) datos[indice];
    }

    public void cambiar(int indice, T dato) {
        validar(indice);
        datos[indice] = Objects.requireNonNull(dato);
    }

    // O(n): desplaza los elementos posteriores.
    public T eliminar(int indice) {
        T anterior = obtener(indice);
        for (int i = indice; i < cantidad - 1; i++)
            datos[i] = datos[i + 1];
        datos[--cantidad] = null;
        return anterior;
    }

    private void validar(int indice) {
        if (indice < 0 || indice >= cantidad)
            throw new IndexOutOfBoundsException("Indice inexistente.");
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int indice;
            public boolean hasNext() { return indice < cantidad; }
            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                return obtener(indice++);
            }
        };
    }
}