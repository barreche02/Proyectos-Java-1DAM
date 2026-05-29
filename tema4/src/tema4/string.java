/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema4;

import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class string {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String palabra="hola";    
        System.out.println("palabra: "+palabra);
        String palabra2="hola";
        if(palabra.equals(palabra2)){
            System.out.println("son iguales");
        }else{
            System.out.println("no son iguales");
        }
        System.out.println("la longitud de la palabra es: "+palabra.length());
        System.out.println(palabra.charAt(3));
        
        System.out.println("introduce nombre");
        String nombre = sc.next();
        String apellido="perez";
        nombre=(nombre+" "+apellido);
        System.out.println(nombre);
    }
    
}
