/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectointerface;

/**
 *
 * @author mnedac
 */
public class ProyectoInterface {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Pajaro p = new Pajaro("pollo");
        p.planear();
        p.prueba();
        Superman s = new Superman(2, 4);
        s.pelear();
        if (p instanceof Volar) {
            System.out.println("siuuuu");
        }
    }

}
