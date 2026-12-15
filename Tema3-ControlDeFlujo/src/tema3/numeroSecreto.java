package tema3;

import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class numeroSecreto {
    public static void main(String[] args) {
    int dado = (int) (Math.random()*100+1);
    Scanner teclado = new Scanner(System.in);
      System.out.print("Adivina el número: ");
    int resp = teclado.nextInt();
    if (resp==dado){
        System.out.println("¡Has acertado!");
    }else{
        while(resp!=dado&&resp>0){
            if(resp<dado){
                System.out.println("Es mayor que tu número");
                System.out.print("Adivina el número: ");
                   resp = teclado.nextInt();
            }else if(resp>dado){
                System.out.println("Es menor que tu número");
                System.out.print("Adivina el número: ");
                    resp = teclado.nextInt();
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
    
}
