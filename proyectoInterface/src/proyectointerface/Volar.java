/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package proyectointerface;

/**
 *
 * @author mnedac
 */
public interface Volar {
    int gravedad = 8;
    
    public void planear();
    
    default void prueba(){
        System.out.println("prueba");
    }
}
