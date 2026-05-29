/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parking;

import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class Parking {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numRueda;
        String matricula;
        int resp=0;
        char letra=0;
        Aparcamiento p1 = new Aparcamiento();
        Vehiculo[][]parking=new Vehiculo[3][3];
        do{
            System.out.println("1. Insertar vehiculo  2. Mostrar  3. Salir");
            resp=sc.nextInt();
            switch(resp){
                case 1:
                    System.out.println("coche(c) o moto(m)?");
                    letra=sc.next().charAt(0);
                    if(letra=='c'){
                       System.out.println("introduce la matricula");
                        matricula=sc.next();
                        Coche c = new Coche(matricula);
                        p1.agregarCoche(c);
                    }else if(letra=='m'){
                        System.out.println("introduce la matricula");
                        matricula=sc.next();
                        Moto m = new Moto(matricula);
                        p1.agregarMoto(m);
                    }                   
                    break;
                case 2:
                    p1.mostrar();
                    break;
                case 3:
                    System.out.println("saliendo");
                    break;
            }
        }while(resp!=3);
    }
    
}
