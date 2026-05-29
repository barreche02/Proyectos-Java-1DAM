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
public class numeroSecreto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    int dado = (int) (Math.random()*100+1);
    Scanner teclado = new Scanner(System.in);
      System.out.print("adivina el numero ");
    int resp = teclado.nextInt();
    if (resp==dado){
        System.out.println("has acertado");
    }else{
        while(resp!=dado&&resp>0){
            if(resp<dado){
                System.out.println("es mayor que tu numero");
                System.out.print("adivina el numero ");
                   resp = teclado.nextInt();
            }else if(resp>dado){
                System.out.println("es menor que tu numero");
                System.out.print("adivina el numero ");
                    resp = teclado.nextInt();
            }else if(resp<0){
                System.out.println("fin");
            }
        }
        if(resp==dado){
         System.out.println("has acertado");
        }else{
            System.out.println("has perdido, el numero era "+ dado);
        }
    }
    
    }
    
}
