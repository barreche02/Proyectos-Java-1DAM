package tema4;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class BuscaBombaMatriz {

    public static void main(String[] args) {
        int[][]matriz=new int[5][5];
        mostrar(matriz);
        
        int[][]matriz2={{1,2,3},{4,5,6},{7,8,9}};
        mostrar2(matriz2);
        System.out.println(" ");
        
        int[][]matriz3={{1,2},{3,4},{5,6}};
        System.out.println(matriz3.length);//Número de filas 
        System.out.println(matriz3[0].length);//Número de columnas
        System.out.println(matriz3[2][1]);
        System.out.println(Arrays.toString(matriz3[1]));
        System.out.println(" ");
        
        int[][]matriz4=new int[5][5];       
        for (int i = 0; i < matriz4.length; i++) {
            Arrays.fill(matriz4[i], 4);
        }
        mostrar(matriz4);
        
        Scanner teclado = new Scanner(System.in);
        int intentos=0;
        int col=0;
        int fila=0;
        char[][]matrizchar=new char[5][5];
        for (int i = 0; i < matrizchar.length; i++) {
            Arrays.fill(matrizchar[i], 'A');
        }
        int num1=(int) (Math.random()*5);
        int num2=(int) (Math.random()*5);
        matrizchar[num1][num2]='B';
        mostrarchar(matrizchar);
        do{
        System.out.println("¿En qué columna está la bomba?");
        col= leerEntero(teclado);
        System.out.println("¿Y en qué fila?");
        fila= leerEntero(teclado);
        if(matrizchar[fila][col]=='B'){
            intentos=3;
            System.out.println("¡Has ganado!");
        }else{
            intentos++;
            if(intentos==3){
                System.out.println("Has perdido");
            }
        }
        }while(intentos<3);
        
    }
    

    private static void mostrar(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.print(matriz[i][j]+" ");
            }
            System.out.println(" ");
        }
                System.out.println(" ");
    }

    private static void mostrar2(int[][] matriz2) {
        for (int i = 0; i < matriz2.length; i++) {
            for (int j = 0; j < matriz2[0].length; j++) {
                System.out.print(matriz2[i][j]+" ");
            }
            System.out.println(" ");
        }
    }

    private static void mostrarchar(char[][] matrizchar) {
        for (int i = 0; i < matrizchar.length; i++) {
            for (int j = 0; j < matrizchar[0].length; j++) {
                System.out.print(matrizchar[i][j]+" ");
            }
            System.out.println(" ");
        }
                System.out.println(" ");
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
