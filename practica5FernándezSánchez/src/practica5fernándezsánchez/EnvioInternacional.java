/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica5fernándezsánchez;

/**
 *
 * @author mnedac
 */
public class EnvioInternacional extends Envio{
    private boolean aduana;
    public EnvioInternacional(int distancia, double peso){
        super(distancia, peso);
    }

    @Override
    public int estimarDiasEntrega(int distancia) {
        int dias=0;
        if(peso>50){
            System.out.println("Exceso de peso");
            dias=-1;
        }else{
            dias=super.estimarDiasEntrega(distancia)+3;
        }
        return dias;
    }

    @Override
    public double calcularCosto(double peso) {
        double costo=0;
        if(peso>50){
            System.out.println("Exceso de peso");
            costo=-1;
        }else{
            costo=super.calcularCosto(peso)*1.2;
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
