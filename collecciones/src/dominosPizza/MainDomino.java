/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dominosPizza;

import java.util.Collections;
import java.util.LinkedList;

/**
 *
 * @author mnedac
 */
public class MainDomino {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        LinkedList<Ficha> fichas=new LinkedList<>();
        rellenar(fichas);
        Collections.shuffle(fichas);
        
        LinkedList<Ficha> fichasJ1=new LinkedList<>();
        LinkedList<Ficha> fichasJ2=new LinkedList<>();
        repartir(fichas,fichasJ1,fichasJ2);
        
        Collections.sort(fichasJ1);
        System.out.println(fichasJ1);
        Collections.sort(fichasJ2);
        System.out.println(fichasJ2);
        
        if(fichasJ1.getLast().getPeso() >= fichasJ2.getLast().getPeso()){
            System.out.println("empieza jug1");
        }else{
            System.out.println("empieza jug2");
        }
    }

    private static void rellenar(LinkedList<Ficha> fichas) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j <= i; j++) {
                fichas.add(new Ficha(i,j));
            }
        }
    }

    private static void repartir(LinkedList<Ficha> fichas, LinkedList<Ficha> fichasJ1, LinkedList<Ficha> fichasJ2) {
        for (int i = 0; i < 7; i++) {
            fichasJ1.add(fichas.pollFirst());
            fichasJ2.add(fichas.pollFirst());
        }
    }
    
}
