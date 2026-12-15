package agenda;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class AgendaMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int resp = 0;
        File f = new File("setup.txt");
        do {
            System.out.println("1. Configurar tamaño  2. Insertar contacto  3. Ver contactos  4. Copiar la agenda en mayúsculas  5. Salir");
            resp = leerEntero(sc);
            switch (resp) {
                case 1:
                    String sizeTexto = leer(f);
                    System.out.println("El tamaño es: " + sizeTexto);
                    int size = Integer.parseInt(sizeTexto);
                    System.out.println("¿Cambiar el tamaño? (Y/N)");
                    char letra = sc.next().toUpperCase().charAt(0);
                    if (letra == 'Y') {
                        try {
                            System.out.println("Introduce el nuevo tamaño");
                            int sizeNuevo = leerEntero(sc);
                            if (sizeNuevo > size) {
                                escribir(sizeNuevo, f);
                            }
                        } catch (java.lang.NumberFormatException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    break;
                case 2:
                    size = Integer.parseInt(leer(f));
                    int lineas = contadorLineas();
                    if(lineas<size){
                        System.out.println("Introduce el nombre");
                        String nombre = sc.next();
                        System.out.println("Introduce el teléfono");
                        int telefono = leerEntero(sc);
                        try {
                        Persona p = new Persona(nombre,telefono); 
                        escribirAgenda(p);
                        } catch (LongitudTelefonoException e) {
                        }
                    }else{
                        System.out.println("No caben más contactos");
                    }
                    break;
                case 3:
                    try {
                        BufferedReader br = new BufferedReader(new FileReader("agenda.txt"));
                        String contacto = br.readLine();
                        while(contacto!=null){
                            System.out.println(contacto);
                            contacto=br.readLine();
                        }
                        br.close();
                    } catch (IOException e) {
                        System.out.println("Error con el archivo");
                    }
                    break;
                case 4:
                    try {
                    BufferedReader br = new BufferedReader(new FileReader("agenda.txt"));
                    BufferedWriter bw = new BufferedWriter(new FileWriter("agendaMayus.txt",true));
                    String linea = br.readLine();
                    while(linea!=null){
                        bw.write(linea.toUpperCase());
                        bw.newLine();
                        linea=br.readLine();
                    }
                    bw.close();
                    br.close();
                    } catch (IOException e) {
                        System.out.println("Error con el archivo");
                    }
                    break;
            }
        } while (resp != 5);
        System.out.println("¡Hasta luego!");
    }

    private static String leer(File f) {
        String salida = "";
        try {
            BufferedReader bf = new BufferedReader(new FileReader(f));
            salida = bf.readLine();
            bf.close();
        } catch (IOException e) {
            System.out.println("Error con el archivo");
        }
        return salida;
    }

    private static void escribir(int sizeNuevo, File f) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(f));
            String textoSize = String.valueOf(sizeNuevo);
            bw.write(textoSize);
            bw.close();
        } catch (IOException e) {
            System.out.println("Error con el archivo");
        }
    }

    private static int contadorLineas() {
        int cont=0;
        try {
            BufferedReader br = new BufferedReader(new FileReader("agenda.txt"));
            String linea = br.readLine();
            while(linea!=null){
                cont++;
                linea=br.readLine();
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error con el archivo");
        }
        return cont;
    }

    private static void escribirAgenda(Persona p) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("agenda.txt",true));
            bw.write(p.toString());
            bw.newLine();
            bw.close();
        } catch (IOException e) {
            System.out.println("Error con el archivo");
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
