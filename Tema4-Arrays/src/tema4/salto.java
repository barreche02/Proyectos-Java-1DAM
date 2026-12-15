package tema4;

import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class salto {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        char[]array={'o','_','_',' ','_','_',' ','_','_',' ','_'};  
        boolean perder=true;
        int cont=0;
        do{
        mostrar(array);
        System.out.println("1. Avanzar  2. Saltar");
        int resp =sc.nextInt();
        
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
    
}
