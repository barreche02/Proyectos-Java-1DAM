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
public class cuentaNºNegPos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    int num=0, contador=0, pos=0, neg=0, par=0, impar=0;
    System.out.println("dame un numero");
     num = teclado.nextInt(); 
    while(num!=0){
       contador++;
     if (num>0){
         pos++;
     }else{
         neg++;
     }
     if (num%2==0){
         par++;
     }else{
         impar++;
     }
     System.out.println("dame un numero");
     num = teclado.nextInt(); 
    }
        System.out.println("num totales:"+ contador);
        System.out.println("num pos:"+pos);
        System.out.println("num neg:"+neg);
        System.out.println("num par: "+ par);
        System.out.println("num impar: "+impar);
  }
   
}
