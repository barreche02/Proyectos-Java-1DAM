package tema3;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class NumeroSecreto {

    public static void main(String[] args) {
    int dado = (int) (Math.random()*100+1);
    Scanner teclado = new Scanner(System.in);
      System.out.print("Adivina el número: ");
    int resp = leerEntero(teclado);
    if (resp==dado){
        System.out.println("¡Has acertado!");
    }else{
        while(resp!=dado&&resp>0){
            if(resp<dado){
                System.out.println("Es mayor que tu número");
                System.out.print("Adivina el número: ");
                   resp = leerEntero(teclado);
            }else if(resp>dado){
                System.out.println("Es menor que tu número");
                System.out.print("Adivina el número: ");
                    resp = leerEntero(teclado);
            }else if(resp<0){
                System.out.println("Fin del juego");
            }
        }
        if(resp==dado){
         System.out.println("¡Has acertado!");
        }else{
            System.out.println("Has perdido. El número era "+ dado);
        }
    }
    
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
