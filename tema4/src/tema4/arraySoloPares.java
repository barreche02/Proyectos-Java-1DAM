/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema4;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class arraySoloPares {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[]array=new  int [6];
        int conti=0;
        int contp=0;
        int num=0;
        boolean salir=true;
        do{
         System.out.println("introduce un numero");
         num=sc.nextInt();
            if(num%2==0){
                array[conti]=num;
                contp++;
            }else{
                conti++;
            }
            if(contp==6){
                salir=false;
            }
        }while(salir);
        System.out.println("el array de pares es: "+ Arrays.toString(array));
        System.out.println("has puesto "+ conti+" impares");
    }
    
}
