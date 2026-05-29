/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoclaseabstracta;

/**
 *
 * @author mnedac
 */
public class Gato extends Animal{

    public Gato(String nombre, int patas) {
        super(nombre, patas);
    }

    @Override
    public void comer() {
        System.out.println("come salmon");
    }
    
}
