/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica3fernándezsánchez;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class Practica3FernándezSánchez {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int [][] mesas = new int [2][10];
        rellenar(mesas);//rellena el array mesas con los valores predeterminados
        jugar(mesas);
    }

    private static void rellenar(int[][] mesas) {
        for (int i = 0; i < mesas[0].length; i++) {
            mesas[0][i]=i;
        }
        for (int i = 0; i < mesas[0].length; i++) {
            int num = (int) (Math.random()*10);
            mesas [1][i]=num;
        }
    }

    private static void mostrar(int[][] mesas) {
        for (int i = 0; i < mesas.length; i++) {
            for (int j = 0; j < mesas[0].length; j++) {
                System.out.print(mesas[i][j]+" ");
            }
            System.out.println(" ");
        }
    }

    private static void jugar(int[][] mesas) {
        int resp = 0;
        Scanner sc = new Scanner(System.in);
        String [][] nombres = new String[2][10];
        rellenarS(nombres);//rellena nombres con los valores predeterminados
        //mostrarS(nombres);
        do{//repite el menu hasta que el usuario decida salirse 
            mostrar(mesas);
            System.out.println("1. Coger mesa  2.Dejar mesa  3.Mostrar nombres  4.Mesas con 'X' comensales  5.Salir");  
            resp = sc.nextInt();
            switch (resp){
                case 1:
                    System.out.println("Introduce el nombre de la reserva");
                    String nombre = sc.next();
                    System.out.println("Introduce el numero de comensales");
                    int numComen = sc.nextInt();
                    int mesaLibre = mesaLibre(mesas);//comprueba si hay alguna mesa libre y devuelve el numero de esta (o 10 si no hay)
                    if(mesaLibre!=10){//si devuelve 10 no hay mesas disponibles
                      mesas[1][mesaLibre]=numComen; //guarda el numero de comensales en el primer array
                      nombres[1][mesaLibre]=nombre; //guarda el nombre de la reserva en el array de los nombres
                    }else{
                        System.out.println("no hay mesas disponibles");
                    }
                    
                    break;
                case 2:
                    System.out.println("Intoduce el numero de la mesa");
                    int quitarMesa=sc.nextInt();
                    mesas[1][quitarMesa]=0; //quita el numero de comensales de la posicion indicada
                    nombres[1][quitarMesa]="no_name"; //quita el nombre de la posicion indicada
                    break;
                case 3:
                    mostrarS(nombres);//muestra el array de los nombres en el estado actual
                    break;
                case 4:
                    int cont=0;
                    System.out.println("Numero de comensales?");
                    int comenIgual=sc.nextInt();
                    for (int i = 0; i < mesas[0].length; i++) {
                        if(mesas[1][i]==comenIgual){//encuentra las mesas que tengan el numero de comensales indicado
                            if(!(nombres[1][i].equals("no_name"))){  //comprueba que hayamos incluido nosotros la reserva y el nombre                                            
                            if(cont>0){
                                System.out.print(", "); //añade la coma en caso de que haya mas de un nombre
                            }
                            System.out.print(nombres[1][i]);//muestra los nombres que cumplan con los requisitos anteriores
                            cont++;
                            }                                             
                        }                    
                    }
                    if(cont==0){
                         System.out.println("no hay mesas con nombre con ese numero de comensales");//en caso de no haber mesas con ese numero de comensales que hayamos añadido nosotros
                        }
                    System.out.println("");
                    break;
                case 5:
                    System.out.println("has salido");
            }
        }while(resp!=5);
    }

    private static int mesaLibre(int[][] mesas) {
        int mesaLibre=10;
        for (int i = 0; i < mesas[0].length; i++) {
            if(mesas[1][i]==0){
            mesaLibre=i;
            i=11;
         }
        }
        return(mesaLibre);
    }

    private static void rellenarS(String[][] nombres) {
        for (int i = 0; i < nombres[0].length; i++) {
            nombres[0][i]="mesa: "+i;
        }
        for (int i = 0; i < nombres[0].length; i++) {
            nombres[1][i]="no_name";
        }
    }

    private static void mostrarS(String[][] nombres) {
        for (int i = 0; i < nombres.length; i++) {
            System.out.println(Arrays.toString(nombres[i]));
        }
    }
    
}
