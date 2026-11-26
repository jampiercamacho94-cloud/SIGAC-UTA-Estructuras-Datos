package estructuras;

public class GrafoDinamico<T> {
    private static class Vertice<T> {
        T dato;
        boolean visitado;
        ListaEnlazada<Arista<T>> aristas = new ListaEnlazada<>();
        Vertice(T dato) { this.dato = dato; }
    }

    private static class Arista<T> {
        Vertice<T> destino;
        int peso;

        Arista(Vertice<T> destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    private final ListaEnlazada<Vertice<T>> vertices =
        new ListaEnlazada<>();
    private final boolean dirigido;

    public GrafoDinamico(boolean dirigido) {
        this.dirigido = dirigido;
    }

    private Vertice<T> buscar(T dato) {
        for (Vertice<T> vertice : vertices)
            if (vertice.dato.equals(dato)) return vertice;
        return null;
    }

    private Vertice<T> exigir(T dato) {
        if (dato == null)
            throw new IllegalArgumentException("Identificador nulo.");
        Vertice<T> vertice = buscar(dato);
        if (vertice == null)
            throw new IllegalArgumentException(
                "Vertice inexistente: " + dato);
        return vertice;
    }

    public boolean contieneVertice(T dato) {
        return dato != null && buscar(dato) != null;
    }

    public void agregarVertice(T dato) {
        if (dato == null)
            throw new IllegalArgumentException("Vertice nulo.");
        if (buscar(dato) != null)
            throw new IllegalArgumentException("Vertice duplicado.");
        vertices.agregar(new Vertice<>(dato));
    }

    private Arista<T> arista(Vertice<T> origen,
                             Vertice<T> destino) {
        for (Arista<T> enlace : origen.aristas)
            if (enlace.destino == destino) return enlace;
        return null;
    }

    public boolean hayArista(T origen, T destino) {
        return arista(exigir(origen), exigir(destino)) != null;
    }

    public void conectar(T origen, T destino, int peso) {
        Vertice<T> a = exigir(origen);
        Vertice<T> b = exigir(destino);

        if (a == b)
            throw new IllegalArgumentException(
                "No se permiten conexiones consigo mismo.");
        if (peso <= 0)
            throw new IllegalArgumentException("Peso no positivo.");
        if (arista(a, b) != null)
            throw new IllegalArgumentException("Conexion duplicada.");

        a.aristas.agregar(new Arista<>(b, peso));
        if (!dirigido)
            b.aristas.agregar(new Arista<>(a, peso));
    }

    public boolean eliminarArista(T origen, T destino) {
        Vertice<T> a = exigir(origen);
        Vertice<T> b = exigir(destino);
        Arista<T> existente = arista(a, b);

        if (existente == null) return false;
        a.aristas.eliminar(existente);
        if (!dirigido)
            b.aristas.eliminar(arista(b, a));
        return true;
    }

    // O(V + E): quitar tambien las aristas entrantes.
    public void eliminarVertice(T dato) {
        Vertice<T> eliminado = exigir(dato);
        for (Vertice<T> vertice : vertices) {
            Arista<T> entrante = arista(vertice, eliminado);
            if (entrante != null)
                vertice.aristas.eliminar(entrante);
        }
        vertices.eliminar(eliminado);
    }

    public ListaEnlazada<T> vertices() {
        ListaEnlazada<T> salida = new ListaEnlazada<>();
        for (Vertice<T> vertice : vertices)
            salida.agregar(vertice.dato);
        return salida;
    }

    public ListaEnlazada<T> vecinos(T dato) {
        ListaEnlazada<T> salida = new ListaEnlazada<>();
        for (Arista<T> enlace : exigir(dato).aristas)
            salida.agregar(enlace.destino.dato);
        return salida;
    }

    private void reiniciarMarcas() {
        for (Vertice<T> vertice : vertices)
            vertice.visitado = false;
    }

    // O(V + E), utilizando referencias directas y cola manual.
    public ListaEnlazada<T> bfs(T origen) {
        Vertice<T> inicio = exigir(origen);
        reiniciarMarcas();

        ListaEnlazada<T> salida = new ListaEnlazada<>();
        Cola<Vertice<T>> cola = new Cola<>();
        inicio.visitado = true;
        cola.encolar(inicio);

        while (!cola.estaVacia()) {
            Vertice<T> actual = cola.desencolar();
            salida.agregar(actual.dato);

            for (Arista<T> enlace : actual.aristas) {
                if (!enlace.destino.visitado) {
                    enlace.destino.visitado = true;
                    cola.encolar(enlace.destino);
                }
            }
        }
        return salida;
    }

    public ListaEnlazada<T> dfs(T origen) {
        Vertice<T> inicio = exigir(origen);
        reiniciarMarcas();
        ListaEnlazada<T> salida = new ListaEnlazada<>();
        dfs(inicio, salida);
        return salida;
    }

    private void dfs(Vertice<T> actual,
                     ListaEnlazada<T> salida) {
        actual.visitado = true;
        salida.agregar(actual.dato);

        for (Arista<T> enlace : actual.aristas)
            if (!enlace.destino.visitado)
                dfs(enlace.destino, salida);
    }

    public ListaEnlazada<T> noAlcanzables(T origen) {
        bfs(origen);
        ListaEnlazada<T> salida = new ListaEnlazada<>();
        for (Vertice<T> vertice : vertices)
            if (!vertice.visitado) salida.agregar(vertice.dato);
        return salida;
    }

    public String mostrar() {
        StringBuilder salida = new StringBuilder();

        for (Vertice<T> vertice : vertices) {
            salida.append(vertice.dato).append(" -> ");
            if (vertice.aristas.estaVacia())
                salida.append("(sin conexiones salientes)");

            boolean primero = true;
            for (Arista<T> enlace : vertice.aristas) {
                if (!primero) salida.append(" | ");
                primero = false;
                salida.append(enlace.destino.dato)
                    .append(" [peso=").append(enlace.peso).append(']');
            }
            salida.append('\n');
        }
        return salida.length() == 0
            ? "(grafo vacio)\n" : salida.toString();
    }
}