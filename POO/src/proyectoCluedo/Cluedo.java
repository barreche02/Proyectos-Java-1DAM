package proyectoCluedo;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Cluedo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Personaje[]personajes=new Personaje[6];
        rellenar(personajes);
        int random = (int) (Math.random()*personajes.length);
        personajes[random].setCulpable(true);
        System.out.println("Sospechosos: "+Arrays.toString(personajes));
        int resp=0, rand;
        String nombre;
        do{
            System.out.println("1. Preguntar  2. Acusar  3. Salir");
            resp=leerEntero(sc);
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
                        System.out.println("¡Has ganado!");  
                        resp=3;
                        break;
                    }else{
                        System.out.println("No has acertado");
                        System.out.println("El culpable era: "+ personajes[random].getNombre());  
                        resp=3;
                        break;
                    }
                case 3:
                    System.out.println("Adiós");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
            if(resp!=3){
                if(vivosInocentes(personajes)==0){
                    System.out.println("El asesino ha acabado con todos. Has perdido");
                    System.out.println("El culpable era: "+ personajes[random].getNombre());
                    resp=3;
                }else{
                    do{
                        rand=(int)(Math.random()*6);
                    }while(personajes[rand]==null||personajes[rand].isCulpable());
                    System.out.println("El asesino ha matado a "+personajes[rand].getNombre());
                    personajes[rand]=null;
                }
            }         
        }while(resp!=3);
    }

    private static void rellenar(Personaje[] personajes) {
        String[]nombres={"Mayordomo","Sr","Sra","Jardinero","Cocinero","Chofer"};
        for (int i = 0; i < personajes.length; i++) {
            personajes[i]=new Personaje(nombres[i]);
        }
    }

    private static int vivosInocentes(Personaje[] personajes) {
        int vivos=0;
        for (Personaje p : personajes) {
            if(p!=null&&!p.isCulpable()){
                vivos++;
            }
        }
        return vivos;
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
    

    // Pide un número entero y no deja seguir hasta que se escriba uno válido
    private static int leerEntero(Scanner sc) {
        while (true) {
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Eso no es un número. Prueba otra vez:");
                sc.next();
            }
        }
    }
}
