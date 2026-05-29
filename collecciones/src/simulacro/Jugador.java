/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simulacro;

import java.util.LinkedList;
import java.util.Objects;

/**
 *
 * @author mnedac
 */
public class Jugador implements Comparable<Jugador>{
    private String nombre;
    private LinkedList<Pokemon>pokemons;

    public Jugador(String nombre, LinkedList<Pokemon> pokemons) {
        this.nombre = nombre;
        this.pokemons = pokemons;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LinkedList<Pokemon> getPokemons() {
        return pokemons;
    }

    public void setPokemons(LinkedList<Pokemon> pokemons) {
        this.pokemons = pokemons;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 53 * hash + Objects.hashCode(this.nombre);
        hash = 53 * hash + Objects.hashCode(this.pokemons);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Jugador other = (Jugador) obj;
        if (!Objects.equals(this.nombre, other.nombre)) {
            return false;
        }
        return Objects.equals(this.pokemons, other.pokemons);
    }

    @Override
    public String toString() {
        return "Jugador{" + "nombre=" + nombre + ", pokemons=" + pokemons + '}';
    }

    @Override
    public int compareTo(Jugador o) {
        return nombre.compareTo(o.nombre);
    }
    
}
