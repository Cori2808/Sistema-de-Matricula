package model;

/**
 * Estudiante del instituto. Hereda nombre y correo de Persona.
 */
public class Estudiante extends Persona {

    private String id;
    private Programa programa;

    public Estudiante(String id, String nombre, String correo, Programa programa) {
        super(nombre, correo);
        this.id = id;
        this.programa = programa;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Programa getPrograma() {
        return programa;
    }

    public void setPrograma(Programa programa) {
        this.programa = programa;
    }

    @Override
    public String descripcion() {
        return id + " - " + getNombre() + " (" + programa + ")";
    }

    @Override
    public String toString() {
        return descripcion();
    }

}
