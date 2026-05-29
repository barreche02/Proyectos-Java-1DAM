/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosCollecciones;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Scanner;
import java.util.TreeSet;

/**
 *
 * @author mnedac
 */
public class EjerciciosColecciones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //20 numeros aleatorios repetibles en orden de insercion
        ArrayList<Integer> listaNumeros = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            int rand = (int) (Math.random()*100);
            listaNumeros.add(rand);
        }
        System.out.println(listaNumeros);
        //numeros aleatorios repetibles en orden ascendente
        Collections.sort(listaNumeros);
        System.out.println(listaNumeros);
        System.out.println("");
        
        
        //20 numeros aleatorios no repetibles en orden descendiente
        TreeSet<Integer> listaNumeros2 = new TreeSet<>();
        while(listaNumeros2.size()<20){
            int rand = (int) (Math.random()*100);
            listaNumeros2.add(rand);
        }
        System.out.println(listaNumeros2.descendingSet());
        System.out.println("");
        
        /*
        //introducir por teclado una serie de nombres hasta q se ponga fin, conservar orden insercion y no se repiten
        
        LinkedHashSet<String>listaNombres=new LinkedHashSet<>();
        String nombre="";
        System.out.println("introduce un nombre (fin=termina)");
        nombre=sc.next();
        while(!nombre.equals("fin")){
            listaNombres.add(nombre);
            System.out.println("introduce un nombre (fin=termina)");
            nombre=sc.next();      
        }
        System.out.println(listaNombres);
        //ordenada
        TreeSet<String>colTree=new TreeSet<>(listaNombres);
        System.out.println(colTree);
        */
        
        //funcion que devuelve true/false si los elementos del conjunto2 estan en el 1
        HashSet<Integer> conj1 = new HashSet<>();
        conj1.add(1);
        conj1.add(2);
        conj1.add(3);
        conj1.add(4);
        HashSet<Integer> conj2 = new HashSet<>();
        conj2.add(1);
        conj2.add(2);     
        System.out.println(inlcuido(conj1,conj2));
        
        
        //introduce 6 palabras y recorrer el conjunto y elimina los elementos de tamaño 5
        LinkedHashSet<String> conj5 = new LinkedHashSet<>();
        
        for (int i = 0; i < 6; i++) {
            System.out.println("introduce el codigo");
            conj5.add(sc.next());
        }
        Iterator <String> it = conj5.iterator();
        while(it.hasNext()){
            if(it.next().length()==5){
                it.remove();
            }
        }
        System.out.println(conj5);
    }

    private static boolean inlcuido(HashSet<Integer> conj1, HashSet<Integer> conj2) {
        return conj1.containsAll(conj2);
    }


    
}
