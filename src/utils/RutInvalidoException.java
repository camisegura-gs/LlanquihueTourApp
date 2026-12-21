package utils;

/**
 * Excepción personalizada para validar el formato del RUT chileno.
 */
public class RutInvalidoException extends Exception {
    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }
}