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
public class AdivinaLetra {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int num=(int)(Math.random()*26+97);
        char letra=(char)num;
        System.out.println(letra);       
        for (int i = 0; i < 10; i++) {
            System.out.println("adivina la letra");
            char letra2 = teclado.next().charAt(0);
            if (letra==letra2) {
                System.out.println("has acertado");
                i=200;
            }else{
                System.out.println("has fallado");
            }
        }
        System.out.println("fin");
    }
    
}
