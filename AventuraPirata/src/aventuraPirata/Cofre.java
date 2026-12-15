package aventuraPirata;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Cofre extends Elemento implements Interactuar{
    private boolean cerrado;
    
    public Cofre(int posX, int posY) {
        super();
        letra='C';
        this.posX=posX;
        this.posY=posY;
        cerrado=true;
    }

    @Override
    public void accion() {
        System.out.println("Has abierto un cofre y has ganado 2 monedas.");
        cerrado=false;
    }
    
}
