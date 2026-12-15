package hundirlaflota;

import java.util.Arrays;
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
        int fila = (int) (Math.random()*10);
        int col = (int) (Math.random()*10);
        tablero[fila][col]='L';     
        do{
        fila = (int) (Math.random()*9);
        col = (int) (Math.random()*9);   
        }while(!(tablero[fila][col]=='A'&&tablero[fila][col+1]=='A'));
        tablero[fila][col]='S'; 
        tablero[fila][col+1]='S'; 
        do{
        fila = (int) (Math.random()*8);
        col = (int) (Math.random()*8);   
        }while(!(tablero[fila][col]=='A'&&tablero[fila][col+1]=='A'&&tablero[fila][col+2]=='A'));
        tablero[fila][col]='B'; 
        tablero[fila][col+1]='B'; 
        tablero[fila][col+2]='B'; 
        do{
        fila = (int) (Math.random()*7);
        col = (int) (Math.random()*7);   
        }while(!(tablero[fila][col]=='A'&&tablero[fila][col+1]=='A'&&tablero[fila][col+2]=='A'&&tablero[fila][col+3]=='A'));
        for (int i = 0; i < 4; i++) {
        tablero[fila][col+i]='P';
        }
    }

    private static void mostrar(char[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            System.out.println(Arrays.toString(tablero[i]));
        }
    }

    private static void jugar(char[][] tablero, char[][] vacio) {
        Scanner sc = new Scanner(System.in);
        int fila=0,col=0;
        int contS=0;
        int contB=0;
        int contP=0;
        int turnos=0;
        int cont=0;
        do{
        mostrar(vacio);
        System.out.println("Coordenada de la columna (0-9):");
        col=sc.nextInt();
        System.out.println("Coordenada de la fila (0-9):");
        fila=sc.nextInt();
        if(fila<0||fila>9||col<0||col>9){
            System.out.println("Coordenadas fuera del tablero: usa números del 0 al 9");
            continue;
        }
        if(vacio[fila][col]!=' '){
            System.out.println("Ya habías disparado ahí");
            continue;
        }
        char letra=tablero[fila][col];
        switch(letra){
            case 'A':
                System.out.println("Agua");
                turnos++;
                vacio[fila][col]='A';
                break;
            case 'L':
                System.out.println("¡Tocado y hundido!");
                tablero[fila][col]='A';
                vacio[fila][col]='L';
                cont++;
                break;
            case 'S':
                if(contS==1){
                    System.out.println("¡Tocado y hundido!"); 
                    cont++;
                }else{
                  System.out.println("¡Tocado!");
                contS++;  
                }      
                tablero[fila][col]='A';
                vacio[fila][col]='S';
                break;
            case 'B':
                if(contB==2){
                    System.out.println("¡Tocado y hundido!");
                    cont++;
                }else{
                System.out.println("¡Tocado!");
                contB++;
                }
                tablero[fila][col]='A';
                vacio[fila][col]='B';
                break;
            case 'P':
                if(contP==3){
                    System.out.println("¡Tocado y hundido!");
                    cont++;
                }else{
                System.out.println("¡Tocado!");
                contP++;   
                }        
                tablero[fila][col]='A';
                vacio[fila][col]='P';
                
        }
            if(cont==4){
                    System.out.println("¡Has ganado!");
                    turnos=20;
                }
        }while(turnos<15);
        if(turnos==15){
            System.out.println("Has perdido");
        }
    }

    private static void rellenar1(char[][] vacio) {
        for (int i = 0; i < vacio.length; i++) {
            Arrays.fill(vacio[i], ' ');
        }
    }
    
}
