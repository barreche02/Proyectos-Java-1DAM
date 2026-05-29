/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

/**
 *
 * @author mnedac
 */
public class Libro {
    private String nombre;
    private int isb;
    
    public Libro(String nombre, int isb){
        this.nombre=nombre;
        this.isb=isb;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIsb() {
        return isb;
    }

    public void setIsb(int isb) {
        this.isb = isb;
    }

    @Override
    public String toString() {
        return "Libro{" + "nombre=" + nombre + ", isb=" + isb + '}';
    }
    
}
