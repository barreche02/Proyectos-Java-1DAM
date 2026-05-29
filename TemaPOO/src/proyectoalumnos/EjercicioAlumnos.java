/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectoalumnos;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class EjercicioAlumnos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int resp=0, nota=0, pos=0;
        String nombre;
        Alumno[]alumnos=new Alumno[10];
        //rellenar(alumnos);
        do{
            System.out.println("1.Insertar alumno  2.Ver nota por nombre  3.Ver todos los alumnos  4.Sumar notas  5.Eliminar alumno por nombre  6.Modificar nota por alumno  7.Salir");
            resp=sc.nextInt();
            switch(resp){
                case 1:
                    System.out.println("introduce nombre");
                    nombre=sc.next();
                    System.out.println("introduce nota");
                    nota=sc.nextInt();
                    if(pos<alumnos.length+1){
                    alumnos[pos]=new Alumno(nombre,nota);
                    pos++;   
                    }else{
                        System.out.println("lleno");
                    }              
                    break;
                case 2:
                    System.out.println("introduce nombre");
                    nombre=sc.next();
                    for (int i = 0; i < alumnos.length; i++) {
                        if(alumnos[i]!=null){
                          if(alumnos[i].getNombre().equalsIgnoreCase(nombre)){
                              System.out.println("tiene un "+ alumnos[i].getNota());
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
                    System.out.println("la media es: " + suma/contS);
                    break;
                case 5:
                    System.out.println("introduce el nombre");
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
                    System.out.println("introduce el nombre");
                    nombre = sc.next();
                    System.out.println("introduce la nueva nota");
                    nota = sc.nextInt();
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
    
}
