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
public class alturasTeclado {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("introduce el tamaño del array");
        int tamaño=teclado.nextInt();
        System.out.println("");
        double[] arrayaltura = new double[3];
        for (int i = 0; i < arrayaltura.length; i++) {
            System.out.println("introduce el valor de la posicion: " + i);
            arrayaltura[i] = teclado.nextDouble();
        }

        for (int i = arrayaltura.length-1; i > -1; i--) {
            System.out.print(arrayaltura[i] + " ");
        }
    }

}
