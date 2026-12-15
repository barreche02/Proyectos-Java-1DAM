package pokedex.modelo;

/**
 * Se lanza al intentar capturar un Pokémon cuando el equipo ya tiene 6.
 *
 * @author Roberto Fernández Sánchez
 */
public class EquipoLlenoException extends Exception {

    public EquipoLlenoException(String mensaje) {
        super(mensaje);
    }
}
