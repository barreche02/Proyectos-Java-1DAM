package aduana;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class EntrarEspaña {

    public static void main(String[] args) {
        /*Persona p1 = new Persona("kiko","777");
        Persona p2 = new Persona("kiko","777");
        if(p1.equals(p2)){
            System.out.println("Son iguales");
        }else{
            System.out.println("No son iguales");
        }*/
        Scanner sc = new Scanner(System.in);
        int resp = 0, pos = 0;
        String nombre, dni;
        boolean dniCorrecto = false;
        Persona[] personas = new Persona[20];
        char letra;
        do {
            System.out.println("1. Entrada  2. Mostrar todas las personas  3. Búsqueda por nombre  4. Búsqueda por DNI  5. Salir");
            resp = leerEntero(sc);
            switch (resp) {
                case 1:
                    System.out.println("¿Cuál es tu nombre?");
                    nombre = sc.next();
                    do {
                        System.out.println("¿Cuál es tu DNI?");
                        String palabra = sc.next();
                        if (palabra.length() == 9) {
                            letra = palabra.charAt(8);
                            if ((Character.isLetter(letra))) {
                                dni = palabra;
                                dniCorrecto = true;
                                if (pos < personas.length + 1) {
                                    personas[pos] = new Persona(nombre, dni);
                                    pos++;
                                } else {
                                    System.out.println("No puede entrar más gente");
                                }
                            } else {
                                System.out.println("DNI no válido: no puedes entrar");
                            }
                        } else {
                            System.out.println("DNI no válido: no puedes entrar");
                        }
                    } while (dniCorrecto = false);
                    break;
                case 2:
                    for (int i = 0; i < personas.length; i++) {
                        if (personas[i] != null) {
                            System.out.println(personas[i]);
                        }
                    }
                    break;
                case 3:
                    System.out.println("Introduce el nombre");
                    nombre = sc.next();
                    for (int i = 0; i < personas.length; i++) {
                        if (personas[i] != null) {
                            if (personas[i].getNombre().equalsIgnoreCase(nombre)) {
                                System.out.println("Su nombre es: " + personas[i].getNombre() + " y su DNI es: " + personas[i].getDni());
                            }
                        }
                    }
                    break;
                case 4:
                    System.out.println("Introduce el DNI");
                    dni = sc.next();
                    for (int i = 0; i < personas.length; i++) {
                        if (personas[i] != null) {
                            if (personas[i].getDni().equalsIgnoreCase(dni)) {
                                System.out.println("Su nombre es: " + personas[i].getNombre() + " y su DNI es: " + personas[i].getDni());
                            }
                        }
                    }
                    break;
            }
        } while (resp != 5);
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
