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
public class Jugador {
    private String nombre;
    Futbolista[]futbolistas;
    
    public Jugador(String nombre, Futbolista[]futbolistas){
    this.nombre=nombre;
    this.futbolistas=futbolistas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Futbolista[] getFutbolistas() {
        return futbolistas;
    }

    public void setFutbolistas(Futbolista[] futbolistas) {
        this.futbolistas = futbolistas;
    }

    @Override
    public String toString() {
        return "Jugador{" + "nombre=" + nombre + ", futbolistas=" + Arrays.toString(futbolistas) + '}';
        
    }

}
