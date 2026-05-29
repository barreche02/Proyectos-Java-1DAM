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
public class arraysuma {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
       double suma=0;
       double ceros=0;
       double pos=0;
        double[] arraynum = new double[10];
        for (int i = 0; i < arraynum.length; i++) {
            System.out.println("introduce el valor de la posicion: " + i);
            arraynum[i] = teclado.nextDouble();
        }

        for (int i = arraynum.length-1; i > -1; i--) {
            if(arraynum[i]==0){
                ceros++;
            }
            if(arraynum[i]>0){
                pos++;
            }
            suma=suma+arraynum[i];
        }
        double neg=arraynum.length-pos;
        System.out.println("la suma es: "+ suma );
        System.out.println("hay "+ ceros+ " ceros");
        System.out.println("hay "+pos+"num positivos");
        System.out.println("hay "+neg+"num negativos");
    }
    }
    

