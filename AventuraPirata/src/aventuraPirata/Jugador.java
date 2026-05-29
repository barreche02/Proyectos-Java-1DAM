/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aventuraPirata;

/**
 *
 * @author mnedac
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
        System.out.println("Peleando con el pirata");
        int ra = (int)(Math.random()*3);
        vida-=ra;
        System.out.println("Vida restante = "+vida);
    }
    
}
