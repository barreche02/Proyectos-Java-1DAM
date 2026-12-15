package pokedex.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * Pruebas de la tabla de tipos.
 *
 * @author Roberto Fernández Sánchez
 */
public class TipoTest {

    @Test
    public void fuegoEsMuyEficazContraPlanta() {
        assertEquals(2, Tipo.FUEGO.eficaciaContra(Tipo.PLANTA));
    }

    @Test
    public void aguaEsMuyEficazContraFuego() {
        assertEquals(2, Tipo.AGUA.eficaciaContra(Tipo.FUEGO));
    }

    @Test
    public void fuegoEsPocoEficazContraAgua() {
        assertEquals(0.5, Tipo.FUEGO.eficaciaContra(Tipo.AGUA));
    }

    @Test
    public void electricoNoAfectaATierra() {
        assertEquals(0, Tipo.ELECTRICO.eficaciaContra(Tipo.TIERRA));
    }

    @Test
    public void normalHaceDañoNormalATodos() {
        for (Tipo rival : Tipo.values()) {
            assertEquals(1, Tipo.NORMAL.eficaciaContra(rival));
        }
    }

    @Test
    public void nombresParaMostrar() {
        assertEquals("Fuego", Tipo.FUEGO.toString());
        assertEquals("Eléctrico", Tipo.ELECTRICO.toString());
    }
}
