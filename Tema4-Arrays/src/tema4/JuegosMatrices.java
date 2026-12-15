package tema4;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class JuegosMatrices {
    // Un solo Scanner para todo el programa: si cada juego abre el suyo, se pierden datos del teclado
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int ptos1=0, ptos2=0, ptos3=0;
        int resp=0;
        System.out.println("Bienvenido a los juegos de matrices");
        System.out.println("Introduce tu nombre");
        String nombre =sc.next();
        do{
         System.out.println("1. BuscaMedac  2. MemoryPez  3. Sudoku  4. Puntuaciones  5. Salir");
        resp =leerEntero(sc);
        switch  (resp){
            case 1:
                ptos1 = buscaMedac();
                break;
            case 2:
                ptos2= memoryPez();
                break;
            case 3:
                ptos3= sudoku();
                break;
            case 4:
                System.out.println(puntuaciones(nombre,ptos1,ptos2,ptos3));
                break;
            case 5:
                System.out.println("¡Hasta luego, "+nombre+"!");
                break;
        }   
        }while(resp!=5);     
 } 
    
    private static void rellenar(char [][] tablero1) {
        int randomf=0, randomc=0;
        for (int i = 0; i < tablero1.length; i++) {
            for (int j = 0; j < tablero1[0].length; j++) {
                tablero1[i][j]='_';
            }
      }
        randomf=(int)(Math.random()*3);
        randomc=(int)(Math.random()*3);
        tablero1[randomf][randomc]='B';
        do{
        randomf=(int)(Math.random()*3);
        randomc=(int)(Math.random()*3);   
        }while(tablero1[randomf][randomc]=='B');
        tablero1[randomf][randomc]='B';
    }

    private static void mostrar(char [][] tablero1) {
        for (int i = 0; i < tablero1.length; i++) {
            for (int j = 0; j < tablero1[0].length; j++) {
                System.out.print(tablero1[i][j]+" ");
            }
            System.out.println(" ");
        }
    }

    private static int buscaMedac() {
        int ptos1 =5;
        char [][]tablero=new char[3][3];
        char [][]tablero1={{'_','_','_'},{'_','_','_'},{'_','_','_'}};
        rellenar(tablero);
        int turnos=0;
        do{
            mostrar(tablero1);
            System.out.println("Introduce una coordenada");  
            int fila=leerEntero(sc);
            int col=leerEntero(sc);
            if(!dentro(fila,col)){
                System.out.println("Esa casilla no existe: usa números del 0 al 2");
                continue;
            }
            if(tablero1[fila][col]=='X'){
                System.out.println("Esa casilla ya la habías destapado");
                continue;
            }
            if(tablero[fila][col]=='B'){
                System.out.println("¡Bomba!");
                mostrar(tablero);
                turnos=3;
                ptos1=-2;
            }else{
                tablero1[fila][col]='X';
                turnos++;
            }
        }while(turnos<3);
        System.out.println("Has sumado "+ ptos1+ " puntos");
        return(ptos1);
    }

    private static int memoryPez() {
        int ptos2=-2;
        int turnos=0, cont=0;
        int[][] tablero={{2,5,1},{4,3,2},{5,1,4}};
        int[][] tablero1=new int [3][3];
        //mostrar1(tablero);System.out.println("");
        do{
            mostrar1(tablero1);
            System.out.println("Primera coordenada");
            int fila1=leerEntero(sc);
            int col1=leerEntero(sc);
            System.out.println("Segunda coordenada");
            int fila2=leerEntero(sc);
            int col2=leerEntero(sc);
            if(!dentro(fila1,col1)||!dentro(fila2,col2)){
                System.out.println("Esa casilla no existe: usa números del 0 al 2");
                continue;
            }
            if((fila1==fila2&&col1==col2)||tablero1[fila1][col1]!=0||tablero1[fila2][col2]!=0){
                System.out.println("Elige dos casillas distintas que no estén destapadas");
                continue;
            }
            if(tablero[fila1][col1]==tablero[fila2][col2]){
               cont++;
               tablero1[fila1][col1]=tablero[fila1][col1];
               tablero1[fila2][col2]=tablero[fila2][col2];
            }else{
                System.out.println("No coinciden");
                turnos++;
            }
            if(cont==4){
                System.out.println("¡Has ganado!");
                ptos2=5;
                turnos=8;
            }
            mostrar1(tablero1);
        }while(turnos<6);
        if(turnos==6){
            System.out.println("Has perdido");
        }
        return(ptos2);
        
    }

    // Sudoku de 4x4: en cada fila, columna y cuadrado de 2x2 van los números del 1 al 4.
    // Los 0 son los huecos que tiene que rellenar el jugador. Con 3 fallos, pierde.
    private static int sudoku() {
        int[][] solucion={{1,2,3,4},{3,4,1,2},{2,1,4,3},{4,3,2,1}};
        int[][] tablero={{1,0,3,0},{0,4,0,2},{2,0,4,0},{0,3,0,1}};
        int fallos=0;
        while(fallos<3&&!completo(tablero)){
            mostrar1(tablero);
            System.out.println("Fila (0-3), columna (0-3) y número (1-4):");
            int fila=leerEntero(sc);
            int col=leerEntero(sc);
            int num=leerEntero(sc);
            if(fila<0||fila>3||col<0||col>3||num<1||num>4){
                System.out.println("Valores fuera de rango");
            }else if(tablero[fila][col]!=0){
                System.out.println("Esa casilla ya está rellena");
            }else if(solucion[fila][col]==num){
                tablero[fila][col]=num;
                System.out.println("¡Correcto!");
            }else{
                fallos++;
                System.out.println("Ese número no va ahí. Fallos: "+fallos+" de 3");
            }
        }
        if(completo(tablero)){
            mostrar1(tablero);
            System.out.println("¡Has resuelto el sudoku!");
            System.out.println("Has sumado 5 puntos");
            return 5;
        }
        System.out.println("Has perdido");
        return -2;
    }

    private static boolean completo(int[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                if(tablero[i][j]==0){
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean dentro(int fila, int col) {
        return fila>=0&&fila<3&&col>=0&&col<3;
    }

    private static String puntuaciones(String nombre, int ptos1, int ptos2, int ptos3) {
        return "Puntuaciones de "+nombre+"\n"
                + "  BuscaMedac: "+ptos1+"\n"
                + "  MemoryPez:  "+ptos2+"\n"
                + "  Sudoku:     "+ptos3+"\n"
                + "  Total:      "+(ptos1+ptos2+ptos3);
    }

    private static void mostrar1(int[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                System.out.print(tablero[i][j]+" ");
            }
            System.out.println(" ");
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
