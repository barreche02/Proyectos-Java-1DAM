/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectoclaseabstracta;

/**
 *
 * @author mnedac
 */
public class ProyectoClaseAbstracta {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Animal a = new Animal("nombre", 4);
        Perro p = new Perro("perro",4);
        Gato g = new Gato("gato",4);
        p.comer();
        g.dormir();
        System.out.println(p);
        Animal[]animales={p,g};
    }
    
}
