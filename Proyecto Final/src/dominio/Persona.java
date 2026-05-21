package dominio;

public class Persona {
    private String nombre;

    public Persona() {
        this.nombre = "Estudiante";
    }

    public Persona(String nombre) {
        setNombre(nombre);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            this.nombre = "Estudiante Anónimo";
        } else {
            this.nombre = nombre.trim();
        }
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre;
    }
}