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
public class Tema3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /*int num = 5;
        if(num==5){
            System.out.println("el numero es "+ num);
        }else{
            System.out.println("el numero no es 5");
        }
*/
        
        //introduce un numero  y veo si es par o impar
        Scanner teclado = new Scanner(System.in);
       System.out.println("introduce el numero");
        int num = teclado.nextInt();
        if (num%2==0){
            System.out.println("es par");   
        }else{
            System.out.println("es impar");
        }
        
        

    }
    
}
