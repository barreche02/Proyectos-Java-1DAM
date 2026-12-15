package pokedex.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Pruebas de Entrenador y su equipo.
 *
 * @author Roberto Fernández Sánchez
 */
public class EntrenadorTest {

    private Entrenador ash;

    // Se ejecuta antes de cada prueba, así todas empiezan con un entrenador nuevo
    @BeforeEach
    public void preparar() throws DatoInvalidoException {
        ash = new Entrenador("Ash");
    }

    @Test
    public void empiezaSinPokemon() {
        assertEquals(0, ash.getEquipo().size());
        assertEquals(0, ash.nivelMedio());
        assertFalse(ash.equipoLleno());
    }

    @Test
    public void nombreVacioNoEsValido() {
        try {
            new Entrenador("");
            fail("Debería lanzar DatoInvalidoException");
        } catch (DatoInvalidoException e) {
            assertTrue(e.getMessage().contains("vacío"));
        }
    }

    @Test
    public void caben6PeroNo7() throws Exception {
        for (int i = 1; i <= Entrenador.MAXIMO_EQUIPO; i++) {
            ash.capturar(new Pokemon(i, "Pokemon" + i, Tipo.NORMAL, 5));
        }
        assertTrue(ash.equipoLleno());
        try {
            ash.capturar(new Pokemon(7, "Septimo", Tipo.NORMAL, 5));
            fail("Debería lanzar EquipoLlenoException");
        } catch (EquipoLlenoException e) {
            assertEquals(Entrenador.MAXIMO_EQUIPO, ash.getEquipo().size());
        }
    }

    @Test
    public void liberarLoQuitaDelEquipo() throws Exception {
        Pokemon pikachu = new Pokemon(25, "Pikachu", Tipo.ELECTRICO, 10);
        ash.capturar(pikachu);
        ash.liberar(pikachu);
        assertEquals(0, ash.getEquipo().size());
    }

    @Test
    public void buscarNoDistingueMayusculas() throws Exception {
        Pokemon pikachu = new Pokemon(25, "Pikachu", Tipo.ELECTRICO, 10);
        ash.capturar(pikachu);
        assertSame(pikachu, ash.buscar("PIKACHU"));
        assertNull(ash.buscar("Charmander"));
    }

    @Test
    public void nivelMedio() throws Exception {
        ash.capturar(new Pokemon(25, "Pikachu", Tipo.ELECTRICO, 10));
        ash.capturar(new Pokemon(1, "Bulbasaur", Tipo.PLANTA, 15));
        assertEquals(12.5, ash.nivelMedio());
    }
}
