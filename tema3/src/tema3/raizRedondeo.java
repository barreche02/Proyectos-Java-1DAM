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
public class raizRedondeo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     Scanner teclado = new Scanner(System.in);    
    System.out.println("dame un numero entero y positivo");
     int num = teclado.nextInt(); 
     int a=0;
     int raiz=0;
        for (int i = 0; (i*i)<=num; i++){ 
                raiz=i;           
        }
        System.out.println("la raiz aprox es "+raiz);
    }
    
}
