package laberinto;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Laberinto {

    public static void main(String[] args) {
        char[][]laberinto=new char[10][10];
        rellenar(laberinto);
        //mostrar(laberinto);
        jugar(laberinto);
    }

    private static void rellenar(char[][] laberinto) {
        
        for (int i = 0; i < laberinto.length; i++) {
         Arrays.fill(laberinto[i], 'X');   
        }
        for (int i = 1; i < 4; i++) {
            laberinto[0][i]=' ';
        }
        for (int i = 1; i < 7; i++) {
            laberinto[i][3]=' ';
        }
        for (int i = 4; i < 7; i++) {
            laberinto[6][i]=' ';
        }
        for (int i = 6; i < 10; i++) {
            laberinto[i][6]=' ';
        }
        for (int i = 7; i < 10; i++) {
            laberinto[9][i]=' ';
        }
        laberinto[0][0]='o';
    }

    private static void mostrar(char[][] laberinto) {
        for (int i = 0; i < laberinto.length; i++) {
            System.out.println(Arrays.toString(laberinto[i]));
        }
    }

    private static void jugar(char[][] laberinto) {
        Scanner sc = new Scanner(System.in);
        int fila=0, col=0;
        int choques=0;
        boolean salido=false;
        do{
            mostrar(laberinto);
            System.out.println("1. Derecha  2. Izquierda  3. Arriba  4. Abajo");
            int resp=leerEntero(sc);
            // Cuánto cambian la fila y la columna según la dirección elegida
            int df=0, dc=0;
            switch(resp){
                case 1: dc=1; break;
                case 2: dc=-1; break;
                case 3: df=-1; break;
                case 4: df=1; break;
                default:
                    System.out.println("Opción no válida");
                    continue;
            }
            if(fila==9&&col==9&&resp==4){
                salido=true;
            }else if(sePuedeMover(laberinto, fila+df, col+dc)){
                laberinto[fila][col]=' ';
                fila+=df;
                col+=dc;
                laberinto[fila][col]='o';
            }else{
                System.out.println("¡Te has chocado con la pared!");
                choques++;
            }
        }while(choques<5&&!salido);
        if(salido){
            System.out.println("¡Has ganado!");
        }else{
            System.out.println("Has perdido");
        }
    }

    // Se puede pasar a una casilla si está dentro del tablero y es un pasillo
    private static boolean sePuedeMover(char[][] laberinto, int fila, int col) {
        return fila>=0&&fila<laberinto.length&&col>=0&&col<laberinto[0].length&&laberinto[fila][col]==' ';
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
