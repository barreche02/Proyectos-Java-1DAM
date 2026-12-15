package temapoo.pelea;

import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class PeleaMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);       
        System.out.println("Introduce el nombre del jugador 1:");
        String nombre1 = sc.next();
        System.out.println("Introduce el nombre del jugador 2:");
        String nombre2 = sc.next();
        Jugador j1 = new Jugador(nombre1);
        Jugador j2 = new Jugador(nombre2, 15);
        int turnos=0, golpe1=0, golpe2=0;
        do{
            System.out.println("Turno: "+turnos);   
            System.out.println("Ataca el jugador 1");
            golpe1 = j1.pelear();
            j2.defender(golpe1);
            System.out.println("Ataca el jugador 2");
            golpe2 = j2.pelear();
            j1.defender(golpe2);
            j1.mostrar();
            j2.mostrar();            
            turnos++;
            System.out.println(" ");
        }while(j1.getVida()>0&&j2.getVida()>0);
        if(j1.getVida()>j2.getVida()){
            System.out.println("¡Ha ganado el jugador 1!");        
        }else{
            System.out.println("¡Ha ganado el jugador 2!");
        }
    }
    
}
