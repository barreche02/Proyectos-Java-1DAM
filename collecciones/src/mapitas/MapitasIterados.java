/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mapitas;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 *
 * @author mnedac
 */
public class MapitasIterados {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //ITERAR MAPAS
        
        //ITERAR POR CLAVES
        HashMap<Integer,String>prueba = new HashMap<>();    
        prueba.put(1, "Juan");
        prueba.put(4, "Paco");
        prueba.put(3, "Pepe");
        prueba.put(2, "Jose");
        
        for (Integer key : prueba.keySet()){
            System.out.println("clave: "+key + " Valor: "+prueba.get(key));
        }
        
        //SOLO ME INTERESAN LOS VALORES
        for (String i : prueba.values()){
            System.out.println("valor: "+ i);
        }
        
        //ITERAR POR TODOS LOS ELEMENTOS
        for (HashMap.Entry<Integer, String> dato : prueba.entrySet()) {
            Integer clave = dato.getKey();
            String valor = dato.getValue();
            System.out.println("clave: "+ clave + " valor: "+ valor);
        }
        
        //ITERATOR
        Iterator <Integer> it = prueba.keySet().iterator();
        while(it.hasNext()){
            Integer clave = it.next();
            System.out.println("clave: "+ clave + " valor: "+prueba.get(clave));
        }
        
    }
    
}
