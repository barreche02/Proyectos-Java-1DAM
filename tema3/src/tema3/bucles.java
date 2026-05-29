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
public class bucles {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    /*
    Scanner teclado = new Scanner(System.in);
     System.out.print("Introduce el valor de a: ");
    int a = teclado.nextInt();
    int b = a + 11;
      while(a<b){
        System.out.println(a);
        a++;    
        
      }
  
    Scanner teclado = new Scanner(System.in);
      System.out.print("Introduce el valor de a: ");
    int a = teclado.nextInt();
     while(a!=0){
            System.out.println("el cuadrado es: "+ Math.pow(a, 2));
        if(a%2==0){
            System.out.println("es par");
        }else{
            System.out.println("es impar");
        }
        if(a>0){
            System.out.println("es positivo");
        }else{
            System.out.println("es negativo");            
        }
        System.out.print("Introduce el valor de a: ");
           a = teclado.nextInt();
    }
        System.out.println("final");
*/
    Scanner teclado = new Scanner(System.in);
      System.out.print("quieres jugar? ");
    boolean resp = teclado.nextBoolean();
    while(resp){
      System.out.println("adivina el numero del 1 al 6");
    int num = teclado.nextInt();
     int dado = (int) (Math.random()*6+1);
        System.out.println("ha salido: "+ dado);
    if(dado==num){
        System.out.println("has ganado");
    }else{
        System.out.println("has perdido");
    }
        System.out.println("quieres volver a jugar?");
        resp = teclado.nextBoolean();
    }  
        System.out.println("adios");
  }   
}
