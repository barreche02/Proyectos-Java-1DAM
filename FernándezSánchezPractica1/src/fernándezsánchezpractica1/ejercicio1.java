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
public class ejercicio1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int resp=0;
        double num1=0, num2=0;
        Scanner teclado = new Scanner(System.in);
        do{
       System.out.println("ingrese la operacion   1.suma  2.resta  3.multiplicacion  4.division  5.salir");      
       resp =teclado.nextInt();
            if (resp==1){
                System.out.println("ingrese el primer numero");
                num1 =teclado.nextDouble();
                System.out.println("ingrese el segundo numero");
                num2 =teclado.nextDouble();
                double suma = num1 + num2;
                System.out.println("el resultado es:");
                System.out.println(suma);
            }else if(resp==2){
                System.out.println("ingrese el primer numero");
                num1 =teclado.nextDouble();
                System.out.println("ingrese el segundo numero");
                num2 =teclado.nextDouble();
                double resta = num1 - num2;
                System.out.println("el resultado es:");
                System.out.println(resta);
            }else if(resp==3){
                System.out.println("ingrese el primer numero");
                num1 =teclado.nextDouble();
                System.out.println("ingrese el segundo numero");
                num2 =teclado.nextDouble();
                double multiplicacion = num1*num2;
                System.out.println("el resultado es:");
                System.out.println(multiplicacion);
            }else if(resp==4){
                System.out.println("ingrese el primer numero");
                num1 =teclado.nextDouble();
                System.out.println("ingrese el segundo numero");
                num2 =teclado.nextDouble();
                double division = num1/num2;
                System.out.println("el resultado es:");
                System.out.println(division);
            }else if(resp==5){
                System.out.println("estas seguro?");
                boolean seguro=teclado.nextBoolean();
                if(seguro){
                  resp=10;  
                }
            }
      }while(resp>0&&resp<6);
        System.out.println("fin");
    }
    
}
