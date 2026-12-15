package colecciones;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Colecciones {

    public static void main(String[] args) {
        ArrayList<String> listaNombres = new ArrayList<>();
        ArrayList<Integer> listaNum = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        listaNum.add(5);
        listaNum.add(3);
        listaNum.add(0,7);
        /*
        
        System.out.println(listaNum);
        
        //listaNum.clear();
        
        System.out.println(listaNum.contains(7));
        
        System.out.println(listaNum.get(1));
        
        System.out.println(listaNum.indexOf(5));
        
        //listaNum.remove(2);                                                   //Puede ser un índice o un objeto; si existen los dos, usa la posición
        //System.out.println(listaNum);
        
        listaNum.set(0, 8);                                                     
        System.out.println(listaNum);
        
        System.out.println(listaNum.size());
*/
        /*
        String nombre;
            for (int i = 0; i < 5; i++) {
                System.out.println("Introduce un nombre");
                nombre=sc.next();
                listaNombres.add(nombre);
        }
            System.out.println(listaNombres);
*/ 
        String[]arrayNom={"pepe","juan","miguel","pacho","leonor","leonor","juan"};
        Collections.addAll(listaNombres, arrayNom);
        System.out.println(listaNombres);
        /*
        for (int i = 0; i < listaNombres.size(); i++) {
            if(listaNombres.get(i).equals("leonor")){
                listaNombres.remove(i);
            }
            if(i%2==0){
                System.out.println(listaNombres.get(i));
            }
        }
        */
        Iterator<String> it = listaNombres.iterator();
        while(it.hasNext()){
            String nomb = it.next();                                            //next devuelve el valor de la posición actual y pasa a la siguiente
            if(nomb.equalsIgnoreCase("leonor")){
                it.remove();
            }
        }
        System.out.println(listaNombres);
                
        Collections.sort(listaNum);
        System.out.println(listaNum);
        Collections.reverse(listaNum);
        System.out.println(listaNum);
        Collections.sort(listaNombres);
        System.out.println(listaNombres);
        
        
    }
    
}
