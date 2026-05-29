package temapoo.pelea;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mnedac
 */
public class Jugador {
    String nombre;
    int vida;
    int fuerza;
    int velocidad;
    
    Jugador(String nombre){
       this.nombre=nombre;
       vida=20;
       fuerza=3;
       velocidad=5;
    }
    
    Jugador(String nombre, int vida){
        this.nombre=nombre;
        this.vida=vida;
        fuerza=3;
        velocidad=5;
    }
    
    int pelear(){
        System.out.println("peleando");
        int rand = (int)(Math.random()*4);
        return(fuerza + rand);
    }
    
    void defender(int golpe){
        if(velocidad>golpe){
            System.out.println("te defiendes bien");
        }else{
            vida=vida-golpe;
        }         
    }
    
    void mostrar(){
        System.out.println("nombre: "+ nombre+" vida: "+vida);
    }
}
