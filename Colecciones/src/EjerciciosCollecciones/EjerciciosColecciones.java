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
 * @author Roberto Fernández Sánchez
 */
public class EjerciciosColecciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //20 números aleatorios, que pueden repetirse, en orden de inserción
        ArrayList<Integer> listaNumeros = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            int rand = (int) (Math.random()*100);
            listaNumeros.add(rand);
        }
        System.out.println(listaNumeros);
        //Números aleatorios, que pueden repetirse, en orden ascendente
        Collections.sort(listaNumeros);
        System.out.println(listaNumeros);
        System.out.println("");
        
        
        //20 números aleatorios sin repetir, en orden descendente
        TreeSet<Integer> listaNumeros2 = new TreeSet<>();
        while(listaNumeros2.size()<20){
            int rand = (int) (Math.random()*100);
            listaNumeros2.add(rand);
        }
        System.out.println(listaNumeros2.descendingSet());
        System.out.println("");
        
        /*
        //Introducir por teclado nombres hasta escribir "fin", sin repetirlos y conservando el orden de inserción
        
        LinkedHashSet<String>listaNombres=new LinkedHashSet<>();
        String nombre="";
        System.out.println("Introduce un nombre (escribe fin para terminar)");
        nombre=sc.next();
        while(!nombre.equals("fin")){
            listaNombres.add(nombre);
            System.out.println("Introduce un nombre (escribe fin para terminar)");
            nombre=sc.next();      
        }
        System.out.println(listaNombres);
        //Ordenada
        TreeSet<String>colTree=new TreeSet<>(listaNombres);
        System.out.println(colTree);
        */
        
        //Función que devuelve true si todos los elementos del conjunto 2 están en el 1
        HashSet<Integer> conj1 = new HashSet<>();
        conj1.add(1);
        conj1.add(2);
        conj1.add(3);
        conj1.add(4);
        HashSet<Integer> conj2 = new HashSet<>();
        conj2.add(1);
        conj2.add(2);     
        System.out.println(inlcuido(conj1,conj2));
        
        
        //Introduce 6 palabras, recorre el conjunto y elimina las de 5 letras
        LinkedHashSet<String> conj5 = new LinkedHashSet<>();
        
        for (int i = 0; i < 6; i++) {
            System.out.println("Introduce el código");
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
