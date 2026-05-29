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
public class sieteyMedio {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int resp=0;
        int jug=0;
        double dado=0, dado2=0;
        double puntuacion=0, puntuacion2=0;   
        int seguir=1;
        
        do{
       System.out.println("1.Jugar  2.Salir");      
       resp =teclado.nextInt();
            if (resp==1){
                do{
             System.out.println("coges una carta");
            
              dado = (int) (Math.random()*10+1);
            if(dado<=7){
              puntuacion=puntuacion+dado; 
                
            }else{
                puntuacion=puntuacion+0.5;
                  
            }
               System.out.println("tienes "+ puntuacion);
               if(puntuacion<7.5){
                 System.out.println("1.coger carta 2.plantarse"); 
                 jug =teclado.nextInt();
               }else{
                   System.out.println("has perdido");
                   jug=2;
                   
               }  
            
                
            
            }while(jug!=2);
                for (int i = 0; i < 3; i++) {
                    if (seguir==1){
                 dado2 = (int) (Math.random()*10+1);
             if(dado2<=7){
              puntuacion2=puntuacion2+dado2;
                 System.out.println("la maquina lleva "+puntuacion);
             }else{
                puntuacion2=puntuacion2+0.5;
                 System.out.println("la maquina lleva "+puntuacion);
             }
             if(puntuacion2>6){
                 seguir = (int) (Math.random()*2+1);
                  System.out.println("seguir: "+seguir);
                 
             }   
               }
              }
                System.out.println("la maquina ha sacado "+puntuacion2);
                if(puntuacion2>7.5&&puntuacion<=7.5){
                    System.out.println("has ganado");
                }else if(puntuacion>puntuacion2&&puntuacion<=7.5){
                    System.out.println("has ganado");
                }else if(puntuacion==puntuacion2){
                    System.out.println("empate");
                }else if(puntuacion<=7.5){
                  System.out.println("has perdido");            
                }
            }
         puntuacion=0;
         puntuacion2=0;
      }while(resp!=2);
        System.out.println("fin");
    }
    
}
