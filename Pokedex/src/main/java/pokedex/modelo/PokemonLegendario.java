package pokedex.modelo;

/**
 * Un Pokémon legendario: empieza como mínimo en el nivel 50 y pega un 50 %
 * más fuerte que uno normal del mismo nivel.
 *
 * @author Roberto Fernández Sánchez
 */
public class PokemonLegendario extends Pokemon {

    public static final int NIVEL_MINIMO = 50;

    public PokemonLegendario(int numero, String nombre, Tipo tipo, int nivel) throws DatoInvalidoException {
        super(numero, nombre, tipo, nivel);
    }

    @Override
    protected void comprobarNivel(int nivel) throws DatoInvalidoException {
        if (nivel < NIVEL_MINIMO || nivel > NIVEL_MAXIMO) {
            throw new DatoInvalidoException("Un legendario va del nivel " + NIVEL_MINIMO + " al " + NIVEL_MAXIMO);
        }
    }

    @Override
    public double poderContra(Pokemon rival) {
        return super.poderContra(rival) * 1.5;
    }

    @Override
    public boolean isLegendario() {
        return true;
    }

    @Override
    public String toString() {
        return super.toString() + " ★ legendario";
    }
}
