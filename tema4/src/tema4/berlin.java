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
public class berlin {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("introduce la palabra");
        String ciudad = sc.next();
        char[]arrayCiudad=ciudad.toCharArray();
        mostrar(arrayCiudad);
        char[]arrayCodificado=new char [arrayCiudad.length];
        int[]codificacion={2,1,3,5,4,0};
        for (int i = 0; i <arrayCiudad.length ;i++) {
            arrayCodificado[i]=arrayCiudad[codificacion[i]];
        }
        System.out.println(" ");
        System.out.println("la palabra codificadad es: ");
        mostrar(arrayCodificado);
    }

    private static void mostrar(char[] arrayCiudad) {
        for (int i = 0; i < arrayCiudad.length; i++) {
            System.out.print(i+"."+arrayCiudad[i]+" ");
        }
    }

   
    
}
