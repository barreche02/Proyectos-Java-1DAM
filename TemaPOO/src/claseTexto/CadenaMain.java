/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package claseTexto;

/**
 *
 * @author mnedac
 */
public class CadenaMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Texto cadena = new Texto(5);
        cadena.insertarPrimero("aa");
        cadena.mostrar();
        cadena.insertarFinal("bbb");
        cadena.mostrar();
        cadena.insertarPrimero("cc");
        System.out.println(cadena.numeroVocal());
    }
    
}
