/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package banco;

/**
 *
 * @author mnedac
 */
public class Cuenta {
    String nombre;
    double saldo;
    int numero_cuenta;
    double limite_descubierto=-50;
    
    Cuenta (String nombre){
        this.nombre=nombre;
        saldo=0;
        numero_cuenta = (int)(Math.random()*1000);
    }
    
    Cuenta (String nombre, double saldo){
        this.nombre=nombre;
        this.saldo=saldo;
        numero_cuenta = (int)(Math.random()*1000);
    }
    
    void ingresarDinero (double dinero){
        saldo = saldo + dinero;
        System.out.println("ingresando pasta");
    }
    
    void sacarDinero (double dinero){
        if(saldo-dinero<limite_descubierto){
         System.out.println("no puedes retirar tanto");
        }else{
         saldo = saldo - dinero;
         System.out.println("quitando pasta");
        }
        
    }
    
    void mostrar(){
        System.out.println("nombre: "+ nombre + " saldo: "+ saldo+ " numero cuenta: "+ numero_cuenta);
    }
}
