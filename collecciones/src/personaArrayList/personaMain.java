/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package personaArrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author mnedac
 */
public class personaMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        List<Persona>listaPersonas=new ArrayList<>();
        listaPersonas.add(new Persona("kiko",43,"777"));
        listaPersonas.add(new Persona("juan",83,"888"));
        System.out.println(listaPersonas);
        
        Collections.sort(listaPersonas);
        for(Persona p : listaPersonas){
            System.out.println(p);
        }       
    }
}