package tema4;

import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class practica1B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ptos1=0, ptos2=0, ptos3=0;
        int resp=0;
        System.out.println("Bienvenido a los juegos de matrices");
        System.out.println("Introduce tu nombre");
        String nombre =sc.next();
        do{
         System.out.println("1. BuscaMedac  2. MemoryPez  3. Sudoku (sin terminar)  4. Puntuaciones (sin terminar)  5. Salir");
        resp =sc.nextInt();
        switch  (resp){
            case 1:
                ptos1 = buscaMedac();
                break;
            case 2:
                ptos2= memoryPez();
                break;
            case 3:
                ptos3= sugoku();
                break;
            case 4:
                System.out.println(puntuaciones(ptos1,ptos2,ptos3));
                break;
            case 5:
                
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
        Scanner sc = new Scanner(System.in);
        char [][]tablero=new char[3][3];
        char [][]tablero1={{'_','_','_'},{'_','_','_'},{'_','_','_'}};
        rellenar(tablero);
        int turnos=0;
        do{
            mostrar(tablero1);
            System.out.println("Introduce una coordenada");  
            int fila=sc.nextInt();
            int col=sc.nextInt();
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
        Scanner sc = new Scanner(System.in);
        int[][] tablero={{2,5,1},{4,3,2},{5,1,4}};
        int[][] tablero1=new int [3][3];
        //mostrar1(tablero);System.out.println("");
        do{
            mostrar1(tablero1);
            System.out.println("Primera coordenada");
            int fila1=sc.nextInt();
            int col1=sc.nextInt();
            System.out.println("Segunda coordenada");
            int fila2=sc.nextInt();
            int col2=sc.nextInt();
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

    private static int sugoku() {
        throw new UnsupportedOperationException("Este juego todavía no está hecho"); // Pendiente
    }

    private static boolean puntuaciones(int ptos1, int ptos2, int ptos3) {
        throw new UnsupportedOperationException("Este juego todavía no está hecho"); // Pendiente
    }

    private static void mostrar1(int[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                System.out.print(tablero[i][j]+" ");
            }
            System.out.println(" ");
        }
    }
    
}
