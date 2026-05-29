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
public class parejas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String[][]animales={{"serpiente","pato","perro","vaca"},
                            {"vaca","serpiente","perro","pato"}};
        String[][]base={{"_","_","_","_"},{"_","_","_","_"}};
        Scanner sc =new Scanner(System.in);
        int cont=0;
        int cont2=0;
        do{
        mostrar(base);
        System.out.println("elije una posicion columnas");
        int col=sc.nextInt();
        System.out.println("elije una posicion filas");
        int filas=sc.nextInt();
        System.out.println("en esa posicion esta "+ animales[filas][col]);
        System.out.println("donde esta su pareja");
        System.out.println("elije una posicion columnas");
        int col2=sc.nextInt();
        System.out.println("elije una posicion filas");
        int filas2=sc.nextInt();
        System.out.println("en esa posicion esta "+ animales[filas2][col2]);
        if(animales[filas][col].equals(animales[filas2][col2])){
            base[filas][col]=animales[filas][col];
            base[filas2][col2]=animales[filas2][col2];
            cont2++;
            if(cont2==4){
                cont=6;
                mostrar(base);
                System.out.println("has ganado");
            }
        }else{
            System.out.println("has fallado");
            cont++;
        }
        }while(cont<5);
        
    }

    private static void mostrar(String[][] base) {
        for (int i = 0; i < base.length; i++) {
            System.out.println(Arrays.toString(base[i]));
        }
    }
    
}
