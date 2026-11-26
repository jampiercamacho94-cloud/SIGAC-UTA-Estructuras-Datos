package servicios;

import modelo.Estudiante;
import modelo.OperacionReversible;

public class SistemaAcademico {
    private final GestorEstudiantes estudiantes =
        new GestorEstudiantes();
    private final OrganizacionAcademica organizacion =
        new OrganizacionAcademica();
    private final RedLaboratorio laboratorio = new RedLaboratorio();
    private final RedSocial social = new RedSocial(estudiantes);
    private final AtencionLaboratorio atencion =
        new AtencionLaboratorio(estudiantes, laboratorio);

    public SistemaAcademico() { sincronizar(); }

    private void sincronizar() {
        organizacion.sincronizar(estudiantes.getVector());
    }

    public GestorEstudiantes estudiantes() { return estudiantes; }
    public OrganizacionAcademica organizacion() { return organizacion; }
    public RedLaboratorio laboratorio() { return laboratorio; }
    public RedSocial social() { return social; }
    public AtencionLaboratorio atencion() { return atencion; }

    public void registrarEstudiante(int matricula, String nombre,
                                    String carrera) {
        estudiantes.insertar(new Estudiante(matricula, nombre, carrera));
        social.registrar(matricula);
        sincronizar();
    }

    public void actualizarEstudiante(int matricula, String nombre,
                                     String carrera) {
        Estudiante estudiante = estudiantes.exigir(matricula);
        String anteriorNombre = estudiante.getNombre();
        String anteriorCarrera = estudiante.getCarrera();

        estudiante.actualizar(nombre, carrera);
        sincronizar();

        atencion.registrar(new OperacionReversible(
            matricula,
            "Editar matricula " + matricula + ": "
                + anteriorNombre + " -> " + estudiante.getNombre(),
            () -> {
                estudiante.actualizar(anteriorNombre, anteriorCarrera);
                sincronizar();
            }
        ));
    }

    public void eliminarEstudiante(int matricula) {
        estudiantes.exigir(matricula);

        if (atencion.tienePendientes(matricula))
            throw new IllegalStateException(
                "Atienda primero sus solicitudes pendientes.");

        social.eliminar(matricula);
        estudiantes.eliminar(matricula);
        atencion.invalidarHistorial(matricula);
        sincronizar();
    }

    public void eliminarEquipo(String equipo) {
        if (atencion.equipoPendiente(equipo))
            throw new IllegalStateException(
                "El equipo tiene solicitudes pendientes.");
        laboratorio.eliminarEquipo(equipo);
    }
}