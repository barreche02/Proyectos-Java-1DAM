/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fernándezsánchezpractica1;

import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class ejercicio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int sumaClausula=0;
        int clausula=0;
        char jugMasCaro='A';
        int clausulaCaro=0;
        int clausulaprevia=0;
        
        for (int i = 0; i < 11; i++) {
            System.out.println("introduce la inicial del jugador");
            char jug = teclado.next().charAt(0);
            System.out.println("introduce el valor de su clausula");
            clausula=teclado.nextInt();
            sumaClausula=sumaClausula+clausula;           
            if(clausula>clausulaprevia){
                jugMasCaro=jug;
                clausulaCaro=clausula;
            }
            clausulaprevia=clausula;
            
        }
        System.out.println("la suma de las clausulas es: "+ sumaClausula);
        System.out.println("el jugador mas caro es: "+ jugMasCaro+" su clausula es: "+clausulaCaro);
    }
    
}
