/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema3;

import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class QuienEsQuien {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    System.out.println("bienbenido al quien es quien");
     Scanner teclado = new Scanner(System.in);
    System.out.println("tiene pelo?");
     boolean pelo = teclado.nextBoolean();
    System.out.println("tiene gafas?");
     boolean gafas = teclado.nextBoolean();
    System.out.println("tiene pendiente?");
     boolean pendiente = teclado.nextBoolean();
    System.out.println("tiene sombrero?");
     boolean sombrero = teclado.nextBoolean();
    System.out.println("tiene bigote?");
     boolean bigote = teclado.nextBoolean();
    /*if(pelo==true){
        if(gafas==true){
            System.out.println("es bustamante");
        }else if(sombrero==true){
            System.out.println("es kiko");
        }else{
            System.out.println("es pato");
        }
    }else if(gafas==true){
        System.out.println("es juan");
    }else{
        System.out.println("es mario");
    }
    */
    if(pelo&&gafas&&pendiente&&!sombrero&&!bigote){
       System.out.println("es bustamante"); 
    }else if(pelo&&!gafas&&!pendiente&&sombrero&&!bigote){
        System.out.println("es kiko");
    }else if(!pelo&&!gafas&&pendiente&&!sombrero&&bigote){
        System.out.println("es mario");
    }else if(!pelo&&gafas&&!pendiente&&!sombrero&&!bigote){
        System.out.println("es juan");
    }else if(pelo&&!gafas&&!pendiente&&!sombrero&&!bigote){
            System.out.println("es pato");
   }else{
            System.out.println("no es nadie");
 }
    
 }
}
