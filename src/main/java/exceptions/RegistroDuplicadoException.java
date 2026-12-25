package exceptions;

/**
 * Se lanza cuando se intenta registrar algo que ya existe (ID, código o matrícula).
 */
public class RegistroDuplicadoException extends Exception {

    public RegistroDuplicadoException(String message) {
        super(message);
    }

}
