/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aviones;

/**
 *
 * @author mnedac
 */
public class Aviones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args){
        Piloto p1 = new Piloto("Carlos","Capitan");
        Avion a1 = new Avion("Boeing747",4);
        a1.asignarPiloto(p1);
        System.out.println(a1);
    }
}
