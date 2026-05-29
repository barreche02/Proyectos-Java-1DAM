/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema4;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class arcano {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int col=4;
        int fila=0;
        int pos=4;
        Scanner sc = new Scanner(System.in);
        char [][]tablero=new char[10][10];
        rellenar(tablero);
        mostrar(tablero);
        jugar(tablero);
        
    }

    private static int aleatorio(int fila, int col) {
        int num = (int) (Math.random()*4-2);
        return num;
    }

    private static void rellenar(char[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            Arrays.fill(tablero[i], ' ');
        }
        tablero[0][4]='o';
        tablero[9][4]='_';
    }

    private static void mostrar(char[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            System.out.print(i+".");
            for (int j = 0; j < tablero[0].length; j++) {
                System.out.print(tablero[i][j]+" ");
            }
            System.out.println("|");
        }
        System.out.println("_______________________");
        
    }

    private static void jugar(char[][] tablero) {
        int col=4;
        int fila=0;
        int pos=4;
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < tablero.length-1; i++) {
          System.out.println("(a)<                >(d)");
          char resp=sc.next().charAt(0);
          tablero[9][pos]=' ';
          if(resp=='a'){
              if(pos>1){
               pos--;   
              }          
          }else if(resp=='d'){
              if(pos<9){
                pos++;  
              }             
          }
          tablero[9][pos]='_'; 
          int num = aleatorio(fila,col);
          tablero[fila][col]=' ';
          fila++;
          if(col+num<10&&col+num>0){
          col=col+num;           
          }
          tablero[fila][col]='o'; 
          mostrar(tablero);
        }
        if(col==pos){
            System.out.println("has ganado");
        }else{
            System.out.println("has perdido");
        }
        
    }
    
}
