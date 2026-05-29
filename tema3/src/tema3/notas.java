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
public class notas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner teclado = new Scanner(System.in);
       int nota=0;
       boolean suspenso = false;
        for (int i = 1; i < 6; i++) {
          System.out.println("introduce nota "+i);
         nota = teclado.nextInt();
         if(nota<5){
           suspenso=true;
         }
        }
        if(suspenso){
            System.out.println("suspenso");
        }else{
            System.out.println("aprobado");
        }
        
    }
    
}
