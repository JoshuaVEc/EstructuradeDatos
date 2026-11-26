package E;




public class E02_ElementoAcademico {
    private String tipo; // "Universidad", "Colegio", "Carrera", "Estudiante"
    private String id;   // Código del estudiante, nombre del colegio/carrera
    private String nombre; // Nombre del estudiante (opcional para otros)

    public E02_ElementoAcademico(String tipo, String id, String nombre) {
        this.tipo = tipo;
        this.id = id;
        this.nombre = nombre;
    }

    // Getters
    public String getTipo() { return tipo; }
    public String getId() { return id; }
    public String getNombre() { return nombre; }

    @Override
    public String toString() {
        return tipo + ": " + id + (nombre != null ? " (" + nombre + ")" : "");
    }
}