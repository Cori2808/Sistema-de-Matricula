package exceptions;

/**
 * Se lanza cuando los datos ingresados no cumplen las validaciones.
 */
public class ValidacionException extends Exception {

    public ValidacionException(String message) {
        super(message);
    }

}
