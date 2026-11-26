package modelo;

public class Solicitud {
    private final int id;
    private final int matricula;
    private final String equipo;
    private final String motivo;

    public Solicitud(int id, int matricula, String equipo, String motivo) {
        if (id <= 0 || matricula <= 0
                || equipo == null || equipo.trim().isEmpty()
                || motivo == null || motivo.trim().isEmpty())
            throw new IllegalArgumentException("Datos de solicitud invalidos.");

        this.id = id;
        this.matricula = matricula;
        this.equipo = equipo.trim();
        this.motivo = motivo.trim();
    }

    public int getId() { return id; }
    public int getMatricula() { return matricula; }
    public String getEquipo() { return equipo; }

    @Override
    public String toString() {
        return "Solicitud #" + id
                + " | Matricula: " + matricula
                + " | Equipo: " + equipo
                + " | " + motivo;
    }
}