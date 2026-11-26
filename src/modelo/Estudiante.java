package modelo;

public final class Estudiante {
    private final int matricula;
    private String nombre;
    private String carrera;

    public Estudiante(int matricula, String nombre, String carrera) {
        if (matricula <= 0)
            throw new IllegalArgumentException("La matricula debe ser positiva.");
        this.matricula = matricula;
        actualizar(nombre, carrera);
    }

    public int getMatricula() { return matricula; }
    public String getNombre() { return nombre; }
    public String getCarrera() { return carrera; }

    public void actualizar(String nombre, String carrera) {
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("Nombre obligatorio.");
        if (carrera == null || carrera.trim().isEmpty())
            throw new IllegalArgumentException("Carrera obligatoria.");

        this.nombre = nombre.trim();
        this.carrera = carrera.trim();
    }

    @Override
    public boolean equals(Object otro) {
        return otro instanceof Estudiante
                && ((Estudiante) otro).matricula == matricula;
    }

    @Override
    public int hashCode() { return Integer.hashCode(matricula); }

    @Override
    public String toString() {
        return matricula + " - " + nombre + " (" + carrera + ")";
    }
}