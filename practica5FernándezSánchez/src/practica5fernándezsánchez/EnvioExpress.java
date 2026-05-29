/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica5fernándezsánchez;

/**
 *
 * @author mnedac
 */
public class EnvioExpress extends Envio{
    private int prioridad;
    public EnvioExpress(int distancia, double peso, int prioridad){
    super(distancia, peso);
    this.prioridad=prioridad;
}

    @Override
    public int estimarDiasEntrega(int distancia) {
        int dias=0;
        dias=(super.estimarDiasEntrega(distancia))/2; 
        return dias;
    }

    @Override
    public double calcularCosto(double peso) {
        double costo=0;
        if(prioridad==1){
           costo = super.calcularCosto(peso)+15;
        }else if (prioridad==2||prioridad==3){
            costo = super.calcularCosto(peso)+10;
        }
        return costo; 
    }

    @Override
    public void setPeso(double peso) {
        super.setPeso(peso); 
    }

    @Override
    public double getPeso() {
        return super.getPeso(); 
    }

    @Override
    public void setDistancia(int distancia) {
        super.setDistancia(distancia); 
    }

    @Override
    public int getDistancia() {
        return super.getDistancia(); 
    }
    
    
}
