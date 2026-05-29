/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mapitas;

import java.util.LinkedHashMap;
import java.util.TreeMap;

/**
 *
 * @author mnedac
 */
public class MapitaslinkeadosyArbolitos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        LinkedHashMap<String,String>mapaLink=new LinkedHashMap<>();             //insercion
        mapaLink.put("Amarillo", "Ale");
        mapaLink.put("rojo", "Fede");
        mapaLink.put("Azul", "Samu");
        System.out.println(mapaLink);
        
        TreeMap<String,String>mapaTree=new TreeMap<>();                         //alfabetico clave
        mapaTree.put("Spain", "toros");
        mapaTree.put("Alemania", "muro");
        mapaTree.put("Belgica", "pis");
        System.out.println(mapaTree);
        
        TreeMap<Persona,Integer>arbolPersonas=new TreeMap<>();                  //clave-necesita comparable
        arbolPersonas.put(new Persona("Leo",18,"77"),1);
        arbolPersonas.put(new Persona("Oli",20,"66"),2);
        arbolPersonas.put(new Persona("Fede",23,"77"),3);
        arbolPersonas.put(new Persona("Leo",18,"77"),4);
        System.out.println(arbolPersonas);
        
        
    }
    
}
