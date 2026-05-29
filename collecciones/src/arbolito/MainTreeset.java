/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arbolito;

import java.util.TreeSet;

/**
 *
 * @author mnedac
 */
public class MainTreeset {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        TreeSet<Integer>conjuntoTree=new TreeSet<>();
        conjuntoTree.add(7);
        conjuntoTree.add(8);
        conjuntoTree.add(3);
        conjuntoTree.add(5);
        System.out.println(conjuntoTree);
        
        TreeSet<String>nombresTree=new TreeSet<>();
        nombresTree.add("Leonor");
        nombresTree.add("Almudena");
        nombresTree.add("Zoe");
        nombresTree.add("Zoe");
        System.out.println(nombresTree);
        
        TreeSet<Persona>personasTree=new TreeSet<>();
        personasTree.add(new Persona("pepe",15,'M'));
        personasTree.add(new Persona("salva",85,'M'));
        System.out.println(personasTree);
        
        
    }
    
}
