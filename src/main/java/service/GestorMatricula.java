package service;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import exceptions.RegistroDuplicadoException;
import exceptions.RegistroNoEncontradoException;
import exceptions.ValidacionException;
import model.Curso;
import model.Estudiante;
import model.Matricula;
import model.Programa;

/**
 * Administra estudiantes, cursos y matrículas en memoria y en archivos .dat.
 * Estructuras principales: HashMap con llave única (ID, código o ID|código).
 * Los archivos se escriben con writeUTF y se leen con readUTF, una línea por
 * registro con los campos separados por "|".
 */
public class GestorMatricula {

    private final Map<String, Estudiante> listaEstudiantes = new HashMap<>();
    private final Map<String, Curso> listaCursos = new HashMap<>();
    private final Map<String, Matricula> listaMatriculas = new HashMap<>();

    private final File directorio = new File("datos");
    private final File archivoEstudiantes = new File("datos/estudiantes.dat");
    private final File archivoCursos = new File("datos/cursos.dat");
    private final File archivoMatriculas = new File("datos/matriculas.dat");

    //REGISTROS 

    /**
     * Registra un estudiante nuevo. El ID debe ser único.
     */
    public void registrarEstudiante(Estudiante e) throws ValidacionException, RegistroDuplicadoException {

        if (e == null) {
            throw new ValidacionException("El estudiante no puede ser nulo.");
        }
        if (esVacio(e.getId())) {
            throw new ValidacionException("El ID del estudiante es obligatorio.");
        }
        if (esVacio(e.getNombre())) {
            throw new ValidacionException("El nombre completo es obligatorio.");
        }
        if (esVacio(e.getCorreo())) {
            throw new ValidacionException("El correo electrónico es obligatorio.");
        }
        if (e.getPrograma() == null) {
            throw new ValidacionException("Debe seleccionar un programa académico.");
        }
        validarCorreo(e.getCorreo().trim());
        validarSinSeparador(e.getId(), "El ID");
        validarSinSeparador(e.getNombre(), "El nombre");
        validarSinSeparador(e.getCorreo(), "El correo");

        String id = e.getId().trim();

        if (listaEstudiantes.containsKey(id)) {
            throw new RegistroDuplicadoException("Ya existe un estudiante con el ID: " + id);
        }

        e.setId(id);
        e.setNombre(e.getNombre().trim());
        e.setCorreo(e.getCorreo().trim());
        listaEstudiantes.put(id, e);
    }

    /**
     * Registra un curso nuevo. El código debe ser único y los créditos mayores a cero.
     */
    public void registrarCurso(Curso c) throws ValidacionException, RegistroDuplicadoException {

        if (c == null) {
            throw new ValidacionException("El curso no puede ser nulo.");
        }
        if (esVacio(c.getCodigo())) {
            throw new ValidacionException("El código del curso es obligatorio.");
        }
        if (esVacio(c.getNombre())) {
            throw new ValidacionException("El nombre del curso es obligatorio.");
        }
        if (c.getCreditos() <= 0) {
            throw new ValidacionException("Los créditos deben ser un entero mayor que cero.");
        }
        validarSinSeparador(c.getCodigo(), "El código");
        validarSinSeparador(c.getNombre(), "El nombre del curso");

        String codigo = c.getCodigo().trim();

        if (listaCursos.containsKey(codigo)) {
            throw new RegistroDuplicadoException("Ya existe un curso con el código: " + codigo);
        }

        c.setCodigo(codigo);
        c.setNombre(c.getNombre().trim());
        listaCursos.put(codigo, c);
    }

    /**
     * Matricula un estudiante en un curso con sus tres notas (0 a 100).
     * No se permite la misma matrícula dos veces.
     */
    public void matricular(Estudiante e, Curso c, double nota1, double nota2, double proyecto)
            throws ValidacionException, RegistroDuplicadoException {

        if (e == null) {
            throw new ValidacionException("Debe seleccionar un estudiante.");
        }
        if (c == null) {
            throw new ValidacionException("Debe seleccionar un curso.");
        }
        validarNota(nota1, "Examen 1");
        validarNota(nota2, "Examen 2");
        validarNota(proyecto, "Proyecto Final");

        Matricula m = new Matricula(e, c, nota1, nota2, proyecto);

        if (listaMatriculas.containsKey(m.getLlave())) {
            throw new RegistroDuplicadoException("El estudiante " + e.getId()
                    + " ya está matriculado en el curso " + c.getCodigo());
        }

        listaMatriculas.put(m.getLlave(), m);
    }

