/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuerpoHumano;

/**
 *
 * @author mnedac
 */
public class Corazon {
    private int latidos;
    private boolean patologia;
    
    public Corazon(){
        latidos=80;
        patologia=false;
    }

    public int getLatidos() {
        return latidos;
    }

    public void setLatidos(int latidos) {
        this.latidos = latidos;
    }

    public boolean isPatologia() {
        return patologia;
    }

    public void setPatologia(boolean patologia) {
        this.patologia = patologia;
    }

    @Override
    public String toString() {
        return "Corazon{" + "latidos=" + latidos + ", patologia=" + patologia + '}';
    }
    
}
