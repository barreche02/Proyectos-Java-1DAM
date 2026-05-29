/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package frecuenciaRadio;

import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class RadioMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int resp=0, frec=0;
        Frecuencia f;
        do{
        System.out.println("introduce la freciencia inicial (80-180)");
        frec = sc.nextInt();
        f = new Frecuencia (frec);
        }while(frec<80||frec>180);
        do{
            System.out.println("1.Subir  2.Bajar  3.Mostrar  4.Salir"); 
            resp= sc.nextInt();
            switch(resp){
                case 1:
                    f.subir();
                    break;
                case 2:
                    f.bajar();
                    break;
                case 3:
                    f.mostrar();
                    break;
            }         
        }while(resp!=4);
    }
    
}
