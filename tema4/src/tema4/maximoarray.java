/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema4;

/**
 *
 * @author mnedac
 */
public class maximoarray {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int[]array= new int[10];
        crear(array);
        mostrar(array);
        obtenermax(array);        
       
    }

    private static void mostrar(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
        }
    }

    private static void crear(int[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i]=(int)(Math.random()*9+1);
        }
    }

    private static void obtenermax(int[] array) {
        int max=0;
        for (int i = 0; i < array.length; i++) {
            if(array[i]>max){
                max=array[i];
            }
           
        }
         System.out.println("el maximo es: "+max);
    }
    
}
