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
public class sumarmatrices {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      int[][]matriz1=new int[2][2];
      int[][]matriz2=new int[2][2];
      System.out.println("rellenamos matriz 1");
      rellenar(matriz1);
      mostrar(matriz1);
      System.out.println("rellenamos matriz 2");
      rellenar(matriz2);
      mostrar(matriz2);
      System.out.println("y la suma es");
      sumar(matriz1,matriz2);
    }

    private static void rellenar(int[][] matriz1) {
        Scanner sc =new Scanner(System.in);
        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1[0].length; j++) {
                System.out.println("introduce valor "+ i+","+j);
                matriz1[i][j]=sc.nextInt();
            }
        }
    }

    private static void sumar(int[][] matriz1, int[][] matriz2) {
        int[][]matriz3=new int[2][2];
        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1[0].length; j++) {
                matriz3[i][j]=matriz1[i][j]+matriz2[i][j];
            }
        }
        for (int i = 0; i < matriz3.length; i++) {
            System.out.println(Arrays.toString(matriz3[i]));
        }
    }

    private static void mostrar(int[][] matriz1) {
        for (int i = 0; i < matriz1.length; i++) {
            System.out.println(Arrays.toString(matriz1[i]));
        }
    }
}
