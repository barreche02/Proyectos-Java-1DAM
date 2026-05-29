/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema4;

import java.util.Arrays;

/**
 *
 * @author mnedac
 */
public class random3x3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[][]matriz=new int[3][3];
        rellenar(matriz);
        mostrar(matriz);
                      
        }

   

    private static void rellenar(int[][] matriz) {
        boolean estado;
        int num=0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                do{
                num = (int) (Math.random()*9+1);
                estado=iguales(matriz,num);   
                }while(estado);
                matriz[i][j]=num;
            }
        }
        
        /*
        for (int i = 0; i < 10; i++) {
          int randf=(int)(Math.random()*3);
          int randc=(int)(Math.random()*3);
          while(matriz[randf][randc]!=0){
           randf=(int)(Math.random()*3);
           randc=(int)(Math.random()*3);  
          }
          matriz[randf][randc]=i;
        }
        */
    }
    
    private static void mostrar(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.print(matriz[i][j]+" ");
            }
            System.out.println(" ");
        }
    }

    private static boolean iguales(int[][] matriz, int num) {
        boolean estado=false;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                if(num==matriz[i][j]){
                    estado=true;
                }
            }
        }
        return estado;
    }
    }
    

