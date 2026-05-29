/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package frecuenciaRadio;

/**
 *
 * @author mnedac
 */
public class Frecuencia {
    int frec;
    
    Frecuencia(int frec){
        this.frec=frec;
    }
    
    void subir(){
        if(frec+5<=180){
            frec=frec+5;
        }else{
            frec=80;
        }
    }
    
    void bajar(){
        if(frec-5>=80){
            frec=frec-5;
        }else{
            frec=180;
        }
    }
    
    void mostrar(){
        System.out.println(frec);
    }
}
