/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectointerface;

/**
 *
 * @author mnedac
 */
public abstract class Superheroe {
    protected int vida;
    protected int fuerza;

    public Superheroe(int vida, int fuerza) {
        this.vida = vida;
        this.fuerza = fuerza;
    }
    
    public abstract void pelear();

    @Override
    public String toString() {
        return "Superheroe{" + "vida=" + vida + ", fuerza=" + fuerza + '}';
    }
    
}
