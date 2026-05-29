/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package temapoo.pelea;

/**
 *
 * @author mnedac
 */
public class MonsterMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Monster m = new Monster("demogorgon", 30, 5);
        Jugador j1 = new Jugador("kiko",10);
        Jugador j2 = new Jugador("dani",8);
        int golpem = m.pelear();
        j1.defender(golpem);
        j2.defender(golpem);
        int golpe1 = j1.pelear();
        m.defender();
        int golpe2 = j2.pelear();
        m.defender();
        j1.mostrar();
        j2.mostrar();
        m.mostrar();
    }
    
}
