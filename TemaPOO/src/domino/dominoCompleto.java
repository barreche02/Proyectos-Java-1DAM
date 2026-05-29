/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package domino;

/**
 *
 * @author mnedac
 */
public class dominoCompleto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Ficha[]fichas = new Ficha [28];
        int pos=0;
            for (int i = 0; i < 7; i++) {
                for (int j = i; j < 7; j++) {
                    fichas[pos]=new Ficha (i,j);
                    pos++;
                }             
            }
            for (int i = 0; i < fichas.length; i++) {
            fichas[i].mostrar();
        }
          
    }
    
}
