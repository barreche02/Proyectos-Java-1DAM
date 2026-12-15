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
 * @author Roberto Fernández Sánchez
 */
public class MedacQueNoEntras {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char resp =' ';
        do{
            System.out.println("Introduce el nombre");
            String nombre = sc.next();
            try{
            System.out.println("Introduce la edad");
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
                    System.out.println("Error al guardar el registro de errores");
                }            
            }catch(InputMismatchException e){
                System.out.println("La edad debe ser un número");
                try{
                  BufferedWriter bw = new BufferedWriter(new FileWriter("errores.txt",true));  
                  Date fecha = new Date();
                  SimpleDateFormat fd = new SimpleDateFormat("dd/MM/YYYY/HH:mm:ss");
                  String fechaS =fd.format(fecha);
                  bw.write("Error genérico"+" || "+fechaS);
                  bw.newLine();
                  bw.close();
                }catch(IOException ie){
                    System.out.println("Error al guardar el registro de errores");
                }
            }catch(Exception e){
                System.out.println("Error al guardar los datos");
            }
            System.out.println("¿Quieres introducir otro nombre? (y/n)");
            resp=sc.next().charAt(0);
        }while(resp!='n');
    }
    
}
