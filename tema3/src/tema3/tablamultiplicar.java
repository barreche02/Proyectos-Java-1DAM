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
public class tablamultiplicar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    int num;
     do{
     System.out.println("un numero");
    num = teclado.nextInt(); 
    }while(num<1||num>10);
     
     /*
     int a=1;
     while(a<11){
         System.out.println(num+"X"+a+" = "+num*a); 
         a++;
     }
*///resuelvo con for
     for(int i=1;i<11;i++){
       System.out.println(num+"X"+i+" = "+num*i);   
       
     }
    }
    
}
