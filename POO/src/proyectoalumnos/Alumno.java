package proyectoalumnos;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Alumno {
    private String nombre;
    private int nota;

    public Alumno(String nombre, int nota) {
        this.nombre = nombre;
        this.nota = nota;
    }

    public Alumno() {
        nombre="sin nombre";
        nota = 0;
    }
    
    public Alumno (Alumno a){//Constructor de copia
        nombre=a.getNombre();
        nota=a.getNota();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    @Override
    public String toString() {
        return "Alumno{" + "nombre=" + nombre + ", nota=" + nota + '}';
    }
    
    
}
