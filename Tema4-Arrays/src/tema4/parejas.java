package tema4;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class parejas {

    public static void main(String[] args) {
        String[][]animales={{"serpiente","pato","perro","vaca"},
                            {"vaca","serpiente","perro","pato"}};
        String[][]base={{"_","_","_","_"},{"_","_","_","_"}};
        Scanner sc =new Scanner(System.in);
        int cont=0;
        int cont2=0;
        do{
        mostrar(base);
        System.out.println("Elige una columna");
        int col=sc.nextInt();
        System.out.println("Elige una fila");
        int filas=sc.nextInt();
        System.out.println("En esa posición está: "+ animales[filas][col]);
        System.out.println("¿Dónde está su pareja?");
        System.out.println("Elige una columna");
        int col2=sc.nextInt();
        System.out.println("Elige una fila");
        int filas2=sc.nextInt();
        System.out.println("En esa posición está: "+ animales[filas2][col2]);
        if(animales[filas][col].equals(animales[filas2][col2])){
            base[filas][col]=animales[filas][col];
            base[filas2][col2]=animales[filas2][col2];
            cont2++;
            if(cont2==4){
                cont=6;
                mostrar(base);
                System.out.println("¡Has ganado!");
            }
        }else{
            System.out.println("Has fallado");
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
