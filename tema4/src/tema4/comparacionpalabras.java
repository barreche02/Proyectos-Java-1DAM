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
public class comparacionpalabras {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("introduce la palabra 1");
         String palabra = sc.next();
         System.out.println("introduce la palabra 2");
         String palabra2 = sc.next();
         if(palabra.length()>palabra2.length()){
             System.out.println("la palabra 1 es mas larga");
         }else if(palabra2.length()>palabra.length()){
             System.out.println("la segunda es mas larga");
         }else{
             System.out.println("son iguales");
         }
             
    }
    
}
