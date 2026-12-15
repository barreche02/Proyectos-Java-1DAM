package pokedex.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.Test;

/**
 * Pruebas de Pokemon y PokemonLegendario.
 * Para comprobar que se lanza una excepción: si el constructor NO la lanza
 * llegamos a fail() y la prueba falla; si la lanza, saltamos al catch.
 *
 * @author Roberto Fernández Sánchez
 */
public class PokemonTest {

    @Test
    public void seCreaConDatosCorrectos() throws DatoInvalidoException {
        Pokemon p = new Pokemon(25, "  Pikachu ", Tipo.ELECTRICO, 10);
        assertEquals("Pikachu", p.getNombre()); // Quita los espacios
        assertEquals(10, p.getNivel());
        assertFalse(p.isLegendario());
    }

    @Test
    public void nivelCeroNoEsValido() {
        try {
            new Pokemon(25, "Pikachu", Tipo.ELECTRICO, 0);
            fail("Debería lanzar DatoInvalidoException");
        } catch (DatoInvalidoException e) {
            assertTrue(e.getMessage().contains("nivel"));
        }
    }

    @Test
    public void nombreVacioNoEsValido() {
        try {
            new Pokemon(25, "   ", Tipo.ELECTRICO, 5);
            fail("Debería lanzar DatoInvalidoException");
        } catch (DatoInvalidoException e) {
            assertTrue(e.getMessage().contains("nombre"));
        }
    }

    @Test
    public void numeroDePokedexFueraDeRango() {
        try {
            new Pokemon(2000, "Inventado", Tipo.NORMAL, 5);
            fail("Debería lanzar DatoInvalidoException");
        } catch (DatoInvalidoException e) {
            assertTrue(e.getMessage().contains("Pokédex"));
        }
    }

    @Test
    public void subirNivelSumaUno() throws DatoInvalidoException {
        Pokemon p = new Pokemon(4, "Charmander", Tipo.FUEGO, 9);
        p.subirNivel();
        assertEquals(10, p.getNivel());
    }

    @Test
    public void noSePuedePasarDelNivelMaximo() throws DatoInvalidoException {
        Pokemon p = new Pokemon(4, "Charizard", Tipo.FUEGO, Pokemon.NIVEL_MAXIMO);
        try {
            p.subirNivel();
            fail("Debería lanzar DatoInvalidoException");
        } catch (DatoInvalidoException e) {
            assertEquals(Pokemon.NIVEL_MAXIMO, p.getNivel());
        }
    }

    @Test
    public void elPoderDependeDelTipo() throws DatoInvalidoException {
        Pokemon fuego = new Pokemon(4, "Charmander", Tipo.FUEGO, 10);
        Pokemon planta = new Pokemon(1, "Bulbasaur", Tipo.PLANTA, 10);
        assertEquals(20, fuego.poderContra(planta)); // 10 x 2
        assertEquals(5, planta.poderContra(fuego));  // 10 x 0.5
    }

    @Test
    public void unLegendarioPegaUnCincuentaPorCientoMas() throws DatoInvalidoException {
        Pokemon mewtwo = new PokemonLegendario(150, "Mewtwo", Tipo.NORMAL, 60);
        Pokemon rattata = new Pokemon(19, "Rattata", Tipo.NORMAL, 5);
        assertEquals(90, mewtwo.poderContra(rattata)); // 60 x 1 x 1.5
        assertTrue(mewtwo.isLegendario());
    }

    @Test
    public void unLegendarioNoPuedeTenerNivelBajo() {
        try {
            new PokemonLegendario(150, "Mewtwo", Tipo.NORMAL, 10);
            fail("Debería lanzar DatoInvalidoException");
        } catch (DatoInvalidoException e) {
            assertTrue(e.getMessage().contains("legendario"));
        }
    }

    @Test
    public void enUnCombateGanaUnoDeLosDos() throws DatoInvalidoException {
        Pokemon a = new Pokemon(7, "Squirtle", Tipo.AGUA, 10);
        Pokemon b = new Pokemon(4, "Charmander", Tipo.FUEGO, 10);
        for (int i = 0; i < 50; i++) {
            Pokemon ganador = new Combate(a, b).luchar();
            assertTrue(ganador == a || ganador == b);
        }
    }

    @Test
    public void unaVentajaMuyGrandeGanaSiempre() throws DatoInvalidoException {
        // 100 x 2 = 200 contra 10 x 0.5 = 5: ni con la suerte máxima (20) puede ganar el pequeño
        Pokemon fuerte = new Pokemon(7, "Blastoise", Tipo.AGUA, 100);
        Pokemon debil = new Pokemon(4, "Charmander", Tipo.FUEGO, 10);
        for (int i = 0; i < 50; i++) {
            assertEquals(fuerte, new Combate(fuerte, debil).luchar());
        }
    }
}
