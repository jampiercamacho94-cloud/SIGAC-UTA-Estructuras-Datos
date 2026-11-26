package servicios;

import estructuras.ArbolGeneral;
import modelo.Estudiante;

public class OrganizacionAcademica {
    private ArbolGeneral<String> arbol;

    public void sincronizar(Iterable<Estudiante> estudiantes) {
        arbol = new ArbolGeneral<>("Universidad Tecnica de Ambato");
        ArbolGeneral.Nodo<String> facultad =
            arbol.agregarHijo(arbol.getRaiz(), "FISEI");

        for (Estudiante estudiante : estudiantes) {
            ArbolGeneral.Nodo<String> carrera = null;

            for (ArbolGeneral.Nodo<String> hija : facultad.getHijos()) {
                if (hija.getDato().equalsIgnoreCase(
                        estudiante.getCarrera())) {
                    carrera = hija;
                    break;
                }
            }

            if (carrera == null)
                carrera = arbol.agregarHijo(
                    facultad, estudiante.getCarrera());

            arbol.agregarHijo(carrera,
                estudiante.getMatricula() + " - "
                + estudiante.getNombre());
        }
    }

    public String mostrar() { return arbol.mostrar(); }
}