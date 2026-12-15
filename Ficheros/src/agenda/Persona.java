package agenda;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Persona {
    private String nombre;
    private int telefono;

    public Persona(String nombre, int telefono) throws LongitudTelefonoException{
        this.nombre = nombre;
        if(telefono>99999||telefono<10000){
            throw new LongitudTelefonoException("El teléfono debe tener 5 cifras");
        }
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return nombre +":"+ telefono;
    }
    
    
}
