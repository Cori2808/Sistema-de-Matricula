package exceptions;

/**
 * Se lanza cuando no existe el registro que se quiere usar.
 */
public class RegistroNoEncontradoException extends Exception {

    public RegistroNoEncontradoException(String message) {
        super(message);
    }

}
