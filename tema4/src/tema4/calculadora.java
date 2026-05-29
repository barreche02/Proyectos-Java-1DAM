/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema4;

import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class calculadora {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String resp;
        do{
        System.out.println("introduce num1");
        int num1=sc.nextInt();
        System.out.println("introduce num2");
        int num2=sc.nextInt();
        System.out.println("operacion: suma  resta  multiplicacion  division  potencia  salir");
        resp=sc.next();
        switch(resp){
            case "suma":
                System.out.println("la suma es "+ suma(num1,num2));
                break;
            case "resta":
                System.out.println("la resta es "+ resta(num1,num2));
                break;
            case "multiplicacion":
                System.out.println("la multiplicacion es "+multiplicacion(num1,num2));
                break; 
            case "division":
                System.out.println("la division es "+ division(num1,num2));
                break;
            case "potencia":
                System.out.println("la potencia es "+ potencia(num1,num2));
                break;
            case "salir":
                System.out.println("has salido");          
        }
        }while(!resp.equals("salir"));
    }

    private static int suma(int num1, int num2) {
        int num3 =num1+num2;
        return num3;
    }

    private static int resta(int num1, int num2) {
        int num3 =num1-num2;
        return num3;
    }

    private static int multiplicacion(int num1, int num2) {
        int num3=num1*num2;
        return num3;
    }

    private static int division(int num1, int num2) {
        int num3=(int)num1/num2;
        return num3;
    }

    private static int potencia(int num1, int num2) {
        int num3= (int) Math.pow(num1, num2);
        return num3;
    }
    
    
}
