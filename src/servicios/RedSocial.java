package servicios;

import estructuras.GrafoDinamico;
import estructuras.ListaEnlazada;
import estructuras.VectorDinamico;
import modelo.Recomendacion;

public class RedSocial {
    private final GrafoDinamico<Integer> grafo =
        new GrafoDinamico<>(false);
    private final GestorEstudiantes estudiantes;

    public RedSocial(GestorEstudiantes estudiantes) {
        this.estudiantes = estudiantes;
    }

    public void registrar(int matricula) {
        estudiantes.exigir(matricula);
        grafo.agregarVertice(matricula);
    }

    public void eliminar(int matricula) {
        grafo.eliminarVertice(matricula);
    }

    public void agregarAmistad(int a, int b) {
        estudiantes.exigir(a);
        estudiantes.exigir(b);
        grafo.conectar(a, b, 1);
    }

    public boolean eliminarAmistad(int a, int b) {
        return grafo.eliminarArista(a, b);
    }

    public ListaEnlazada<Integer> amigos(int matricula) {
        estudiantes.exigir(matricula);
        return grafo.vecinos(matricula);
    }

    public VectorDinamico<Recomendacion> recomendar(int matricula) {
        estudiantes.exigir(matricula);
        ListaEnlazada<Integer> directos = grafo.vecinos(matricula);
        VectorDinamico<Recomendacion> salida = new VectorDinamico<>();

        for (int amigo : directos) {
            for (int candidato : grafo.vecinos(amigo)) {
                if (candidato == matricula
                        || directos.contiene(candidato))
                    continue;

                Recomendacion encontrada = null;
                for (Recomendacion actual : salida) {
                    if (actual.getEstudiante().getMatricula()
                            == candidato) {
                        encontrada = actual;
                        break;
                    }
                }

                if (encontrada == null)
                    salida.agregar(new Recomendacion(
                        estudiantes.exigir(candidato)));
                else
                    encontrada.incrementar();
            }
        }

        // Seleccion manual: comunes descendente; matricula ascendente.
        for (int i = 0; i < salida.size() - 1; i++) {
            int mejor = i;

            for (int j = i + 1; j < salida.size(); j++) {
                Recomendacion a = salida.obtener(j);
                Recomendacion b = salida.obtener(mejor);

                if (a.getAmigosEnComun() > b.getAmigosEnComun()
                    || (a.getAmigosEnComun() == b.getAmigosEnComun()
                        && a.getEstudiante().getMatricula()
                           < b.getEstudiante().getMatricula()))
                    mejor = j;
            }

            Recomendacion temporal = salida.obtener(i);
            salida.cambiar(i, salida.obtener(mejor));
            salida.cambiar(mejor, temporal);
        }
        return salida;
    }

    public String mostrar() {
        StringBuilder salida = new StringBuilder();

        for (int id : grafo.vertices()) {
            salida.append(estudiantes.exigir(id).getNombre())
                .append(" [").append(id).append("] -> ");

            ListaEnlazada<Integer> amigos = grafo.vecinos(id);
            if (amigos.estaVacia()) salida.append("(sin amistades)");

            boolean primero = true;
            for (int amigo : amigos) {
                if (!primero) salida.append(", ");
                primero = false;
                salida.append(estudiantes.exigir(amigo).getNombre());
            }
            salida.append('\n');
        }

        return salida.length() == 0
            ? "(sin usuarios)\n" : salida.toString();
    }
}