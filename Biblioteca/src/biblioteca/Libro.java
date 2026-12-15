package biblioteca;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Libro {
    private String nombre;
    private int isb;
    
    public Libro(String nombre, int isb){
        this.nombre=nombre;
        this.isb=isb;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIsb() {
        return isb;
    }

    public void setIsb(int isb) {
        this.isb = isb;
    }

    @Override
    public String toString() {
        return "Libro{" + "nombre=" + nombre + ", isb=" + isb + '}';
    }
    
}
