/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package brawlstars;

/**
 *
 * @author mnedac
 */
public abstract class Brawler {
    protected int salud;
    protected int daño;
    protected String nombre;
    
    public Brawler(int salud, int daño, String nombre) throws BrawlException{
        if(salud<=0){
            throw new BrawlException("SABOTAJE! La salud de "+nombre+ " no puede ser "+salud);
        }
        this.salud=salud;
        this.daño=daño;
        this.nombre=nombre;
    }
    
    public void mostrarInfo(){
        System.out.println("tienes "+salud+" de salud "+daño+" de daño y tu nombre es "+nombre);
    }
    
    public abstract void usarSuper();
}
