# Student Enrollment & Grade Management System

A desktop application built with **Java and Swing** to register students and courses, enroll students in courses, record their grades and review results. It calculates each weighted average, determines whether the student passed, and saves everything to files so the data is still there the next time the app opens.

Developed as a university case study at Universidad Fidélitas.

> **Note:** the code, comments and user interface are in Spanish, as this was a university project.

![Main window](docs/screenshot.png)

## Features

- **Register students** with ID, full name, email and academic program (Programming, Accounting or Administration).
- **Register courses** with a unique code, name and credits.
- **Enroll a student in a course** and record three grades (0 to 100).
- **Automatic weighted average and status** for each enrollment.
- **Sort the enrollments table** by average (highest first), student name or program, or view it unsorted.
- **Delete an enrollment**, with a confirmation prompt.
- **Group average and total enrollments** shown below the table.
- **Activity log** that records every action and every error.
- **Automatic saving** after each change, plus a manual *Save* button. Data is loaded when the app starts.

### How the grade is calculated

| Evaluation    | Weight |
|---------------|--------|
| Exam 1        | 30%    |
| Exam 2        | 30%    |
| Final project | 40%    |

A student is **APPROVED** with an average of **60 or more**, and **FAILED** with less than 60.

### Validations

- Required fields, email format and no repeated ID or course code.
- No duplicate enrollments (same student in the same course).
- Grades must be numbers between 0 and 100, and credits must be a whole number greater than zero.
- The `|` character is not allowed in text fields, because it separates the fields in the data files.
- If a data file is corrupted or inconsistent, the app reports the problem and **does not replace** the data in memory unless the whole load succeeds.

## Concepts demonstrated

- **Object-oriented programming:** abstract class (`Persona`), inheritance (`Estudiante`), interface (`Evaluable`, implemented by `Matricula`), enums (`Programa`, `EstadoAcademico`) and polymorphism.
- **Custom exceptions:** `ValidacionException`, `RegistroDuplicadoException` and `RegistroNoEncontradoException`, caught in the interface and shown to the user.
- **Collections:** `HashMap` with unique and composite keys (`studentID|courseCode`), and sorting with `Comparator`.
- **File I/O:** binary files written with `DataOutputStream.writeUTF` and read with `DataInputStream.readUTF`, using try-with-resources.
- **Swing GUI** designed with the NetBeans GUI Builder: panels, combo boxes, a table, a toolbar and dialogs.
- **Layered design:** model, business logic, user interface and exceptions kept in separate packages.

## Project structure

```
src/
├── com/fidelitas/caso1/caso1_individual/
│   └── SistemaMatriculas.java        # Entry point (main)
├── exceptions/
│   ├── ValidacionException.java
│   ├── RegistroDuplicadoException.java
│   └── RegistroNoEncontradoException.java
├── model/
│   ├── Persona.java                  # Abstract class (name, email)
│   ├── Estudiante.java               # Extends Persona
│   ├── Curso.java
│   ├── Matricula.java                # Implements Evaluable (average and status)
│   ├── Evaluable.java                # Interface
│   ├── Programa.java                 # Enum
│   └── EstadoAcademico.java          # Enum (APROBADO / REPROBADO)
├── service/
│   └── GestorMatricula.java          # Business logic, validations and file persistence
└── ui/
    ├── MainFrame.java                # Main window (Swing)
    └── MainFrame.form                # NetBeans GUI Builder file
```

## Data storage

The app creates a `datos/` folder next to where it runs, with three files. Each record is one `writeUTF` line with fields separated by `|`:

| File                | Example record                  |
|---------------------|---------------------------------|
| `estudiantes.dat`   | `100\|Juan Mora\|juan@correo.com\|PROGRAMACION` |
| `cursos.dat`        | `SC-303\|Programacion Cliente Servidor\|4`      |
| `matriculas.dat`    | `100\|SC-303\|80.0\|90.0\|85.0`                 |

## How to run

**Requirements:** JDK 8 or later and an IDE such as [Apache NetBeans](https://netbeans.apache.org/).

1. Download or clone this repository.
2. In NetBeans, go to **File > Open Project** and select the project folder (or create a new Java project and copy the `src` folder into it).
3. Run the main class `SistemaMatriculas`.

## Español

Aplicación de escritorio en **Java (Swing)** para gestionar la matrícula de estudiantes y el control de notas. Permite registrar estudiantes y cursos, matricular con tres evaluaciones (Examen 1: 30%, Examen 2: 30%, Proyecto Final: 40%), calcular el promedio y el estado (aprobado con 60 o más), ordenar la tabla por promedio, nombre o programa, y guardar la información en archivos `.dat`. Aplica programación orientada a objetos, excepciones propias, colecciones, manejo de archivos y validaciones. Proyecto desarrollado en la Universidad Fidélitas.

## Author

**Coralie Mathieu Vásquez**, Software Development Engineering student at Universidad Fidélitas.
