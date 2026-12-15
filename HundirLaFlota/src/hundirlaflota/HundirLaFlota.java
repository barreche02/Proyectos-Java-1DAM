package hundirlaflota;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class HundirLaFlota {

    public static void main(String[] args) {
        char[][]tablero=new char[10][10];
        rellenar(tablero);
        //mostrar(tablero);
        //System.out.println(" ");
        System.out.println("L: lancha (1 casilla)");
        System.out.println("S: submarino (2 casillas)");
        System.out.println("B: buque (3 casillas)");
        System.out.println("P: portaaviones (4 casillas)");
        char[][]vacio=new char[10][10];
        rellenar1(vacio);
        jugar(tablero,vacio);
    }
    
    
    private static void rellenar(char[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            Arrays.fill(tablero[i], 'A');
        }
        colocarBarco(tablero, 'L', 1);
        colocarBarco(tablero, 'S', 2);
        colocarBarco(tablero, 'B', 3);
        colocarBarco(tablero, 'P', 4);
    }

    // Coloca un barco en horizontal en un sitio al azar donde todas sus casillas sean agua
    private static void colocarBarco(char[][] tablero, char letra, int tamaño) {
        int fila, col;
        do{
            fila = (int) (Math.random()*tablero.length);
            col = (int) (Math.random()*(tablero[0].length-tamaño+1));
        }while(!hayAgua(tablero, fila, col, tamaño));
        for (int i = 0; i < tamaño; i++) {
            tablero[fila][col+i]=letra;
        }
    }

    private static boolean hayAgua(char[][] tablero, int fila, int col, int tamaño) {
        for (int i = 0; i < tamaño; i++) {
            if(tablero[fila][col+i]!='A'){
                return false;
            }
        }
        return true;
    }

    private static void mostrar(char[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            System.out.println(Arrays.toString(tablero[i]));
        }
    }

    private static void jugar(char[][] tablero, char[][] vacio) {
        Scanner sc = new Scanner(System.in);
        // Casillas tocadas de cada barco: lancha, submarino, buque y portaaviones
        int contL=0, contS=0, contB=0, contP=0;
        int fallos=0;
        int hundidos=0;
        do{
            mostrar(vacio);
            System.out.println("Coordenada de la columna (0-9):");
            int col=leerEntero(sc);
            System.out.println("Coordenada de la fila (0-9):");
            int fila=leerEntero(sc);
            if(fila<0||fila>9||col<0||col>9){
                System.out.println("Coordenadas fuera del tablero: usa números del 0 al 9");
                continue;
            }
            if(vacio[fila][col]!=' '){
                System.out.println("Ya habías disparado ahí");
                continue;
            }
            char letra=tablero[fila][col];
            vacio[fila][col]=letra;
            switch(letra){
                case 'A':
                    System.out.println("Agua");
                    fallos++;
                    break;
                case 'L':
                    contL++;
                    if(tocar(contL, 1)) hundidos++;
                    break;
                case 'S':
                    contS++;
                    if(tocar(contS, 2)) hundidos++;
                    break;
                case 'B':
                    contB++;
                    if(tocar(contB, 3)) hundidos++;
                    break;
                case 'P':
                    contP++;
                    if(tocar(contP, 4)) hundidos++;
                    break;
            }
        }while(fallos<15&&hundidos<4);
        if(hundidos==4){
            System.out.println("¡Has ganado!");
        }else{
            System.out.println("Has perdido");
        }
    }

    // Avisa de si el barco está tocado o hundido. Devuelve true si se ha hundido
    private static boolean tocar(int tocadas, int tamaño) {
        if(tocadas==tamaño){
            System.out.println("¡Tocado y hundido!");
            return true;
        }
        System.out.println("¡Tocado!");
        return false;
    }



    private static void rellenar1(char[][] vacio) {
        for (int i = 0; i < vacio.length; i++) {
            Arrays.fill(vacio[i], ' ');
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
