package tema3;

import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class QuienEsQuien {
    public static void main(String[] args) {
    System.out.println("Bienvenido al Quién es quién");
     Scanner teclado = new Scanner(System.in);
    System.out.println("¿Tiene pelo?");
     boolean pelo = teclado.nextBoolean();
    System.out.println("¿Tiene gafas?");
     boolean gafas = teclado.nextBoolean();
    System.out.println("¿Tiene pendiente?");
     boolean pendiente = teclado.nextBoolean();
    System.out.println("¿Tiene sombrero?");
     boolean sombrero = teclado.nextBoolean();
    System.out.println("¿Tiene bigote?");
     boolean bigote = teclado.nextBoolean();
    /*if(pelo==true){
        if(gafas==true){
            System.out.println("Es Bustamante");
        }else if(sombrero==true){
            System.out.println("Es Kiko");
        }else{
            System.out.println("Es Pato");
        }
    }else if(gafas==true){
        System.out.println("Es Juan");
    }else{
        System.out.println("Es Mario");
    }
    */
    if(pelo&&gafas&&pendiente&&!sombrero&&!bigote){
       System.out.println("Es Bustamante"); 
    }else if(pelo&&!gafas&&!pendiente&&sombrero&&!bigote){
        System.out.println("Es Kiko");
    }else if(!pelo&&!gafas&&pendiente&&!sombrero&&bigote){
        System.out.println("Es Mario");
    }else if(!pelo&&gafas&&!pendiente&&!sombrero&&!bigote){
        System.out.println("Es Juan");
    }else if(pelo&&!gafas&&!pendiente&&!sombrero&&!bigote){
            System.out.println("Es Pato");
   }else{
            System.out.println("No es nadie");
 }
    
 }
}
