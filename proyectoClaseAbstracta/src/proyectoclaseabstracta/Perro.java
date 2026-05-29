/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoclaseabstracta;

/**
 *
 * @author mnedac
 */
public class Perro extends Animal{

    public Perro(String nombre, int patas) {
        super(nombre, patas);
    }

    @Override
    public void comer() {
        System.out.println("come perro de perro");
    }
    
}