    /**
     * Elimina la matrícula con la llave indicada.
     */
    public void eliminarMatricula(String llave) throws RegistroNoEncontradoException {

        if (listaMatriculas.remove(llave) == null) {
            throw new RegistroNoEncontradoException("No existe la matrícula: " + llave);
        }
    }

    //CONSULTAS Y ORDENAMIENTOS 

    public List<Estudiante> listarEstudiantes() {
        List<Estudiante> lista = new ArrayList<>(listaEstudiantes.values());
        lista.sort(Comparator.comparing(Estudiante::getId));
        return lista;
    }

    public List<Curso> listarCursos() {
        List<Curso> lista = new ArrayList<>(listaCursos.values());
        lista.sort(Comparator.comparing(Curso::getCodigo));
        return lista;
    }

    /**
     * Todas las matrículas ordenadas por su llave (ID estudiante | código curso).
     */
    public List<Matricula> listarMatriculas() {
        List<Matricula> lista = new ArrayList<>(listaMatriculas.values());
        lista.sort(Comparator.comparing(Matricula::getLlave));
        return lista;
    }

    /**
     * Ordena por promedio final, del más alto al más bajo.
     */
    public List<Matricula> ordenarPorPromedio() {
        List<Matricula> lista = listarMatriculas();
        lista.sort(Comparator.comparing(Matricula::getPromedioFinal));

        List<Matricula> descendente = new ArrayList<>();
        for (int i = lista.size() - 1; i >= 0; i--) {
            descendente.add(lista.get(i));
        }
        return descendente;
    }

    public List<Matricula> ordenarPorNombre() {
        List<Matricula> lista = listarMatriculas();
        lista.sort(Comparator.comparing(Matricula::getNombreEstudiante));
        return lista;
    }

    public List<Matricula> ordenarPorPrograma() {
        List<Matricula> lista = listarMatriculas();
        lista.sort(Comparator.comparing(Matricula::getNombrePrograma));
        return lista;
    }

    /**
     * Promedio general del grupo (0 si no hay matrículas).
     */
    public double promedioGeneral() {
        if (listaMatriculas.size() == 0) {
            return 0;
        }
        double suma = 0;
        for (Matricula m : listaMatriculas.values()) {
            suma += m.calcularPromedio();
        }
        return suma / listaMatriculas.size();
    }

    //ARCHIVOS (.dat)

    /**
     * Guarda estudiantes, cursos y matrículas, un archivo .dat por cada uno.
     * Formato: una línea writeUTF por registro, campos separados por "|".
     */
    public void guardar() throws IOException {

        if (!directorio.exists()) {
            directorio.mkdir();
        }

        try (DataOutputStream output = new DataOutputStream(new FileOutputStream(archivoEstudiantes.getPath()))) {
            for (Estudiante e : listarEstudiantes()) {
                output.writeUTF(e.getId() + "|" + e.getNombre() + "|" + e.getCorreo() + "|" + e.getPrograma());
            }
        }

        try (DataOutputStream output = new DataOutputStream(new FileOutputStream(archivoCursos.getPath()))) {
            for (Curso c : listarCursos()) {
                output.writeUTF(c.getCodigo() + "|" + c.getNombre() + "|" + c.getCreditos());
            }
        }

        try (DataOutputStream output = new DataOutputStream(new FileOutputStream(archivoMatriculas.getPath()))) {
            for (Matricula m : listarMatriculas()) {
                output.writeUTF(m.getEstudiante().getId() + "|" + m.getCurso().getCodigo() + "|"
                        + m.getNota1() + "|" + m.getNota2() + "|" + m.getProyecto());
            }
        }
    }

