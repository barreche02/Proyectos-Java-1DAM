/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domino;

/**
 *
 * @author mnedac
 */
public class Ficha {
    int izq,der;
    
    Ficha(int izq, int der){
        this.izq=izq;
        this.der=der;
    }
    
    boolean unir (Ficha f){
        boolean siPuedo=false;
        if(der==f.izq/*||izq==f.der*/){
            siPuedo=true;
        }
        return siPuedo;
    }
    
    void reverso(){
        int aux=izq;
        izq=der;
        der=aux; 
    }
    
    void mostrar(){
        System.out.print(izq+"|"+der+"  ");
    }
}
