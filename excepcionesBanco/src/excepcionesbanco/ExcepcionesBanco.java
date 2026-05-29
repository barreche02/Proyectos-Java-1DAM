/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package excepcionesbanco;

import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class ExcepcionesBanco {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("introduce el nombre del titular");
        String titular = sc.next();
        System.out.println("introduce el numero de cuenta");
        int numero = sc.nextInt();
        System.out.println("introduce el saldo");
        double saldo = sc.nextDouble();
        try{
          Cuenta c = new Cuenta(titular,numero,saldo);     
          String movs[]={"5.0","10.0","20.0"};
        /*
        System.out.println(c);
        c.movimiento(400);
        System.out.println(c);
        c.movimiento(-2200);
        System.out.println(c);i
        */
        procesarMovimiento(c, movs);
            System.out.println(c);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("error por dato no valido");
        }
        catch(NumberFormatException e){
            System.err.println("error de formato de numero");
        }
        catch(SaldoInsuficienteException e){
            System.err.println("ERROR: "+ e.getMessage());
        }   
        catch(Exception e){
            System.err.println("Resto errores");
        }
    }

    private static void procesarMovimiento(Cuenta c, String[] movs) throws SaldoInsuficienteException {
        for (int i = 0; i < movs.length; i++) {
            c.movimiento(Double.parseDouble(movs[i]));
        }
    }
    
}
