/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sacoPapas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/**
 *
 * @author mnedac
 */
public class EjercicioListToHash {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String texto = "hola amigo guay amigo guapo hola";
        String[] array = texto.split(" ");
        ArrayList<String> arrayLista = new ArrayList<>();
        Collections.addAll(arrayLista, array);
        HashSet<String>conjunto=new HashSet<>(arrayLista);
        System.out.println(conjunto);
    }
    
}
