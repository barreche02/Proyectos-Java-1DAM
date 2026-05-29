/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema4;

/**
 *
 * @author mnedac
 */
public class parImparArray {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[]array={-3,2,5,4,7,8,9};       
        int par=0;
        int impar=0;
        int pospar=0;
        int posimpar=0;
        mostrar(array);
        for (int i = 0; i < array.length; i++) {
            if(array[i]%2==0){
               par++;                 
            }else{
               impar++;                
            }
        }
        
        int[]arraypar= new int[par];
        int[]arrayimpar= new int[impar];
        
        for (int i = 0; i < array.length; i++) {
            if(array[i]%2==0){               
               arraypar[pospar]=array[i];   
               pospar++;
            }else{              
               arrayimpar[posimpar]=array[i];   
               posimpar++;
            }
        }
        System.out.println(" ");
        System.out.println("array par");
        mostrarpar(arraypar);
        System.out.println(" ");
        System.out.println("array impar");
        mostrarimpar(arrayimpar);
    }

    private static void mostrar(int[] array) {
         for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
        }
    }

    private static void mostrarpar(int[] arraypar) {
        for (int i = 0; i < arraypar.length; i++) {
            System.out.print(arraypar[i]+" ");
        }
    }

    private static void mostrarimpar(int[] arrayimpar) {
     for (int i = 0; i < arrayimpar.length; i++) {
            System.out.print(arrayimpar[i]+" ");
        }
    }
}   

