package aventuraPirata;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public abstract class Elemento {
    protected char letra;
    protected int posX;
    protected int posY;

    public Elemento() {
    }

    public char getLetra() {
        return letra;
    }

    public void setLetra(char letra) {
        this.letra = letra;
    }

    public int getPosX() {
        return posX;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public int getPosY() {
        return posY;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }

    @Override
    public String toString() {
        return "" + letra;
    }
    
}
