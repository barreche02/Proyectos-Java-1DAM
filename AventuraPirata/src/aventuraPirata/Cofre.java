/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aventuraPirata;

/**
 *
 * @author mnedac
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
        System.out.println("Has abierto un cofre y has ganado 2 monedas");
        cerrado=false;
    }
    
}
