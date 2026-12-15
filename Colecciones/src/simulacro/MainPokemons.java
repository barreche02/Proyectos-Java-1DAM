package simulacro;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;
import java.util.TreeSet;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class MainPokemons {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<Pokemon>listaPokemon=new LinkedList<>();
        while(listaPokemon.size()<10){
            System.out.println("Introduce el nombre del Pokémon");
            String nombre=sc.next();
            listaPokemon.add(new Pokemon(nombre));
        }
        Collections.shuffle(listaPokemon);
        LinkedList<Pokemon>pokemons1=new LinkedList<>();
        LinkedList<Pokemon>pokemons2=new LinkedList<>();
        LinkedList<Pokemon>pokemons3=new LinkedList<>();
        for (int i = 0; i < 3; i++) {
            pokemons1.add(listaPokemon.get(i));
            pokemons2.add(listaPokemon.get(i+3));
            pokemons3.add(listaPokemon.get(i+6));    
        }
        
        HashSet<Jugador>jugadores=new HashSet<>();
        int cont=0;
        while(jugadores.size()<3){
            System.out.println("Introduce el nombre del jugador");
            String nombre=sc.next();
            if(cont==0){
                jugadores.add(new Jugador(nombre,pokemons1));    
            }else if(cont==1){
                jugadores.add(new Jugador(nombre,pokemons2));
            }else{
                jugadores.add(new Jugador(nombre,pokemons3));
            }
            cont++;
        }
        System.out.println(jugadores);
        
        HashSet<Pokemon>coleccionPokemons=new HashSet<>(listaPokemon);
        System.out.println(coleccionPokemons);
        
        TreeSet<Pokemon>AlfabeticoPokemons=new TreeSet<>(coleccionPokemons);
        System.out.println(AlfabeticoPokemons);
        
        LinkedList<Jugador>listaJugadores=new LinkedList<>(jugadores);
        HashMap<Integer,Jugador>mapaPokemon=new HashMap<>();
        for (int i = 0; i < listaJugadores.size(); i++) {
            mapaPokemon.put(i, listaJugadores.get(i));
        }
        System.out.println(mapaPokemon);
        
        mapaPokemon.put(2, null);
        System.out.println(mapaPokemon);
        
        HashSet<Pokemon>conjunto=new HashSet<>(listaPokemon);
        Iterator <Pokemon> it = conjunto.iterator();
        while(it.hasNext()){
            Pokemon p = it.next();
            if(p.getNombre().equals("pikachu")){
                it.remove();
            }
        }
    }
    
}
