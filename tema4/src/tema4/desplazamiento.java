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
public class desplazamiento {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);    
        System.out.println("introduce el tamaño del array");
        int tamaño=teclado.nextInt();
        int[] array = new int[tamaño];
        int pos=0;
        for (int i = 0; i < array.length; i++) {
            System.out.println("introduce el valor de la pos "+ i);
             array[i]=teclado.nextInt();
        }       
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");           
        }     
        System.out.println("que posicion quieres eliminar?");
        pos=teclado.nextInt();
        while(pos>=0&&pos<array.length){
            for (int i = pos; i < array.length-1; i++) {
                array[i]=array[i+1];              
            }
            array[array.length-1]=0;
            for (int i = 0; i<array.length; i++) {
                System.out.print(array[i]+" ");
            }
           System.out.println("que posicion quieres eliminar?");
           pos=teclado.nextInt();
        }
        
    
}
}