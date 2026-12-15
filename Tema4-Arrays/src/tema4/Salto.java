package tema4;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Salto {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        char[]array={'o','_','_',' ','_','_',' ','_','_',' ','_'};  
        boolean perder=true;
        int cont=0;
        do{
        mostrar(array);
        System.out.println("1. Avanzar  2. Saltar");
        int resp =leerEntero(sc);
        
        if(resp==1){
            cont++;
            
            if(array[cont]==' '){
                System.out.println("Has perdido");
                
                perder=false;
            }
            array[cont]='o';
            array[cont-1]='_';
        }else if(resp==2){
             cont=cont+2;       
            if(array[cont]==' '){
                
                System.out.println("Has perdido");
                perder=false;
            }
            
            
            array[cont]='o';
            array[cont-2]='_';
        }
         if(cont==10){
             mostrar(array);
             System.out.println("¡Has ganado!");
         }   
        
        }while(perder&&cont<9);
    }

    private static void mostrar(char[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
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
