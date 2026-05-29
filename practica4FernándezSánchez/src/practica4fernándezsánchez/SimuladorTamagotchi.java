/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica4fernándezsánchez;

import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class SimuladorTamagotchi {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {     
        Scanner sc = new Scanner(System.in);
        int resp=0;
        Tamagotchi[] tamagotchis = new Tamagotchi[5];
        for (int i = 0; i < 5; i++) {
            tamagotchis[i]=new Tamagotchi();
            tamagotchis[i].setNombre("tamagotchi"+i);         
        }
        do{
            System.out.println("1.Mostrar estado de todas las mascotas  2.Interactuar con una mascota  3.Dejar pasar el tiempo  4.Salir");
            resp=sc.nextInt();
            switch(resp){
                case 1:
                    System.out.println("---------------------------ESTADO ACTUAL---------------------------");
                    for (int i = 0; i < tamagotchis.length; i++) {
                        if (tamagotchis[i].isVivo()) {
                            System.out.println(tamagotchis[i]);
                        }
                    }
                    break;
                case 2:
                    int numero=0;
                    do{
                    System.out.println("elige a la mascota(0-4)");
                     numero=sc.nextInt();
                     if(!tamagotchis[numero].isVivo()){
                         System.out.println("Ese tamagotchi no esta disponible");
                     }
                    }while(!tamagotchis[numero].isVivo());                  
                    System.out.println("has elegido a: "+ tamagotchis[numero].getNombre()+" que quieres hacer?");
                    System.out.println("A.Alimentar  B.Jugar  C.Dormir");
                    String actividad = sc.next();
                    actividad=actividad.toUpperCase();
                    switch(actividad){
                        case "A":
                            tamagotchis[numero].alimentar();
                            System.out.println("has alimentado a "+ tamagotchis[numero].getNombre());
                            tamagotchis[numero].comprobarVida();
                            break;
                        case "B":
                            tamagotchis[numero].jugar();
                            System.out.println("has jugado con "+ tamagotchis[numero].getNombre());
                            tamagotchis[numero].comprobarVida();
                            break;
                        case "C":
                            tamagotchis[numero].dormir();
                            System.out.println("has mandado a dormir a "+ tamagotchis[numero].getNombre());
                            tamagotchis[numero].comprobarVida();
                            break;
                    }                          
                    break;
                case 3:
                    for (int i = 0; i < tamagotchis.length; i++) {
                        if(tamagotchis[i].isVivo()){
                         tamagotchis[i].pasarTiempo();   
                            System.out.println(tamagotchis[i].getNombre()+": El tiempo pasa");
                            tamagotchis[i].comprobarVida();
                        }                  
                    }
                    break;
            }
        }while(resp!=4&&(tamagotchis[1].isVivo()||tamagotchis[2].isVivo()||tamagotchis[3].isVivo()||tamagotchis[4].isVivo()||tamagotchis[5].isVivo()));      
    }
    
}
