package tema3;

import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class AdivinaLetra {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int num=(int)(Math.random()*26+97);
        char letra=(char)num;
        System.out.println(letra);       
        for (int i = 0; i < 10; i++) {
            System.out.println("Adivina la letra");
            char letra2 = teclado.next().charAt(0);
            if (letra==letra2) {
                System.out.println("¡Has acertado!");
                i=200;
            }else{
                System.out.println("Has fallado");
            }
        }
        System.out.println("Fin del juego");
    }
    
}
