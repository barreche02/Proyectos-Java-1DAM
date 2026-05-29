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
public class dollar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        double euro;
        double dollar;
        Scanner teclado = new Scanner(System.in);
        System.out.println("introduce la cant en euros");
        euro = teclado.nextDouble();
        dollar = euro * 1.16;
        System.out.println("en dollar son "+ dollar);
    }
    
}
