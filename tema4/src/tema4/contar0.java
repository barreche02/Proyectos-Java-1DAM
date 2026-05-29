/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema4;

/**
 *
 * @author mnedac
 */
public class contar0 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[]array={7,0,3,4,0};
        mostrar(array);
        contarCeros(array);
    }

    private static void mostrar(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
        }
    }

    private static void contarCeros(int[] array) {
        int cont=0;
        for (int i = 0; i < array.length; i++) {
            if(array[i]==0){
                cont++;               
            }           
        }
        System.out.println("hay "+ cont +" ceros");
    }
    
}
