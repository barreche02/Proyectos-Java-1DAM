/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica4fernándezsánchez;

/**
 *
 * @author mnedac
 */
public class Tamagotchi {
    private String nombre;
    private int hambre;
    private int diversion;
    private int energia;
    private boolean vivo;

    public Tamagotchi(){
    vivo=true;
    diversion=50;
    energia=50;
    hambre=50;
    
}
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getHambre() {
        return hambre;
    }

    public void setHambre(int hambre) {
        this.hambre = hambre;
    }

    public int getDiversion() {
        return diversion;
    }

    public void setDiversion(int diversion) {
        this.diversion = diversion;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public boolean isVivo() {
        return vivo;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }

    @Override
    public String toString() {
        return "Tamagotchi{" + "nombre=" + nombre + ", hambre=" + hambre + ", diversion=" + diversion + ", energia=" + energia + '}';
    }
    
    public void alimentar(){
        if(hambre-20<=0){
        hambre=0; 
        }else{
            hambre=hambre-20;
        }
        if(energia-5<=0){
        energia=0; 
        }else{
            energia=energia-5;
        }
        
    }
    
    public void jugar(){
        if(diversion+25>=100){
        diversion=100;  
        }else{
            diversion=diversion+25;
        }
        if(hambre+10>=100){
        hambre=100;  
        }else{
            hambre=hambre+10;
        }
        
    }
    
    public void dormir(){
        if(energia+40>=100){
        energia=100;   
        }else{
            energia=energia+40;
        }
        if(diversion-5<=0){
        diversion=0;   
        }else{
            diversion=diversion-5;
        }
        
    }
    
    public void pasarTiempo(){
        if(hambre+10<=100&&diversion-10>=0&&energia-5>=0){
        hambre=hambre+10;
        diversion=diversion-10;
        energia=energia-5;    
        }
        
    }
    
    public void comprobarVida(){
        if(hambre>=100){
            System.out.println("ha muerto por hambre"); 
            vivo=false;
        }
        if(diversion<=0){
            System.out.println("ha muerto por diversion"); 
            vivo=false;
        }
        if(energia<=0){
            System.out.println("ha muerto por energia"); 
            vivo=false;
        }
    }
    
}
