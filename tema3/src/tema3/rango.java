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
public class rango {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /*
    Scanner teclado = new Scanner(System.in);
     System.out.println("dame el valor minimo");
    int min = teclado.nextInt();
     System.out.println("dame el valor maximo");
    int max = teclado.nextInt();
     System.out.println("dame un numero");
    int num = teclado.nextInt();
    while(num<min||num>max){
        System.out.println("fuera de rango");
        System.out.println("introduce otro numero");
        num = teclado.nextInt();
    }
        System.out.println("el numero esta dentro de rango");
        
      */
    Scanner teclado = new Scanner(System.in);
     System.out.println("dame el valor minimo");
    int min = teclado.nextInt();
     System.out.println("dame el valor maximo");
    int max = teclado.nextInt();
    int num=0;
    do{
     System.out.println("dame un numero");
    num = teclado.nextInt();
    }while(num<min||num>max);
       System.out.println("el numero esta dentro de rango");
        
    }
    
}
