package aventuraPirata;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Pirata extends Elemento implements Pelear{

    private boolean vivo = true;
    public Pirata(int posX, int posY) {
        super();
        this.posX=posX;
        this.posY=posY;
        letra='P';
    }

    @Override
    public void luchar() {
        System.out.println("Luchando...");
    }

    public boolean isVivo() {
        return vivo;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }
    
}
