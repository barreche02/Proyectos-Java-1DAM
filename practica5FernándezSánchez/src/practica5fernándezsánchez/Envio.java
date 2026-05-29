/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica5fernándezsánchez;

/**
 *
 * @author mnedac
 */
public class Envio {
    protected int distancia;
    protected double peso;
    public Envio(int distancia, double peso){
        this.distancia=distancia;
        this.peso=peso;
    }

    public int getDistancia() {
        return distancia;
    }

    public void setDistancia(int distancia) {
        this.distancia = distancia;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
    public double calcularCosto(double peso){
        return 5 + (peso*0.5);
    }
    
    public int estimarDiasEntrega(int distancia){
        int dias=0;
        do{
            dias++;
            distancia=distancia-100;
        }while(distancia>0);
        return dias;
    }

    @Override
    public String toString() {
        return "Envio{" + "distancia=" + distancia + ", peso=" + peso + '}';
    }

}
