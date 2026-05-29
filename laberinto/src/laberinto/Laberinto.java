/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package laberinto;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class Laberinto {

    /**
     * @param args the command line arguments
     */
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
        int resp=0;
        int col=0, fila=0;
        int cont=0;
        do{
         mostrar(laberinto);  
            System.out.println("1.DER  2.IZQ  3.ARRIBA  4.ABAJO");
            resp=sc.nextInt();
            switch(resp){
                case 1:
                    if(col+1<10&&laberinto[fila][col+1]==' '){
                    laberinto[fila][col]=' ';
                    col++;
                    laberinto[fila][col]='o';                      
                    }else{
                        System.out.println("te has salido");
                        cont++;
                    }
                    
                    break;
                case 2:
                    if(col-1>-1&&laberinto[fila][col-1]==' '){
                    laberinto[fila][col]=' ';
                    col--;
                    laberinto[fila][col]='o';                      
                    }else{
                        System.out.println("te has salido");
                        cont++;
                    }
                    break;
                case 3:
                    if(fila-1>-1&&laberinto[fila-1][col]==' '){
                    laberinto[fila][col]=' ';
                    fila--;
                    laberinto[fila][col]='o';                     
                    }else{
                        System.out.println("te has salido");
                        cont++;
                    }
                    break;
                case 4:
                    if(fila==9&&col==9){
                        cont=10;
                    }else if(fila+1<10&&laberinto[fila+1][col]==' '){
                    laberinto[fila][col]=' ';
                    fila++;
                    laberinto[fila][col]='o';                      
                    }else{
                        System.out.println("te has salido");
                        cont++;
                    }
                    break;
                default:
                    System.out.println("no es valido");                 
            }
        }while(cont<5);
        if(cont==5){
            System.out.println("has perdido");
        }else{
            System.out.println("has ganado");
        }
    }
    
}
