package model;

/**
 * Clase abstracta con los datos comunes de una persona.
 * Cada subclase define su propia descripción.
 */
public abstract class Persona {

    private String nombre;
    private String correo;

    public Persona(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /* Metodo abstracto: cada subclase define como se describe */
    public abstract String descripcion();

}
