package practica2fernandezsanchez;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Practica2FernandezSanchez {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el tamaño del array");
        int size = leerEntero(sc);
        char[] codigo = new char[size];
        rellenar(codigo);
        int num = (int) (Math.random() * size);
        //codigo[num] = 'B';//
        //mostrar(codigo);//para ver dónde está la bomba al probar, quita el comentario de estas 2 líneas
        System.out.println(" ");

        //Ejercicio 2
        boolean salir = true;
        int cont = 0;
        char[] codigo2 = new char[size];
        rellenar(codigo2);
        for (int i = 0; i < codigo.length; i++) {
            System.out.print(i + "." + codigo[i] + " ");
        }
        do {
            System.out.println("¿Dónde está la bomba?");
            int resp = leerEntero(sc);
            if (resp == num) {
                System.out.println("¡Has acertado!");
                salir = false;
            } else {
                System.out.println("No está ahí");
                codigo2[resp] = 'A';
                cont++;
                if (cont == 3) {
                    salir = false;
                    System.out.println("Has perdido");
                }
                for (int i = 0; i < codigo2.length; i++) {
                    System.out.print(i + "." + codigo2[i] + " ");
                }
            }
        } while (salir);
        
        //Ejercicio 3
        
        int contA = 0;
        int contX = 0;
        char[] arrayim = new char[4];
        char[] arraypar = new char[4];
        int contp=0;
        int conti=0;
        System.out.println("Empieza el ejercicio 3");
        System.out.println("Array original");
        char[] array = {'A', 'X', 'A', 'X', 'X', 'A', 'B', 'X'};
        mostrar2(array);
        System.out.println(" ");
        for (int i = 0; i < array.length-1; i++) {
            if(array[i]%2==0){
                arraypar[contp]=array[i];
                contp++;
            }else{
                arrayim[conti]=array[i];
                conti++;
            }
            if (array[i] == 'A') {
                contA++;
                array[i] = 'X';
            } else if (array[i] == 'X') {
                contX++;
                array[i] = 'A';
            }       
        }
        System.out.println("Hay " + contA + " letras A");
        System.out.println("Hay " + contX + " letras X");
        System.out.println("Array invertido");
        mostrar2(array);
        System.out.println(" ");
        System.out.println("Array par");
        System.out.println("Array impar");
        for (int i = 0; i < arraypar.length; i++) {
            System.out.print(arraypar[i] + " ");
        }
        System.out.println(" ");
        for (int i = 0; i < arrayim.length; i++) {
            System.out.print(arrayim[i] + " ");
        }
        System.out.println(" ");
        
        //Ejercicio 4
        
        int resp2=0;
        int pos=6;
        System.out.println("Empieza el ejercicio 4");
        char[] array2 = {'X', 'X', 'X', 'X', 'X', 'X', 'B', 'X'};
        mostrar2(array2);
        System.out.println(" ");    
        System.out.println("¿Cuánto quieres desplazar la 'B'? (0-99)");
        resp2 = leerEntero(sc);
        while(resp2<0||resp2>99){
        System.out.println("¿Cuánto quieres desplazar la 'B'? (0-99)");
        resp2 = leerEntero(sc);                 
        }
        for (int i = 0; i < resp2; i++) {                          
                array2[pos]='X';
                pos++;
                if(pos==array2.length){
                    pos=0;
                }               
                array2[pos]='B';                     
            }
        mostrar2(array2);
        System.out.println(" ");
        
        //Ejercicio 5
        
        System.out.println("Empieza el ejercicio 5");      
        char[] bomba = new char[16];
        int num2 = (int) (Math.random() * 15 + 1);
        for (int i = 0; i < bomba.length; i++) {
            bomba[i] = 'X';
        }
        bomba[num2]='B';
        for (int i = 0; i < bomba.length; i++) {
            System.out.print(bomba[i] + " ");
        }     
        System.out.println(" ");
        
        int[] bomba2 = new int[16];
        for (int i = 0; i < bomba2.length; i++) {
            if(num2+i<bomba2.length){
             bomba2[num2+i]=i;   
            }
            if(num2-i>-1){
             bomba2[num2-i]=i;  
            }
           
        }
        for (int i = 0; i < bomba2.length; i++) {
            System.out.print(bomba2[i] + " ");
        }   
        
    }

    
    private static void mostrar(char[] codigo) {
        for (int i = 0; i < codigo.length; i++) {
            System.out.print(codigo[i] + " ");
        }
    }

    private static void rellenar(char[] codigo) {
        for (int i = 0; i < codigo.length; i++) {
            codigo[i] = 'X';
        }
    }

    private static void mostrar2(char[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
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
