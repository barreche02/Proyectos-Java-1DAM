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
public class metodo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("intoduce tamaño");
        int size =sc.nextInt();
        int[]array= new int[size];
        rellenar(array);
        mostrar(array);
        array[0]=4;
        System.out.println(" ");
        mostrar(array);
    }

    private static void rellenar(int[] array) {
       Scanner sc=new Scanner(System.in); 
        for (int i = 0; i < array.length; i++) {
            System.out.println("introduce valor");
            array[i]=sc.nextInt();
        }
        
    }

    private static void mostrar(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
        }
    }
    
}
