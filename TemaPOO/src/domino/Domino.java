/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package domino;

/**
 *
 * @author mnedac
 */
public class Domino {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Ficha f1 = new Ficha(2,6);
        Ficha f2 = new Ficha(1,3);
        Ficha f3 = new Ficha (3,2);
        boolean siPuedo = f1.unir(f2);
        System.out.println(siPuedo);
        f2.reverso();
        f2.mostrar();
             
    }
    
}