    /**
     * Recupera la información de los archivos. Si un archivo no existe
     * todavía, se asume vacío. Si el contenido está dañado lanza ValidacionException.
     */
    public void cargar() throws IOException, ValidacionException {

        Map<String, Estudiante> estudiantes = new HashMap<>();
        Map<String, Curso> cursos = new HashMap<>();
        Map<String, Matricula> matriculas = new HashMap<>();

        for (String linea : leerLineas(archivoEstudiantes)) {
            try {
                //100|Juan Mora|juan@correo.com|PROGRAMACION
                String datos[] = linea.split("\\|");
                Estudiante e = new Estudiante(datos[0], datos[1], datos[2], Programa.valueOf(datos[3]));
                estudiantes.put(e.getId(), e);
            } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException ex) {
                throw new ValidacionException("El archivo de estudiantes está dañado: " + linea);
            }
        }

        for (String linea : leerLineas(archivoCursos)) {
            try {
                //SC-303|Programacion Cliente Servidor|4
                String datos[] = linea.split("\\|");
                Curso c = new Curso(datos[0], datos[1], Integer.parseInt(datos[2]));
                cursos.put(c.getCodigo(), c);
            } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException ex) {
                throw new ValidacionException("El archivo de cursos está dañado: " + linea);
            }
        }

        for (String linea : leerLineas(archivoMatriculas)) {
            try {
                //100|SC-303|80.0|90.0|85.0
                String datos[] = linea.split("\\|");
                Estudiante e = estudiantes.get(datos[0]);
                Curso c = cursos.get(datos[1]);
                if (e == null || c == null) {
                    throw new ValidacionException("La matrícula hace referencia a un estudiante o curso que no existe: " + linea);
                }
                Matricula m = new Matricula(e, c, Double.parseDouble(datos[2]),
                        Double.parseDouble(datos[3]), Double.parseDouble(datos[4]));
                matriculas.put(m.getLlave(), m);
            } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException ex) {
                throw new ValidacionException("El archivo de matrículas está dañado: " + linea);
            }
        }

        // Solo si todo se leyó bien se reemplazan los datos en memoria
        listaEstudiantes.clear();
        listaCursos.clear();
        listaMatriculas.clear();

        for (Estudiante e : estudiantes.values()) {
            listaEstudiantes.put(e.getId(), e);
        }
        for (Curso c : cursos.values()) {
            listaCursos.put(c.getCodigo(), c);
        }
        for (Matricula m : matriculas.values()) {
            listaMatriculas.put(m.getLlave(), m);
        }
    }

    /**
     * Lee todas las líneas (readUTF) de un archivo .dat hasta EOFException.
     */
    private List<String> leerLineas(File archivo) throws IOException {
        List<String> lineas = new ArrayList<>();

        if (!archivo.exists()) {
            return lineas;
        }

        try (DataInputStream input = new DataInputStream(new FileInputStream(archivo.getPath()))) {
            while (true) {
                try {
                    lineas.add(input.readUTF());
                } catch (EOFException ex) {
                    break;
                }
            }
        }
        return lineas;
    }

    // VALIDACIONES

    /**
     * Las notas deben estar entre 0 y 100.
     */
    private void validarNota(double nota, String nombre) throws ValidacionException {
        if (!(nota >= 0 && nota <= 100)) {
            throw new ValidacionException("La nota de " + nombre + " debe estar entre 0 y 100.");
        }
    }

    /**
     * Correo con formato basico: algo@algo
     */
    private void validarCorreo(String correo) throws ValidacionException {
        String partes[] = correo.split("@");
        if (partes.length != 2 || esVacio(partes[0]) || esVacio(partes[1])) {
            throw new ValidacionException("El correo electrónico no es válido.");
        }
    }

    /**
     * El caracter "|" separa los campos en el archivo, por eso no se permite en los textos.
     */
    private void validarSinSeparador(String texto, String campo) throws ValidacionException {
        // Se agrega "x" a cada lado para que cualquier "|" produzca al menos 2 partes
        String partes[] = ("x" + texto + "x").split("\\|");
        if (partes.length > 1) {
            throw new ValidacionException(campo + " no puede contener el caracter \"|\".");
        }
    }

    public boolean esVacio(String s) {
        return s == null || s.trim().isEmpty();
    }

}
