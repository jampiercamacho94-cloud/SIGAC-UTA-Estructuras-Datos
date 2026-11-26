package servicios;

import estructuras.Cola;
import estructuras.Pila;
import modelo.OperacionReversible;
import modelo.Solicitud;

public class AtencionLaboratorio {
    private final Cola<Solicitud> pendientes = new Cola<>();
    private final Pila<OperacionReversible> historial = new Pila<>();
    private final GestorEstudiantes estudiantes;
    private final RedLaboratorio laboratorios;
    private int siguienteId = 1;

    public AtencionLaboratorio(GestorEstudiantes estudiantes,
                               RedLaboratorio laboratorios) {
        this.estudiantes = estudiantes;
        this.laboratorios = laboratorios;
    }

    public Solicitud solicitar(int matricula, String equipo,
                               String motivo) {
        estudiantes.exigir(matricula);
        String idEquipo = RedLaboratorio.normalizar(equipo);

        if (!laboratorios.existe(idEquipo))
            throw new IllegalArgumentException("Equipo inexistente.");

        Solicitud solicitud = new Solicitud(
            siguienteId, matricula, idEquipo, motivo);
        pendientes.encolar(solicitud);
        siguienteId++;
        return solicitud;
    }

    public Solicitud atender() { return pendientes.desencolar(); }

    public Iterable<Solicitud> pendientes() { return pendientes; }

    public int cantidadPendientes() { return pendientes.size(); }

    public boolean tienePendientes(int matricula) {
        for (Solicitud solicitud : pendientes)
            if (solicitud.getMatricula() == matricula) return true;
        return false;
    }

    public boolean equipoPendiente(String equipo) {
        String id = RedLaboratorio.normalizar(equipo);
        for (Solicitud solicitud : pendientes)
            if (solicitud.getEquipo().equals(id)) return true;
        return false;
    }

    public void registrar(OperacionReversible operacion) {
        historial.apilar(operacion);
    }

    public String deshacer() {
        OperacionReversible operacion = historial.cima();
        operacion.deshacer();
        historial.desapilar();
        return operacion.toString();
    }

    public Iterable<OperacionReversible> historial() {
        return historial;
    }

    public void invalidarHistorial(int matricula) {
        Pila<OperacionReversible> auxiliar = new Pila<>();

        while (!historial.estaVacia()) {
            OperacionReversible operacion = historial.desapilar();
            if (operacion.getMatricula() != matricula)
                auxiliar.apilar(operacion);
        }

        while (!auxiliar.estaVacia())
            historial.apilar(auxiliar.desapilar());
    }
}