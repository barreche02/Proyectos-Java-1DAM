/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema3;

import java.util.Scanner;

/**
 *
 * @author mnedac
 */

public class ecu2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el valor de a: ");
        double a = sc.nextDouble();
        
        System.out.print("Introduce el valor de b: ");
        double b = sc.nextDouble();
        
        System.out.print("Introduce el valor de c: ");
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("No es una ecuación de segundo grado, porque a = 0.");
        } else {
            
            double raiz = Math.pow(b, 2) - 4 * a * c;
            
            if (raiz > 0) {
                double x1 = (-b + Math.sqrt(raiz)) / (2 * a);
                double x2 = (-b - Math.sqrt(raiz)) / (2 * a);
                System.out.println("La ecuación tiene dos solucione:");
                System.out.println("x1 = " + x1);
                System.out.println("x2 = " + x2);
            } else if (raiz == 0) {
                double x = -b / (2 * a);
                System.out.println("La ecuación tiene una única solución:");
                System.out.println("x = " + x);
            } else if(raiz<0){
                System.out.println("no tiene solución");
               
     }        
    }
   }
}
