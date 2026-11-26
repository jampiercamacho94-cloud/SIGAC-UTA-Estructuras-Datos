package modelo;

public class OperacionReversible {
    private final int matricula;
    private final String descripcion;
    private final Runnable accion;

    public OperacionReversible(int matricula, String descripcion,
                               Runnable accion) {
        if (descripcion == null || accion == null)
            throw new IllegalArgumentException("Operacion nula.");

        this.matricula = matricula;
        this.descripcion = descripcion;
        this.accion = accion;
    }

    public int getMatricula() { return matricula; }

    public void deshacer() {
        accion.run();
    }

    @Override
    public String toString() {
        return descripcion;
    }
}