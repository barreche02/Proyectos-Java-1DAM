package pokedex.modelo;

/**
 * Se lanza cuando un dato no es válido: un nombre vacío, un nivel fuera
 * de rango, etc.
 *
 * @author Roberto Fernández Sánchez
 */
public class DatoInvalidoException extends Exception {

    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
