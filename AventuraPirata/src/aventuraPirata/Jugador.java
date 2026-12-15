package aventuraPirata;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Jugador extends Elemento implements Pelear{
    private int vida=20;

    public Jugador() {
        super();
        letra='J';
        posX=0;
        posY=0;
    }
    
    @Override
    public void luchar() {
        System.out.println("Peleando con el pirata...");
        int ra = (int)(Math.random()*3);
        vida-=ra;
        System.out.println("Vida restante: "+vida);
    }
    
}
