package temapoo.pelea;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Jugador {
    private String nombre;
    private int vida;
    private int fuerza;
    private int velocidad;
    
    Jugador(String nombre){
       this.nombre=nombre;
       vida=20;
       fuerza=3;
       velocidad=5;
    }
    
    Jugador(String nombre, int vida){
        this.nombre=nombre;
        this.vida=vida;
        fuerza=3;
        velocidad=5;
    }
    
    int pelear(){
        System.out.println("Peleando...");
        int rand = (int)(Math.random()*4);
        return(fuerza + rand);
    }
    
    void defender(int golpe){
        if(velocidad>golpe){
            System.out.println("Te defiendes bien");
        }else{
            vida=vida-golpe;
        }         
    }
    
    void mostrar(){
        System.out.println("Nombre: "+ nombre+", vida: "+vida);
    }

    public int getVida() {
        return vida;
    }
}
