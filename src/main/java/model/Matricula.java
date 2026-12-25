package model;

/**
 * Matrícula de un estudiante en un curso con sus tres evaluaciones.
 * Examen 1 = 30%, Examen 2 = 30%, Proyecto Final = 40%.
 * Implementa Evaluable.
 */
public class Matricula implements Evaluable {

    private Estudiante estudiante;
    private Curso curso;
    private double nota1;
    private double nota2;
    private double proyecto;

    public Matricula(Estudiante estudiante, Curso curso, double nota1, double nota2, double proyecto) {
        this.estudiante = estudiante;
        this.curso = curso;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.proyecto = proyecto;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public double getProyecto() {
        return proyecto;
    }

    public void setProyecto(double proyecto) {
        this.proyecto = proyecto;
    }

    /* Promedio final ponderado */
    @Override
    public double calcularPromedio() {
        return (nota1 * 30 + nota2 * 30 + proyecto * 40) / 100;
    }

    /* Aprobado con 60 o mas, reprobado con menos de 60 */
    @Override
    public EstadoAcademico obtenerEstado() {
        if (calcularPromedio() >= 60) {
            return EstadoAcademico.APROBADO;
        }
        return EstadoAcademico.REPROBADO;
    }

    // Metodos de apoyo para ordenar con Comparator.comparing(Matricula::...)
    public double getPromedioFinal() {
        return calcularPromedio();
    }

    public String getNombreEstudiante() {
        return estudiante.getNombre();
    }

    public String getNombrePrograma() {
        return estudiante.getPrograma().name();
    }

    /* Llave unica de la matricula: ID del estudiante + codigo del curso */
    public String getLlave() {
        return estudiante.getId() + "|" + curso.getCodigo();
    }

    @Override
    public String toString() {
        return "Matricula{" + "estudiante=" + estudiante.getId() + ", curso=" + curso.getCodigo()
                + ", nota1=" + nota1 + ", nota2=" + nota2 + ", proyecto=" + proyecto + '}';
    }

}
