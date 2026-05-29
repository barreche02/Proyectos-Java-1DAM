/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strarwars;

/**
 *
 * @author mnedac
 */
public class Leia extends Dark_Vader{
    protected int diplomacia;
    public Leia(){  
        super();  
        diplomacia=5;
        lado_oscuro=false;
        habilidad_espadaLaser=0;
        habilidad_convencer=5;
    }

    @Override
    public void hablar() {
        System.out.println("hola, soy tu hija");
    }
    
    public final void volarEspacio(){
        System.out.println("cagada de la saga");
    }

    @Override
    public String toString() {
        return super.toString()+" diplomacia = "+diplomacia;
    }

    public int getDiplomacia() {
        return diplomacia;
    }

    public void setDiplomacia(int diplomacia) {
        this.diplomacia = diplomacia;
    }
    
}
