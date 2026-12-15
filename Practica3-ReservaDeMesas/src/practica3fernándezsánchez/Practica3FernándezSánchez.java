package practica3fernándezsánchez;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Practica3FernándezSánchez {

    public static void main(String[] args) {
        int [][] mesas = new int [2][10];
        rellenar(mesas);//Rellena el array de mesas con los valores predeterminados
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
        rellenarS(nombres);//Rellena el array de nombres con los valores predeterminados
        //mostrarS(nombres);
        do{//Repite el menú hasta que el usuario decida salir 
            mostrar(mesas);
            System.out.println("1. Coger mesa  2. Dejar mesa  3. Mostrar nombres  4. Mesas con 'X' comensales  5. Salir");  
            resp = leerEntero(sc);
            switch (resp){
                case 1:
                    System.out.println("Introduce el nombre de la reserva");
                    String nombre = sc.next();
                    System.out.println("Introduce el número de comensales");
                    int numComen = leerEntero(sc);
                    int mesaLibre = mesaLibre(mesas);//Comprueba si hay alguna mesa libre y devuelve su número (o 10 si no hay)
                    if(mesaLibre!=10){//Si devuelve 10, no hay mesas disponibles
                      mesas[1][mesaLibre]=numComen; //Guarda el número de comensales en el primer array
                      nombres[1][mesaLibre]=nombre; //Guarda el nombre de la reserva en el array de los nombres
                    }else{
                        System.out.println("No hay mesas disponibles");
                    }
                    
                    break;
                case 2:
                    System.out.println("Introduce el número de la mesa");
                    int quitarMesa=leerEntero(sc);
                    mesas[1][quitarMesa]=0; //Quita el número de comensales de la posición indicada
                    nombres[1][quitarMesa]="no_name"; //Quita el nombre de la posición indicada
                    break;
                case 3:
                    mostrarS(nombres);//Muestra el array de los nombres en su estado actual
                    break;
                case 4:
                    int cont=0;
                    System.out.println("¿Número de comensales?");
                    int comenIgual=leerEntero(sc);
                    for (int i = 0; i < mesas[0].length; i++) {
                        if(mesas[1][i]==comenIgual){//Encuentra las mesas que tengan el número de comensales indicado
                            if(!(nombres[1][i].equals("no_name"))){  //Comprueba que la reserva y el nombre los hayamos añadido nosotros                                            
                            if(cont>0){
                                System.out.print(", "); //Añade una coma si hay más de un nombre
                            }
                            System.out.print(nombres[1][i]);//Muestra los nombres que cumplen los requisitos anteriores
                            cont++;
                            }                                             
                        }                    
                    }
                    if(cont==0){
                         System.out.println("No hay reservas con ese número de comensales");//Si no hemos añadido ninguna mesa con ese número de comensales
                        }
                    System.out.println("");
                    break;
                case 5:
                    System.out.println("Has salido");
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
            nombres[0][i]="Mesa: "+i;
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
