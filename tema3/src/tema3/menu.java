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
public class menu {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int resp=0;
        do{
       System.out.println("1.Jugar  2.Ajustes  3.Salir");      
       resp =teclado.nextInt();
            if (resp==1){
                System.out.println("jugando");
            }else if(resp==2){
                System.out.println("ajustes");
            }
      }while(resp!=3);
        System.out.println("fin");
    }
    
}
