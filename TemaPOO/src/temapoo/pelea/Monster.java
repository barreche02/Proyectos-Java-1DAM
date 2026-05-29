/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package temapoo.pelea;

/**
 *
 * @author mnedac
 */
public class Monster {
    private int vida;
    private int fuerza;
    private String nombre;
    
    Monster(String nombre, int vida, int fuerza){
       this.nombre=nombre;
       this.fuerza=fuerza;
       this.vida=vida;
    }
    
    int pelear(){
        
       return(fuerza);
    }
    
    void defender(){
        vida = vida-2;
    }
    
    void mostrar(){
        System.out.println("nombre: "+nombre+" vida: "+vida);
    }
}
