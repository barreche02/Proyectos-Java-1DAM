/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package biblioteca;

/**
 *
 * @author mnedac
 */
public class Biblioteca {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Libro l1 = new Libro("El cipote de Quijote", 1);
        Libro l2 = new Libro("Sancho el del culo ancho", 2);
        Biblio b = new Biblio("biblioteta");
        b.meterLibro(l1);
        b.meterLibro(l2);
        System.out.println(b);
    }
    
}
