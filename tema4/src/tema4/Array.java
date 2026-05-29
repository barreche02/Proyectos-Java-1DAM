/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema4;

/**
 *
 * @author mnedac
 */
public class Array {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        double []arraylibros={2.5,3.3,4.3,2.9};
        for (int i = 0; i < arraylibros.length ; i++) {
           System.out.print(arraylibros[i]+" ");            
        }
        System.out.println(" ");
        arraylibros[0]=4.1;
        for (int i = 0; i < arraylibros.length ; i++) {
           System.out.print(arraylibros[i]+" "); 
        }
        
        double[] arrayaltura=new double[3];
        arrayaltura[0]=1.7;
        arrayaltura[1]=1.8;
        arrayaltura[2]=1.75;
        System.out.println(" ");
        for (int j = 0; j < arrayaltura.length; j++) {
            System.out.print(arrayaltura[j]+" ");
        }
        
        
    }
    
}
