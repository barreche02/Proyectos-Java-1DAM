/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aviones;

import java.util.Arrays;

/**
 *
 * @author mnedac
 */
public class Avion {
    private String modelo;
    private Motor[]motores;
    private Piloto p;
    public Avion(String modelo, int size){
        this.modelo=modelo;
        motores=new Motor[size];
        for (int i = 0; i < motores.length; i++) {
            motores[i]=new Motor();
        }
    }    
    public void asignarPiloto(Piloto p){
         this.p=p;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Motor[] getMotores() {
        return motores;
    }

    public void setMotores(Motor[] motores) {
        this.motores = motores;
    }

    public Piloto getP() {
        return p;
    }

    public void setP(Piloto p) {
        this.p = p;
    }

    @Override
    public String toString() {
        return "Avion{" + "modelo=" + modelo + ", motores=" + Arrays.toString(motores) + " "+ p + '}';
    }
    
}
