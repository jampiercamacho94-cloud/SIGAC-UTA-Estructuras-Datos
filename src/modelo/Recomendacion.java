package modelo;

public class Recomendacion {
    private final Estudiante estudiante;
    private int amigosEnComun;

    public Recomendacion(Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException("Estudiante nulo.");
        }
        this.estudiante = estudiante;
        amigosEnComun = 1;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public int getAmigosEnComun() {
        return amigosEnComun;
    }

    public void incrementar() {
        amigosEnComun++;
    }

    @Override
    public String toString() {
        return estudiante.getNombre()
                + " [" + estudiante.getMatricula() + "]"
                + " - Amigos en comun: " + amigosEnComun;
    }
}