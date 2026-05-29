/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sacoPapas;

import arbolito.Persona;
import java.util.HashSet;

/**
 *
 * @author mnedac
 */ 
public class MainSet {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        HashSet<Integer>conjuntoNumeros=new HashSet<>();
        conjuntoNumeros.add(7);
        conjuntoNumeros.add(12);
        conjuntoNumeros.add(20);
        conjuntoNumeros.add(3);
        conjuntoNumeros.add(7);
        System.out.println(conjuntoNumeros);
        
        HashSet<String>conjuntoNombres=new HashSet<>();
        conjuntoNombres.add("Pepe");
        conjuntoNombres.add("Juan");
        conjuntoNombres.add("Leonor");
        conjuntoNombres.add("Leonor");
        System.out.println(conjuntoNombres);
        
        for (String nom: conjuntoNombres) {
            System.out.println(nom.hashCode());
        }
        
        HashSet<Persona>personas=new HashSet<>();
        personas.add(new Persona("Lorenzo",30,'H'));
        personas.add(new Persona("Andrea",28,'M'));
        personas.add(new Persona("Ale",26,'H'));
        personas.add(new Persona("Lorenzo",30,'H'));
        personas.add(new Persona("Lorenzo",30,'M'));
        System.out.println(personas);
    }
    
}
