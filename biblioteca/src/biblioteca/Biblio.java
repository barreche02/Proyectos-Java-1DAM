/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

/**
 *
 * @author mnedac
 */
public class Biblio {
    private String nombre;
    private Libro[]libros;
    private int cont;
    
    public Biblio(String nombre) {
        this.nombre = nombre;
        this.libros=new Libro[10];
    }
    
    public void meterLibro(Libro libro){ 
        if(cont<10){
        libros[cont]=libro;
        cont++;   
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Libro[] getLibros() {
        return libros;
    }

    public void setLibros(Libro[] libros) {
        this.libros = libros;
    }

    public int getCont() {
        return cont;
    }

    public void setCont(int cont) {
        this.cont = cont;
    }

    @Override
    public String toString() {
        String respuesta = " libros";
        for(int i=0; i<cont; i++){
            respuesta=respuesta+libros[i];
        }
        return "nombre: "+nombre+respuesta;
    }
    
    
}
