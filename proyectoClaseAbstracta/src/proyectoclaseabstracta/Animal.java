/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoclaseabstracta;

/**
 *
 * @author mnedac
 */
public abstract class Animal {
    protected String nombre;
    protected int patas;

    public Animal(String nombre, int patas) {
        this.nombre = nombre;
        this.patas = patas;
    }
    
    public void dormir(){
            System.out.println("zzz");
    }
    
    public abstract void comer();

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPatas() {
        return patas;
    }

    public void setPatas(int patas) {
        this.patas = patas;
    }

    @Override
    public String toString() {
        return "Animal{" + "nombre=" + nombre + ", patas=" + patas + '}';
    }
            
           
}
