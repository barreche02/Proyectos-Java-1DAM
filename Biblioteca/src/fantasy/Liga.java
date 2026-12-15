package fantasy;

import java.util.Arrays;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Liga {
    private String nombre;
    Jugador[]jugadores;
    public Liga(String nombre, Jugador[]jugadores){
        this.nombre=nombre;
        this.jugadores=jugadores;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Jugador[] getJugadores() {
        return jugadores;
    }

    public void setJugadores(Jugador[] jugadores) {
        this.jugadores = jugadores;
    }

    @Override
    public String toString() {
        return "Liga{" + "nombre=" + nombre + ", jugadores=" + Arrays.toString(jugadores) + '}';
    }
    
}
