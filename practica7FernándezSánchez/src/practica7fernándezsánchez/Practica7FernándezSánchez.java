/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica7fernándezsánchez;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 *
 * @author mnedac
 */
public class Practica7FernándezSánchez {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Carta> mazoPrincipal = new ArrayList<>();
        int valor;
        int randPalo;
        String palo = "";

        while (mazoPrincipal.size() < 52) {
            valor = (int) (Math.random() * 12 + 1);
            randPalo = (int) (Math.random() * 4 + 1);
            switch (randPalo) {
                case 1:
                    palo = "Corazones";
                    break;
                case 2:
                    palo = "Diamantes";
                    break;
                case 3:
                    palo = "Treboles";
                    break;
                case 4:
                    palo = "Picas";
                    break;
            }
            mazoPrincipal.add(new Carta(palo, valor));
        }

        for (int i = 0; i < 10; i++) {
            mazoPrincipal.add(mazoPrincipal.get(i));
        }

        Collections.shuffle(mazoPrincipal);
        //mostrarMazo(mazoPrincipal);

        HashSet<Carta> mazoFinal = new HashSet<>(mazoPrincipal);
            
            
        
        System.out.println("mazo final: " + mazoFinal);
        
        HashSet<Carta>base=new HashSet<>();
        HashSet<Carta>mazoDuplicados=new HashSet<>();

        for (Carta c : mazoPrincipal) {
            if(base.add(c)){
                base.add(c);
            }else{
                mazoDuplicados.add(c);
            }
        }
        System.out.println("mazo duplicados "+mazoDuplicados);
        
        TreeSet<Carta> cartasCor = new TreeSet<>();
        TreeSet<Carta> cartasDiam = new TreeSet<>();
        TreeSet<Carta> cartasTreb = new TreeSet<>();
        TreeSet<Carta> cartasPic = new TreeSet<>();

        for (Carta c : mazoFinal) {
            if (c.getPalo().equalsIgnoreCase("Corazones")) {
                cartasCor.add(c);
            } else if (c.getPalo().equalsIgnoreCase("Diamantes")) {
                cartasDiam.add(c);
            } else if (c.getPalo().equalsIgnoreCase("Treboles")) {
                cartasTreb.add(c);
            } else if (c.getPalo().equalsIgnoreCase("Picas")) {
                cartasPic.add(c);
            }
        }
        System.out.println("cartas corazones " + cartasCor);
        System.out.println("cartas diamantes " + cartasDiam);
        System.out.println("cartas treboles " + cartasTreb);
        System.out.println("cartas picas " + cartasPic);
        System.out.println("");
        
        TreeMap<String, TreeSet> mapaCartas = new TreeMap<>();
        mapaCartas.put("Corazones", cartasCor);
        mapaCartas.put("Diamantes", cartasDiam);
        mapaCartas.put("Treboles", cartasTreb);
        mapaCartas.put("Picas", cartasPic);

        System.out.println("mapa: " + mapaCartas);
        
        System.out.println("introduce el palo a eliminar");
        String resp=sc.next();
        switch(resp.toLowerCase()){
            case "corazones":
                mapaCartas.put("Corazones", null);
                break;
            case "diamantes":
                mapaCartas.put("Diamantes", null);
                break;
            case "treboles":
                mapaCartas.put("Treboles", null);
                break;
            case "picas":
                mapaCartas.put("Picas", null);
                break;
            default:
                System.out.println("palo no valido");
                break;
        }
        System.out.println(mapaCartas);
        
    }

    private static void mostrarMazo(ArrayList<Carta> mazo) {
        Iterator<Carta> it = mazo.iterator();
        while (it.hasNext()) {
            System.out.print(it.next());
        }
    }

}
