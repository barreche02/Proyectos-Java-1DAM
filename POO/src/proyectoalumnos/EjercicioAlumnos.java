package proyectoalumnos;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class EjercicioAlumnos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int resp=0, nota=0, pos=0;
        String nombre;
        Alumno[]alumnos=new Alumno[10];
        //rellenar(alumnos);
        do{
            System.out.println("1. Insertar alumno  2. Ver nota por nombre  3. Ver todos los alumnos  4. Nota media  5. Eliminar alumno por nombre  6. Modificar la nota de un alumno  7. Salir");
            resp=leerEntero(sc);
            switch(resp){
                case 1:
                    System.out.println("Introduce el nombre");
                    nombre=sc.next();
                    System.out.println("Introduce la nota");
                    nota=leerEntero(sc);
                    if(pos<alumnos.length+1){
                    alumnos[pos]=new Alumno(nombre,nota);
                    pos++;   
                    }else{
                        System.out.println("No caben más alumnos");
                    }              
                    break;
                case 2:
                    System.out.println("Introduce el nombre");
                    nombre=sc.next();
                    for (int i = 0; i < alumnos.length; i++) {
                        if(alumnos[i]!=null){
                          if(alumnos[i].getNombre().equalsIgnoreCase(nombre)){
                              System.out.println("Tiene un "+ alumnos[i].getNota());
                            }  
                        }               
                    }
                    break;
                case 3:
                    for (int i = 0; i < alumnos.length; i++) {
                        if(alumnos[i]!=null){
                            System.out.println(alumnos[i]); 
                        }
                    }
                    //System.out.println(Arrays.toString(alumnos));
                    break;
                case 4:
                    int suma=0, contS=0;
                    for (int i = 0; i < alumnos.length; i++) {       
                        if(alumnos[i]!=null){
                            contS++;
                            suma = suma + alumnos[i].getNota();
                        }
                    }
                    System.out.println("La media es: " + suma/contS);
                    break;
                case 5:
                    System.out.println("Introduce el nombre");
                    nombre = sc.next();
                    for (int i = 0; i < alumnos.length; i++) {
                        if(alumnos[i]!=null){
                            if(alumnos[i].getNombre().equalsIgnoreCase(nombre)){
                            alumnos[i]=null;
                            }
                        }                     
                    }
                    break;
                case 6:
                    System.out.println("Introduce el nombre");
                    nombre = sc.next();
                    System.out.println("Introduce la nueva nota");
                    nota = leerEntero(sc);
                    for (int i = 0; i < alumnos.length; i++) {
                        if(alumnos[i]!=null){
                            if(alumnos[i].getNombre().equalsIgnoreCase(nombre)){
                                alumnos[i].setNota(nota);
                            }
                        }
                    }
                    break;
            }
        }while(resp!=7);
    }

    private static void rellenar(Alumno[] alumnos) {
        for (int i = 0; i < alumnos.length; i++) {
            alumnos[i]=new Alumno();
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
