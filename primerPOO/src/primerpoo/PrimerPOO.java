/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package primerpoo;

/**
 *
 * @author mnedac
 */
public class PrimerPOO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Persona p1 = new Persona();
        Persona p2 = new Persona();
        p1.edad=20;
        System.out.println(p1.edad);
        p1.comer();
        System.out.println(p2.edad);
        p2.comer();

    }
    
}
