package model;

/**
 * Interfaz para lo que se puede evaluar: calcula el promedio y el estado.
 */
public interface Evaluable {
    double calcularPromedio();
    EstadoAcademico obtenerEstado();
}
