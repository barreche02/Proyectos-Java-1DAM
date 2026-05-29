/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoCluedo;

/**
 *
 * @author mnedac
 */
public class Personaje {
    private String nombre;
    private String localizacion;
    private boolean culpable;
    
    public Personaje(String nombre){
        this.nombre=nombre;
        culpable=false;
        switch(nombre){
            case "Mayordomo":
            localizacion="Salon";
            break;
            case "Sr":
            localizacion="Despacho";
            break;
            case "Sra":
            localizacion="Dormitorio";
            break;
            case "Jardinero":
            localizacion="Jardin";
            break;
            case "Cocinero":
            localizacion="Cocina";
            break;
            case "Chofer":
            localizacion="Cochera";          
    }
        
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLocalizacion() {
        return localizacion;
    }

    public void setLocalizacion(String localizacion) {
        this.localizacion = localizacion;
    }

    public boolean isCulpable() {
        return culpable;
    }

    public void setCulpable(boolean culpable) {
        this.culpable = culpable;
    }

    @Override
    public String toString() {
        return nombre;
    }

    public void hablar() {
        String[]sitios={"Salon","Despacho","Dormitorio","Jardin","Cocina","Cochera"};
        if(!culpable){
        System.out.println(localizacion);      
        }else{
            System.out.println(sitios[(int)(Math.random())*6]);
        }
        
    }
    
}
