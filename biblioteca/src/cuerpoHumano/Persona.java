/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuerpoHumano;

/**
 *
 * @author mnedac
 */
public class Persona {
    private String nombre;
    private Corazon corazon;
    
    public Persona (String nombre){
        this.nombre=nombre;
        corazon=new Corazon();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Corazon getCorazon() {
        return corazon;
    }

    public void setCorazon(Corazon corazon) {
        this.corazon = corazon;
    }

    @Override
    public String toString() {
        return "Persona{" + "nombre=" + nombre + ", corazon=" + corazon + '}';
    }
    
    
}
