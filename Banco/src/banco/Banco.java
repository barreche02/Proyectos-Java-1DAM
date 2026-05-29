/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package banco;

import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class Banco {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int resp=0;
        System.out.println("introduce nombre");
        String nombre = sc.next();
        System.out.println("introduce saldo");
        double saldo = sc.nextDouble();
        Cuenta c1 = new Cuenta(nombre, saldo);
        do{
            System.out.println("1.Ingresar  2.Retirar 3.Mostrar 4.Salir");
            resp=sc.nextInt();
            switch(resp){
                case 1:
                    System.out.println("Dinero a ingresar");
                    c1.ingresarDinero(sc.nextDouble());
                    break;
                case 2:
                    System.out.println("Dinero a retirar");
                    c1.sacarDinero(sc.nextDouble());
                    break;
                case 3:
                    c1.mostrar();
                    break;    
            }
        }while(resp!=4);

    }
    
}
