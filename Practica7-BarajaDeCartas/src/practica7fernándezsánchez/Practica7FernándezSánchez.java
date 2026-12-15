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
 * @author Roberto Fernández Sánchez
 */
public class Practica7FernándezSánchez {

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
                    palo = "Tréboles";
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
            
            
        
        System.out.println("Mazo final: " + mazoFinal);
        
        HashSet<Carta>base=new HashSet<>();
        HashSet<Carta>mazoDuplicados=new HashSet<>();

        for (Carta c : mazoPrincipal) {
            if(base.add(c)){
                base.add(c);
            }else{
                mazoDuplicados.add(c);
            }
        }
        System.out.println("Mazo de duplicados: "+mazoDuplicados);
        
        TreeSet<Carta> cartasCor = new TreeSet<>();
        TreeSet<Carta> cartasDiam = new TreeSet<>();
        TreeSet<Carta> cartasTreb = new TreeSet<>();
        TreeSet<Carta> cartasPic = new TreeSet<>();

        for (Carta c : mazoFinal) {
            if (c.getPalo().equalsIgnoreCase("Corazones")) {
                cartasCor.add(c);
            } else if (c.getPalo().equalsIgnoreCase("Diamantes")) {
                cartasDiam.add(c);
            } else if (c.getPalo().equalsIgnoreCase("Tréboles")) {
                cartasTreb.add(c);
            } else if (c.getPalo().equalsIgnoreCase("Picas")) {
                cartasPic.add(c);
            }
        }
        System.out.println("Cartas de corazones: " + cartasCor);
        System.out.println("Cartas de diamantes: " + cartasDiam);
        System.out.println("Cartas de tréboles: " + cartasTreb);
        System.out.println("Cartas de picas: " + cartasPic);
        System.out.println("");
        
        TreeMap<String, TreeSet> mapaCartas = new TreeMap<>();
        mapaCartas.put("Corazones", cartasCor);
        mapaCartas.put("Diamantes", cartasDiam);
        mapaCartas.put("Tréboles", cartasTreb);
        mapaCartas.put("Picas", cartasPic);

        System.out.println("Mapa: " + mapaCartas);
        
        System.out.println("Introduce el palo que quieres eliminar");
        String resp=sc.next();
        switch(resp.toLowerCase()){
            case "corazones":
                mapaCartas.put("Corazones", null);
                break;
            case "diamantes":
                mapaCartas.put("Diamantes", null);
                break;
            case "treboles": case "tréboles":
                mapaCartas.put("Tréboles", null);
                break;
            case "picas":
                mapaCartas.put("Picas", null);
                break;
            default:
                System.out.println("Palo no válido");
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
