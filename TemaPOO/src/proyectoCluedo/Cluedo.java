/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectoCluedo;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class Cluedo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Personaje[]personajes=new Personaje[6];
        rellenar(personajes);
        int random = (int) (Math.random()*personajes.length);
        personajes[random].setCulpable(true);
        System.out.println(Arrays.toString(personajes));
        int resp=0, rand;
        String nombre;
        do{
            System.out.println("1.Preguntar  2.Acusar  3.Salir");
            resp=sc.nextInt();
            switch(resp){
                case 1:
                    preguntar(personajes);
                    nombre=sc.next();
                    buscar(personajes, nombre);
                    break;
                case 2:
                    preguntar(personajes);
                    nombre=sc.next();
                    if(nombre.equalsIgnoreCase(personajes[random].getNombre())){
                        System.out.println("has ganado");  
                        resp=3;
                        break;
                    }else{
                        System.out.println("no has acertado");
                        System.out.println("el personaje era: "+ personajes[random].getNombre());  
                        resp=3;
                        break;
                    }
                case 3:
                    System.out.println("adios");
                    break;
                default:
                    System.out.println("opcion no valida");
            }
            if(resp!=3){
            do{
            rand=(int)(Math.random()*6);
            System.out.println("El asesino ha matado a "+personajes[rand].getNombre());
            }while(personajes[rand]==null||personajes[rand].isCulpable());
            personajes[rand]=null;    
            }         
        }while(resp!=3);
    }

    private static void rellenar(Personaje[] personajes) {
        String[]nombres={"Mayordomo","Sr","Sra","Jardinero","Cocinero","Chofer"};
        for (int i = 0; i < personajes.length; i++) {
            personajes[i]=new Personaje(nombres[i]);
        }
    }

    private static void preguntar(Personaje[] personajes) {
        for (int i = 0; i < personajes.length; i++) {
            if(personajes[i]!=null){
                System.out.print(personajes[i]+"  ");
            }
        }
        System.out.println("");
    }

    private static void buscar(Personaje[] personajes, String nombre) {
        for (int i = 0; i < personajes.length; i++) {
            if(personajes[i]!=null&&personajes[i].getNombre().equalsIgnoreCase(nombre)){
                personajes[i].hablar();
            }
        }
    }
    
}
