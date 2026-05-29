/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aventuraPirata;

/**
 *
 * @author mnedac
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
        System.out.println("luchando");
    }

    public boolean isVivo() {
        return vivo;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }
    
}
