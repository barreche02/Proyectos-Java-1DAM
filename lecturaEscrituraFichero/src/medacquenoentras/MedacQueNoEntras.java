/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package medacquenoentras;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class MedacQueNoEntras {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char resp =' ';
        do{
            System.out.println("introduce el nombre");
            String nombre = sc.next();
            try{
            System.out.println("introduce la edad");
            int edad = sc.nextInt();    
            Persona p1 = new Persona(nombre,edad);
            BufferedWriter bw = new BufferedWriter(new FileWriter("personas.txt",true));
            bw.write(p1.toString());
            bw.newLine();
            bw.close();
            }catch(EdadIncorrecta e){
                System.out.println(e.getMessage());
                try{
                  BufferedWriter bw = new BufferedWriter(new FileWriter("errores.txt",true)); 
                  Date fecha = new Date();
                  SimpleDateFormat fd = new SimpleDateFormat("dd/MM/YYYY/HH:mm:ss");
                  String fechaS =fd.format(fecha);
                  bw.write(e.getMessage()+" || "+fechaS);
                  bw.newLine();
                  bw.close();
                }catch(IOException ie){
                    System.out.println("error");
                }            
            }catch(InputMismatchException e){
                System.out.println("error");
                try{
                  BufferedWriter bw = new BufferedWriter(new FileWriter("errores.txt",true));  
                  Date fecha = new Date();
                  SimpleDateFormat fd = new SimpleDateFormat("dd/MM/YYYY/HH:mm:ss");
                  String fechaS =fd.format(fecha);
                  bw.write("error generico"+" || "+fechaS);
                  bw.newLine();
                  bw.close();
                }catch(IOException ie){
                    System.out.println("error");
                }
            }catch(Exception e){
                System.out.println("error");
            }
            System.out.println("quieres introducir otro nombre? (y/n)");
            resp=sc.next().charAt(0);
        }while(resp!='n');
    }
    
}
