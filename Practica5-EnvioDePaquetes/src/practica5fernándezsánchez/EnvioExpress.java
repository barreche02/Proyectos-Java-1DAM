package practica5fernándezsánchez;

/**
 *
 * @author Roberto Fernández Sánchez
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
