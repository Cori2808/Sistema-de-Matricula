package model;

/**
 * Programas académicos del Instituto Técnico Futuro.
 */
public enum Programa {

    PROGRAMACION,
    CONTABILIDAD,
    ADMINISTRACION;

    @Override
    public String toString() {
        return name();
    }

}
