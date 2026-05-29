/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectointerface;

/**
 *
 * @author mnedac
 */
public class Pajaro implements Volar{
    String nombre;

    public Pajaro(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Pajaro{" + "nombre=" + nombre + '}';
    }

    @Override
    public void planear() {
        System.out.println("Pajaro planeando");
    }
    
}
