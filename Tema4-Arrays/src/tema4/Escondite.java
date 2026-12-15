package tema4;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Escondite {

    public static void main(String[] args) {
        int pos=0;
        char[][]tablero=new char[10][10];
        rellenar(tablero);
        //mostrar(tablero);
        int[]coord =new int [2];
        coord = colocar(tablero, 7);
        jugar(tablero, coord);
    }

    private static void rellenar(char[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                tablero[i][j]=' ';
            }
        }
        
        tablero[0][0]='S';
        tablero[0][1]='O';
        tablero[0][2]='F';
        tablero[0][3]='A';
        
        tablero[2][6]='T';
        tablero[2][7]='E';
        tablero[2][8]='L';
        tablero[2][9]='E';
        
        tablero[4][3]='M';
        tablero[4][4]='E';
        tablero[4][5]='S';
        tablero[4][6]='A';
        
        tablero[6][1]='M';
        tablero[6][2]='U';
        tablero[6][3]='E';
        tablero[6][4]='B';
        tablero[6][5]='L';
        tablero[6][6]='E';
        
        tablero[8][1]='S';
        tablero[8][2]='I';
        tablero[8][3]='L';
        tablero[8][4]='L';
        tablero[8][5]='A';
        
        tablero[8][8]='T';
        tablero[8][9]='V';
        
        
        
    }

    private static void mostrar(char[][] tablero) {
        System.out.println("  ____________________");
        for (int i = 0; i < tablero.length; i++) {
            System.out.print(i);
            System.out.print("|");
            for (int j = 0; j < tablero[0].length; j++) {
                System.out.print(tablero[i][j]+" ");
            }
            System.out.println("|");         
        }
            System.out.println("  ____________________");
            System.out.println("  0 1 2 3 4 5 6 7 8 9");
    }

    private static int[] colocar(char[][] tablero, int pos) {
        int[]filas={1,3,5,7,9,9};
        int random=0;
        do{
        random = (int) (Math.random()*6);   
        }while(random==pos);       
        int fila =filas[random];
        int [] columnas = new int [6];
        columnas[0]=(int) (Math.random()*4);
        columnas[1]=(int)(Math.random()*4+6);
        columnas[2]=(int) (Math.random()*4+3);
        columnas[3]=(int)(Math.random()*6+2);
        columnas[4]=(int) (Math.random()*5+1);
        columnas[5]=(int)(Math.random()*2+8);
        int [] coord = new int [2];
        coord[0]=fila;
        coord[1]=columnas[random];
        tablero[coord[0]][coord[1]]='&';
        return coord;
    }

    private static void jugar(char[][] tablero, int[] coord) {
       int turnos=0;  
       String sofa ="sofa, ", tele="tele, ", mesa="mesa, ", mueble="mueble, ", silla="silla, ", tv="tv";
       Scanner sc = new Scanner(System.in);   
       int pos=0;
       do{
       mostrar(tablero);
       System.out.println(sofa+tele+mesa+mueble+silla+tv);
       String palabra=sc.next();
            switch(palabra){
                case "sofa":
                    System.out.println("¿Posición (0-3)?");
                    pos=leerEntero(sc);
                    if(coord[0]==1&&coord[1]==pos){
                        System.out.println("¡Has encontrado al fantasma!");
                        turnos=10;
                    }else if(coord[0]==1){
                        System.out.println("El fantasma se ha movido");
                        turnos++;
                        coord=colocar(tablero,0);
                        //colocar(tablero);
                    }else{
                        System.out.println("El fantasma estaba en otro sitio");
                        turnos++;
                    }
                    break;
                case "tele":
                    System.out.println("¿Posición (6-9)?");
                    pos=leerEntero(sc);
                    if(coord[0]==3&&coord[1]==pos){
                        System.out.println("¡Has encontrado al fantasma!");
                        turnos=10;
                    }else if(coord[0]==3){
                        System.out.println("El fantasma se ha movido");
                        turnos++;
                        coord=colocar(tablero,1);
                        //colocar(tablero);
                    }else{
                        System.out.println("El fantasma estaba en otro sitio");
                        turnos++;
                    }
                    break;
                case "mesa":
                    System.out.println("¿Posición (3-6)?");
                    pos=leerEntero(sc);
                    if(coord[0]==5&&coord[1]==pos){
                        System.out.println("¡Has encontrado al fantasma!");
                        turnos=10;
                    }else if(coord[0]==5){
                        System.out.println("El fantasma se ha movido");
                        turnos++;
                        coord=colocar(tablero,2);
                        //colocar(tablero);
                    }else{
                        System.out.println("El fantasma estaba en otro sitio");
                        turnos++;
                    }
                    break;
                case "mueble":
                    System.out.println("¿Posición (2-7)?");
                    pos=leerEntero(sc);
                    if(coord[0]==7&&coord[1]==pos){
                        System.out.println("¡Has encontrado al fantasma!");
                        turnos=10;
                    }else if(coord[0]==7){
                        System.out.println("El fantasma se ha movido");
                        turnos++;
                        coord=colocar(tablero,3);
                        //colocar(tablero);
                    }else{
                        System.out.println("El fantasma estaba en otro sitio");
                        turnos++;
                    }
                    break;
                case "silla":
                    System.out.println("¿Posición (2-5)?");
                    pos=leerEntero(sc);
                    if(coord[0]==9&&coord[1]==pos){
                        System.out.println("¡Has encontrado al fantasma!");
                        turnos=10;
                    }else if(coord[0]==9){
                        System.out.println("El fantasma se ha movido");
                        turnos++;
                        coord=colocar(tablero,4);
                        //colocar(tablero);
                    }else{
                        System.out.println("El fantasma estaba en otro sitio");
                        turnos++;
                    }
                    break;
                case "tv":
                    System.out.println("¿Posición (8-9)?");
                    pos=leerEntero(sc);
                    if(coord[0]==9&&coord[1]==pos){
                        System.out.println("¡Has encontrado al fantasma!");
                        turnos=10;
                    }else if(coord[0]==9){
                        System.out.println("El fantasma se ha movido");
                        turnos++;
                        coord=colocar(tablero,5);
                        //colocar(tablero);
                    }else{
                        System.out.println("El fantasma estaba en otro sitio");
                        turnos++;
                    }
                    break;
                default:
            }
       }while(turnos<10);

 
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
