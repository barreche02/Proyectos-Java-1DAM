/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sacoPapas;

import arbolito.Persona;
import java.util.HashSet;
import java.util.LinkedHashSet;
import static java.util.LinkedHashSet.newLinkedHashSet;

/**
 *
 * @author mnedac
 */
public class EjercicioSumasHash {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        HashSet<Integer>conjunto1=new HashSet<>();
        HashSet<Integer>conjunto2=new HashSet<>();
        conjunto1.add(7);
        conjunto1.add(8);
        conjunto1.add(9);
        conjunto1.add(4);
        conjunto1.add(5);
        conjunto2.add(2);
        conjunto2.add(3);
        conjunto2.add(4);
        conjunto2.add(6);
        conjunto2.add(9);
        conjunto2.add(1);
        
        HashSet<Integer>conjunto3=new HashSet<>(conjunto1);
        conjunto3.addAll(conjunto2);
        System.out.println(conjunto3);
        
        HashSet<Integer>conjunto4=new HashSet<>(conjunto1);
        conjunto4.retainAll(conjunto2);
        System.out.println(conjunto4);
        
        HashSet<Integer>conjunto5=new HashSet<>(conjunto1);
        for(Integer i : conjunto2){
            if(!conjunto5.contains(i)){
                conjunto5.add(i);
            }else{
                conjunto5.remove(i);
            }
        }
        System.out.println(conjunto5);
        
        
        LinkedHashSet<String>conjLink=new LinkedHashSet<>();
        conjLink.add("Salva");
        conjLink.add("Ale");
        conjLink.add("Leonor");
        conjLink.add("BenitoCamelas");
        conjLink.add("YoniMelavo");
        System.out.println(conjLink);

        LinkedHashSet<Persona>conjPers= new LinkedHashSet<>();
        conjPers.add(new Persona("Lorenzo",18,'M'));
    }
    
}
