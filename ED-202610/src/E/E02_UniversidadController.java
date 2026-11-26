package E;



import TDAs.LinkedTree;
import TDAs.Position;
import java.util.Iterator;

public class E02_UniversidadController {

    private LinkedTree<E02_ElementoAcademico> arbolUniversidad;
    private Position<E02_ElementoAcademico> root;

    public E02_UniversidadController() {
        arbolUniversidad = new LinkedTree<>();

        root = arbolUniversidad.addRoot(new E02_ElementoAcademico("Universidad", "USFQ", null));
    }


    public Position<E02_ElementoAcademico> agregarNodo(Position<E02_ElementoAcademico> padre, E02_ElementoAcademico elemento) {
        return arbolUniversidad.addChild(padre, elemento);
    }


    public E02_ElementoAcademico buscarEstudiante(String codigoEstudiante) {
        return buscarEstudianteRecursivo(root, codigoEstudiante);
    }

    private E02_ElementoAcademico buscarEstudianteRecursivo(Position<E02_ElementoAcademico> nodo, String codigoBuscado) {
        E02_ElementoAcademico elemento = nodo.getElement();

        if (elemento.getTipo().equals("Estudiante") && elemento.getId().equals(codigoBuscado)) {
            return elemento;
        }


        for (Position<E02_ElementoAcademico> hijo : arbolUniversidad.children(nodo)) {
            E02_ElementoAcademico encontrado = buscarEstudianteRecursivo(hijo, codigoBuscado);
            if (encontrado != null) {
                return encontrado;
            }
        }
        return null;
    }


    public void insertarEstudiante(String idCarrera, String codigoEstudiante, String nombreEstudiante) {
        Position<E02_ElementoAcademico> nodoCarrera = buscarNodoCarrera(root, idCarrera);

        if (nodoCarrera != null) {
            E02_ElementoAcademico nuevoEstudiante = new E02_ElementoAcademico("Estudiante", codigoEstudiante, nombreEstudiante);
            arbolUniversidad.addChild(nodoCarrera, nuevoEstudiante);
            System.out.println("Estudiante " + codigoEstudiante + " insertado en " + idCarrera);
        } else {
            System.out.println("Carrera " + idCarrera + " no encontrada.");
        }
    }


    private Position<E02_ElementoAcademico> buscarNodoCarrera(Position<E02_ElementoAcademico> nodo, String idCarrera) {
        if (nodo.getElement().getTipo().equals("Carrera") && nodo.getElement().getId().equals(idCarrera)) {
            return nodo;
        }
        for (Position<E02_ElementoAcademico> hijo : arbolUniversidad.children(nodo)) {
            Position<E02_ElementoAcademico> encontrado = buscarNodoCarrera(hijo, idCarrera);
            if (encontrado != null) return encontrado;
        }
        return null;
    }


    public void eliminarEstudiante(String codigoEstudiante) {
        Position<E02_ElementoAcademico> nodoEstudiante = buscarNodoGeneral(root, codigoEstudiante, "Estudiante");

        if (nodoEstudiante != null) {

            arbolUniversidad.remove(nodoEstudiante);
            System.out.println("Estudiante " + codigoEstudiante + " eliminado.");
        } else {
            System.out.println("Estudiante " + codigoEstudiante + " no encontrado para eliminar.");
        }
    }


    private Position<E02_ElementoAcademico> buscarNodoGeneral(Position<E02_ElementoAcademico> nodo, String id, String tipo) {
        if (nodo.getElement().getTipo().equals(tipo) && nodo.getElement().getId().equals(id)) {
            return nodo;
        }
        for (Position<E02_ElementoAcademico> hijo : arbolUniversidad.children(nodo)) {
            Position<E02_ElementoAcademico> encontrado = buscarNodoGeneral(hijo, id, tipo);
            if (encontrado != null) return encontrado;
        }
        return null;
    }
}
