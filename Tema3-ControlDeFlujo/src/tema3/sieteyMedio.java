package tema3;

import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class sieteyMedio {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int resp=0;
        int jug=0;
        double dado=0, dado2=0;
        double puntuacion=0, puntuacion2=0;   
        int seguir=1;
        
        do{
       System.out.println("1. Jugar  2. Salir");      
       resp =teclado.nextInt();
            if (resp==1){
                do{
             System.out.println("Coges una carta");
            
              dado = (int) (Math.random()*10+1);
            if(dado<=7){
              puntuacion=puntuacion+dado; 
                
            }else{
                puntuacion=puntuacion+0.5;
                  
            }
               System.out.println("Tienes "+ puntuacion);
               if(puntuacion<7.5){
                 System.out.println("1. Coger carta  2. Plantarse"); 
                 jug =teclado.nextInt();
               }else{
                   System.out.println("Has perdido");
                   jug=2;
                   
               }  
            
                
            
            }while(jug!=2);
                for (int i = 0; i < 3; i++) {
                    if (seguir==1){
                 dado2 = (int) (Math.random()*10+1);
             if(dado2<=7){
              puntuacion2=puntuacion2+dado2;
                 System.out.println("La máquina lleva "+puntuacion);
             }else{
                puntuacion2=puntuacion2+0.5;
                 System.out.println("La máquina lleva "+puntuacion);
             }
             if(puntuacion2>6){
                 seguir = (int) (Math.random()*2+1);
                  System.out.println("Seguir: "+seguir);
                 
             }   
               }
              }
                System.out.println("La máquina ha sacado "+puntuacion2);
                if(puntuacion2>7.5&&puntuacion<=7.5){
                    System.out.println("¡Has ganado!");
                }else if(puntuacion>puntuacion2&&puntuacion<=7.5){
                    System.out.println("¡Has ganado!");
                }else if(puntuacion==puntuacion2){
                    System.out.println("Empate");
                }else if(puntuacion<=7.5){
                  System.out.println("Has perdido");            
                }
            }
         puntuacion=0;
         puntuacion2=0;
      }while(resp!=2);
        System.out.println("Fin del juego");
    }
    
}
