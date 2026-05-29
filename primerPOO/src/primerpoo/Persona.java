/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package primerpoo;

/**
 *
 * @author mnedac
 */
public class Persona {
    //atributos/campos
    String nombre;
    int edad = 18;
    String dni;
    boolean fumador;
    char genero;
    
    //metodos/funciones
    void comer(){
        System.out.println("comiendo");
    }
    
    void dormir(){
        System.out.println("durmiendo");
    }
    
    int dimeEdad(){
        return edad;
    }
    
}
