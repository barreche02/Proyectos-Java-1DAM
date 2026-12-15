package pokedex.modelo;

/**
 * Combate entre dos Pokémon. Cada uno ataca con su poder (nivel y tipos)
 * más un poco de suerte, y gana el que saca más.
 *
 * @author Roberto Fernández Sánchez
 */
public class Combate {

    public static final int SUERTE_MAXIMA = 20;

    private Pokemon pokemon1;
    private Pokemon pokemon2;
    private double ataque1;
    private double ataque2;

    public Combate(Pokemon pokemon1, Pokemon pokemon2) {
        this.pokemon1 = pokemon1;
        this.pokemon2 = pokemon2;
    }

    /** Hace el combate y devuelve el ganador. En caso de empate gana el de menor nivel. */
    public Pokemon luchar() {
        ataque1 = pokemon1.poderContra(pokemon2) + (int) (Math.random() * (SUERTE_MAXIMA + 1));
        ataque2 = pokemon2.poderContra(pokemon1) + (int) (Math.random() * (SUERTE_MAXIMA + 1));
        if (ataque1 > ataque2) {
            return pokemon1;
        }
        if (ataque2 > ataque1) {
            return pokemon2;
        }
        if (pokemon1.getNivel() <= pokemon2.getNivel()) {
            return pokemon1;
        }
        return pokemon2;
    }

    public double getAtaque1() {
        return ataque1;
    }

    public double getAtaque2() {
        return ataque2;
    }
}
