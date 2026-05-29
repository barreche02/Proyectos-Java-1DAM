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
public class ahorcado {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        char[]array={'a','r','b','o','l'};
        char letra=' ';
        char[]ahorcado={'_','_','_','_','_'};
        int cont=0;
        for (int i = 0; i < 8; i++) {
            System.out.println(" introduce una letra ");
            letra=teclado.next().charAt(0);
            for (int j = 0; j < array.length; j++) {
                if(letra==array[j]){
                    ahorcado[j]=letra;
                    cont++;
                    array[j]=' ';
                }                
            }
            if(cont==array.length){
                i=8;
                System.out.println("has ganado");
            }
            for (int z = 0; z < array.length; z++) {
                System.out.print(ahorcado[z]);               
            }
            
        }
        if(cont<array.length){
            System.out.println("has perdido");
        }
    }
    
}
