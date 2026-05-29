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
public class arrayAleatorio {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int cont=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("intoduce tamaño");
        int size =sc.nextInt();
        int[]array= new int[size];
        for (int i = 0; i < array.length; i++) {
            array[i]=(int)(Math.random()*9+1);
        }
        mostrar(array);
        for (int i = 0; i < array.length; i++) {
           int num=(int) (array[i]*Math.pow(10,(array.length-i-1)));
           cont=cont+num;
        }
        System.out.println(cont);
    }

    private static void mostrar(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
        }
                
    }
    
}
