/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fantasy;

import java.util.Arrays;

/**
 *
 * @author mnedac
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
