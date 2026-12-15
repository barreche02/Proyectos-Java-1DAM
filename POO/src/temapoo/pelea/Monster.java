package temapoo.pelea;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Monster {
    private int vida;
    private int fuerza;
    private String nombre;
    
    Monster(String nombre, int vida, int fuerza){
       this.nombre=nombre;
       this.fuerza=fuerza;
       this.vida=vida;
    }
    
    int pelear(){
        
       return(fuerza);
    }
    
    void defender(){
        vida = vida-2;
    }
    
    void mostrar(){
        System.out.println("Nombre: "+nombre+", vida: "+vida);
    }
}
