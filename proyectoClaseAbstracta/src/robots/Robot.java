/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package robots;

/**
 *
 * @author mnedac
 */
public abstract class Robot{
    protected int bateria;
    protected char letra;
    protected String nombre;

    public Robot(int bateria, String nombre) {
        this.bateria = bateria;
        this.nombre = nombre;
    }
    
    public abstract void ejecutar(char[][]tablero);

    @Override
    public String toString() {
        return "Robot{" + "bateria=" + bateria +  ", nombre=" + nombre + '}';
    }
    
    
    
}
