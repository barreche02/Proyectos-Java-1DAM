/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package temapoo.pelea;

import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class PeleaMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);       
        System.out.println("introduce el nombre del jugador 1:");
        String nombre1 = sc.next();
        System.out.println("introduce el nombre del jugador 2:");
        String nombre2 = sc.next();
        Jugador j1 = new Jugador(nombre1);
        Jugador j2 = new Jugador(nombre2, 15);
        int turnos=0, golpe1=0, golpe2=0;
        do{
            System.out.println("turnos: "+turnos);   
            System.out.println("ataca el jugador 1");
            golpe1 = j1.pelear();
            j2.defender(golpe1);
            System.out.println("ataca el jugador 2");
            golpe2 = j2.pelear();
            j1.defender(golpe2);
            j1.mostrar();
            j2.mostrar();            
            turnos++;
            System.out.println(" ");
        }while(j1.vida>0&&j2.vida>0);
        if(j1.vida>j2.vida){
            System.out.println("ha ganado el jugador 1");        
        }else{
            System.out.println("ha ganado el jugador 2");
        }
    }
    
}
