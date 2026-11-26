package servicios;

import estructuras.ArbolABB;
import estructuras.ListaEnlazada;
import estructuras.VectorDinamico;
import modelo.Estudiante;

public class GestorEstudiantes {
    private final VectorDinamico<Estudiante> vector =
        new VectorDinamico<>();
    private final ListaEnlazada<Estudiante> lista =
        new ListaEnlazada<>();
    private final ArbolABB abb = new ArbolABB();

    public void insertar(Estudiante estudiante) {
        if (estudiante == null)
            throw new IllegalArgumentException("Estudiante nulo.");
        if (buscar(estudiante.getMatricula()) != null)
            throw new IllegalArgumentException("Matricula duplicada.");

        abb.insertar(estudiante);
        vector.agregar(estudiante);
        lista.agregar(estudiante);
    }

    public Estudiante buscar(int matricula) {
        return abb.buscar(matricula);
    }

    public Estudiante exigir(int matricula) {
        Estudiante estudiante = buscar(matricula);
        if (estudiante == null)
            throw new IllegalArgumentException(
                "Matricula inexistente: " + matricula);
        return estudiante;
    }

    public Estudiante buscarSecuencial(int matricula) {
        for (Estudiante estudiante : vector)
            if (estudiante.getMatricula() == matricula)
                return estudiante;
        return null;
    }

    public void eliminar(int matricula) {
        Estudiante estudiante = exigir(matricula);
        for (int i = 0; i < vector.size(); i++) {
            if (vector.obtener(i).getMatricula() == matricula) {
                vector.eliminar(i);
                break;
            }
        }
        lista.eliminar(estudiante);
        abb.eliminar(matricula);
    }

    public Iterable<Estudiante> getVector() { return vector; }
    public Iterable<Estudiante> getLista() { return lista; }
    public ArbolABB getABB() { return abb; }
    public int size() { return vector.size(); }

    public String compararBusquedas(int matricula) {
        int comparaciones = 0;
        for (Estudiante estudiante : vector) {
            comparaciones++;
            if (estudiante.getMatricula() == matricula) break;
        }

        Estudiante encontrado = buscar(matricula);
        return "Resultado: "
            + (encontrado == null ? "No encontrado" : encontrado)
            + "\nVector secuencial: " + comparaciones
            + " comparaciones."
            + "\nABB: " + abb.comparacionesBusqueda(matricula)
            + " comparaciones."
            + "\nSecuencial O(n). ABB O(h), peor caso O(n).";
    }
}