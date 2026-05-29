/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema3;

/**
 *
 * @author mnedac
 */
public class ProbabilidadDado {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       int contador=0;
       int dado=0;
        for (int i = 0; i < 10; i++) {
            dado = (int) (Math.random()*6+1);
            System.out.println(dado);
            if (dado==6) {
                contador++;
            }
            
        }
        System.out.println(contador+"/10");
        System.out.println("la probabilidad de 6 es"+(contador*10)+"%");
    }
    
}
