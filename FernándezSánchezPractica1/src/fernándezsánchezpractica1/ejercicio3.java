/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fernándezsánchezpractica1;

import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class ejercicio3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        char resp='a';
        do{
            System.out.println("elige cara(c) o cruz(x)"); 
            resp = teclado.next().charAt(0);
            if(resp=='c'){
              int moneda = (int)(Math.random()*2+1);
                
              if(moneda==1){
                  System.out.println("la maquina elige su jugada");
                  System.out.println("c");
                  System.out.println("has perdido"); 
              }else{
                  System.out.println("la maquina elige su jugada");
                  System.out.println("x");
                  System.out.println("has ganado");
            }
            }else if(resp=='x'){
                int moneda = (int)(Math.random()*2+1);
               if(moneda==2){
                  System.out.println("la maquina elige su jugada");
                   System.out.println("c");
                  System.out.println("has ganado"); 
              }else{
                  System.out.println("la maquina elige su jugada");
                  System.out.println("x");
                  System.out.println("has perdido");
            }
            }
            if(resp!='c'&&resp!='x'){
                System.out.println("respuesta invalida");
            }
        }while(resp!='c'&&resp!='x');
    }
    
}
