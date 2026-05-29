/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aduana;

import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class EntrarEspaña {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /*Persona p1 = new Persona("kiko","777");
        Persona p2 = new Persona("kiko","777");
        if(p1.equals(p2)){
            System.out.println("son iguales");
        }else{
            System.out.println("no son iguales");
        }*/
        Scanner sc = new Scanner(System.in);
        int resp = 0, pos = 0;
        String nombre, dni;
        boolean dniCorrecto = false;
        Persona[] personas = new Persona[20];
        char letra;
        do {
            System.out.println("1.Entrada  2.Mostrar todas las personas  3.Busqueda por nombre  4.Busqueda por dni  5.Salir");
            resp = sc.nextInt();
            switch (resp) {
                case 1:
                    System.out.println("cual es tu nombre?");
                    nombre = sc.next();
                    do {
                        System.out.println("cual es tu dni?");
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
                                    System.out.println("no puede salir mas gente");
                                }
                            } else {
                                System.out.println("dni no valido pa tu casa");
                            }
                        } else {
                            System.out.println("dni no valido pa tu casa");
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
                    System.out.println("introduce el nombre");
                    nombre = sc.next();
                    for (int i = 0; i < personas.length; i++) {
                        if (personas[i] != null) {
                            if (personas[i].getNombre().equalsIgnoreCase(nombre)) {
                                System.out.println("Su nombre es: " + personas[i].getNombre() + " Y su dni es: " + personas[i].getDni());
                            }
                        }
                    }
                    break;
                case 4:
                    System.out.println("introduce el dni");
                    dni = sc.next();
                    for (int i = 0; i < personas.length; i++) {
                        if (personas[i] != null) {
                            if (personas[i].getDni().equalsIgnoreCase(dni)) {
                                System.out.println("Su nombre es: " + personas[i].getNombre() + " Y su dni es: " + personas[i].getDni());
                            }
                        }
                    }
                    break;
            }
        } while (resp != 5);
    }

}
