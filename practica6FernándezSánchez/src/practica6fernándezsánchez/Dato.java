/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica6fernándezsánchez;

/**
 *
 * @author mnedac
 */
public class Dato {
    String id;
    double valor;
    String unidad;

    public Dato(String id, double valor, String unidad) throws ErrorUnidadException{
        this.id = id;
        this.valor = valor;
        if(unidad.equals("LIBRAS")){
            throw new ErrorUnidadException("unidad no valida");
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
