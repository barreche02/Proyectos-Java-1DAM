package practica4fernándezsánchez;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class SimuladorTamagotchi {

    public static void main(String[] args) {     
        Scanner sc = new Scanner(System.in);
        int resp=0;
        Tamagotchi[] tamagotchis = new Tamagotchi[5];
        for (int i = 0; i < 5; i++) {
            tamagotchis[i]=new Tamagotchi();
            tamagotchis[i].setNombre("tamagotchi"+i);         
        }
        do{
            System.out.println("1. Mostrar el estado de todas las mascotas  2. Interactuar con una mascota  3. Dejar pasar el tiempo  4. Salir");
            resp=leerEntero(sc);
            switch(resp){
                case 1:
                    System.out.println("--------------------------- ESTADO ACTUAL ---------------------------");
                    for (int i = 0; i < tamagotchis.length; i++) {
                        if (tamagotchis[i].isVivo()) {
                            System.out.println(tamagotchis[i]);
                        }
                    }
                    break;
                case 2:
                    int numero=0;
                    do{
                    System.out.println("Elige una mascota (0-4)");
                     numero=leerEntero(sc);
                     if(!tamagotchis[numero].isVivo()){
                         System.out.println("Ese tamagotchi no está disponible");
                     }
                    }while(!tamagotchis[numero].isVivo());                  
                    System.out.println("Has elegido a "+ tamagotchis[numero].getNombre()+". ¿Qué quieres hacer?");
                    System.out.println("A. Alimentar  B. Jugar  C. Dormir");
                    String actividad = sc.next();
                    actividad=actividad.toUpperCase();
                    switch(actividad){
                        case "A":
                            tamagotchis[numero].alimentar();
                            System.out.println("Has alimentado a "+ tamagotchis[numero].getNombre());
                            tamagotchis[numero].comprobarVida();
                            break;
                        case "B":
                            tamagotchis[numero].jugar();
                            System.out.println("Has jugado con "+ tamagotchis[numero].getNombre());
                            tamagotchis[numero].comprobarVida();
                            break;
                        case "C":
                            tamagotchis[numero].dormir();
                            System.out.println("Has mandado a dormir a "+ tamagotchis[numero].getNombre());
                            tamagotchis[numero].comprobarVida();
                            break;
                    }                          
                    break;
                case 3:
                    for (int i = 0; i < tamagotchis.length; i++) {
                        if(tamagotchis[i].isVivo()){
                         tamagotchis[i].pasarTiempo();   
                            System.out.println(tamagotchis[i].getNombre()+": el tiempo pasa...");
                            tamagotchis[i].comprobarVida();
                        }                  
                    }
                    break;
            }
        }while(resp!=4&&(tamagotchis[1].isVivo()||tamagotchis[2].isVivo()||tamagotchis[3].isVivo()||tamagotchis[4].isVivo()||tamagotchis[5].isVivo()));      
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
