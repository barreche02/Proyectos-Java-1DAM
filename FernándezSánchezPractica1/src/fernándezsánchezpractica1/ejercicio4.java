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
public class ejercicio4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("introduce tu año de nacimiento");
        int año=teclado.nextInt();
        int edad = 2025-año;
        if(edad>=18){
            System.out.println("eres apto para votar, tienes "+ edad+" años en 2025");
        }else{
            System.out.println("no eres apto para votar, tienes "+ edad+" años en 2025");
        }
    }
    
}
