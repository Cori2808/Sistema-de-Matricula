package model;

/**
 * Estado académico final según el promedio.
 */
public enum EstadoAcademico {

    APROBADO,
    REPROBADO;

    @Override
    public String toString() {
        return name();
    }

}
