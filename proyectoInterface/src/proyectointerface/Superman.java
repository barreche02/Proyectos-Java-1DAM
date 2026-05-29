/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectointerface;

/**
 *
 * @author mnedac
 */
public class Superman extends Superheroe implements Volar{

    public Superman(int vida, int fuerza) {
        super(vida, fuerza);
    }

    @Override
    public void pelear() {
        vida--;
        fuerza--;
    }

    @Override
    public void planear() {
        System.out.println(gravedad);
        System.out.println("Superman planeando");
    }
    
}
