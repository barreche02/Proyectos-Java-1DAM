/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenda;

/**
 *
 * @author mnedac
 */
public class Persona {
    private String nombre;
    private int telefono;

    public Persona(String nombre, int telefono) throws longitudTelefonoException{
        this.nombre = nombre;
        if(telefono>99999||telefono<10000){
            throw new longitudTelefonoException("debe tener 5 cifras");
        }
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return nombre +":"+ telefono;
    }
    
    
}
