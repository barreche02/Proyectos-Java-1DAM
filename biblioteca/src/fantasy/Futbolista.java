/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fantasy;

/**
 *
 * @author mnedac
 */
public class Futbolista {
    private String nombre;
    private int puntuacion;
    private String posicion;
    private double dinero;
    private String equipo;
    
    public Futbolista(String nombre, String posicion, String equipo){
        this.nombre=nombre;
        this.posicion=posicion;
        this.equipo=equipo;
        dinero=Math.random()*1000000;
        puntuacion=(int)(Math.random()*100);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }

    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public double getDinero() {
        return dinero;
    }

    public void setDinero(double dinero) {
        this.dinero = dinero;
    }

    public String getEquipo() {
        return equipo;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
    }

    @Override
    public String toString() {
        return "Futbolista{" + "nombre=" + nombre + ", puntuacion=" + puntuacion + ", posicion=" + posicion + ", dinero=" + dinero + ", equipo=" + equipo + '}';
    }
    
}

