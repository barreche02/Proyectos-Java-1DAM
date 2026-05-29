/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema4;

import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class adivinapalabra {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cont=0;
        System.out.println("escribe la palabra secreta");
        String palabra = sc.next();      
        while(cont<3){
        cont++;
        System.out.println("adivina la palabra");
        String resp = sc.next();
        if(palabra.equals(resp)){
            System.out.println("has ganado");
            cont=5;
        }else{
            System.out.println("la primera letra es "+ palabra.charAt(0)+" y la ultima es "+ palabra.charAt(palabra.length()-1));
        }
        
        } 
        if(cont==3){
             System.out.println("has perdido");
        }
       
    }
    
}
