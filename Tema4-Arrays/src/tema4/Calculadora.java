package tema4;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Calculadora {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String resp;
        do{
        System.out.println("Introduce el primer número");
        int num1=leerEntero(sc);
        System.out.println("Introduce el segundo número");
        int num2=leerEntero(sc);
        System.out.println("Escribe la operación: suma  resta  multiplicacion  division  potencia  salir");
        resp=sc.next();
        switch(resp){
            case "suma":
                System.out.println("La suma es "+ suma(num1,num2));
                break;
            case "resta":
                System.out.println("La resta es "+ resta(num1,num2));
                break;
            case "multiplicacion":
                System.out.println("La multiplicación es "+multiplicacion(num1,num2));
                break; 
            case "division":
                System.out.println("La división es "+ division(num1,num2));
                break;
            case "potencia":
                System.out.println("La potencia es "+ potencia(num1,num2));
                break;
            case "salir":
                System.out.println("Has salido");          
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
    
    

    // Pide un número entero y no deja seguir hasta que se escriba uno válido
    private static int leerEntero(Scanner sc) {
        while (true) {
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Eso no es un número. Prueba otra vez:");
                sc.next();
            }
        }
    }
}
