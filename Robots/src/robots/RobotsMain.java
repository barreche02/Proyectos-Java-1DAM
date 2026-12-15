package robots;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class RobotsMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el tamaño del tablero");
        int size = sc.nextInt();
        int resp;
        char[][]tablero = new char [size][size];
        rellenar(tablero);
        Barrer r = new Barrer(20,"rumba");
        Fregar f = new Fregar(10,"frego");
        Robot[]array={r,f};
        for (int i = 0; i < array.length; i++) {
            if(array[i] instanceof Barrer){
                ((Barrer)array[i]).clean();
            }else{
                ((Fregar)array[i]).cleanFregar();
            }
        }
        do{
            System.out.println("1. Barrer  2. Fregar  3. Mostrar el tablero  4. Mostrar el estado de los robots  5. Salir");
            resp=sc.nextInt();
            switch(resp){
                case 1:
                    r.ejecutar(tablero);
                break;
                case 2:
                    f.ejecutar(tablero);
                break;
                case 3:
                    for (int i = 0; i < tablero.length; i++) {
                        System.out.println(Arrays.toString(tablero[i]));
                    }
                break;
                case 4:
                    System.out.println(r);
                    System.out.println(f);
            }
            
        }while(resp!=5);
    }

    private static void rellenar(char[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                tablero[i][j]='_';
            }
        }
    }
    
    
}
