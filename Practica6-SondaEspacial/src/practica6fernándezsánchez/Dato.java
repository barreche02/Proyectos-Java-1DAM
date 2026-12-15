package practica6fernándezsánchez;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Dato {
    private String id;
    private double valor;
    private String unidad;

    public Dato(String id, double valor, String unidad) throws ErrorUnidadException{
        this.id = id;
        this.valor = valor;
        if(unidad.equals("LIBRAS")){
            throw new ErrorUnidadException("Unidad no válida");
        }
        this.unidad = unidad;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    @Override
    public String toString() {
        return id+":"+valor+":"+unidad;
    }
    
    
}
