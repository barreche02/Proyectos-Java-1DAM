/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lecturaescriturafichero;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;

/**
 *
 * @author mnedac
 */
public class LecturaEscrituraFichero {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        File dir = new File("C:\\Users\\mnedac\\Desktop"); 
        File f = new File (dir, "prueba.txt");
        
        /*System.out.println("d exist "+dir.exists());
        System.out.println("f is file "+f.isFile());
        System.out.println("d is file "+dir.isFile());
        System.out.println("f is directory "+f.isDirectory());
        System.out.println("d is directory "+dir.isDirectory());
        System.out.println("f get parent "+f.getParentFile());
        System.out.println("d getparent"+dir.getParent());
        System.out.println("d absolute path "+dir.getAbsolutePath());
        */
        
        /*
        Date fecha = new Date(dir.lastModified());
        System.out.println(fecha);
        */
        
        /*
        File[] archivos = dir.listFiles();
        String tipo = f.isDirectory()? "Directorio" : "Fichero";
        long bytes = f.length();
        
        for (int i = 0; i < archivos.length; i++) {
            tipo = archivos[i].isDirectory()? "Directorio" : "Fichero";
            bytes = archivos[i].length();
            System.out.println(archivos[i].getName()+" es un "+tipo+" y ocupa "+bytes);
        }
        */
        FileReader fr = null;
        char letra=' ';
        try{
           fr = new FileReader(f); 
           int num = fr.read();     
           while(num!=-1){
               letra=(char)num;
               System.out.print(letra);
               num=fr.read();
           } 
           fr.close(); 
        }
        catch(IOException e){
            System.err.println("error al abrir el archivo");
        }
    
        FileWriter fw=null;
        try{
            //fw = new FileWriter(f, true);
            fw = new FileWriter("prueba3.txt",true);
            BufferedWriter bw = new BufferedWriter(fw);
            String s = "Me gusta programar";
            bw.write(s);
            bw.newLine();
            bw.write(s);
            bw.newLine();
            bw.close();
            /*String linea1 = "Primera linea";
            String salto = System.lineSeparator();
            String linea2 = "Segunda linea";
            String total = linea1 + salto + linea2 + salto;

            for (int i = 0; i < total.length(); i++) {
                fw.write(total.charAt(i));
            }
            */
            
            
        }
        catch(Exception e){
            System.out.println("error al escribir");
        }
        finally{
            try{
                if(fw!=null){
                    fw.close();
                }
            }
            catch(Exception e){
                System.out.println("error");
            }
        }
       
        BufferedReader br = new BufferedReader (fr);
        try{
           String linea = br.readLine();
        while(linea!=null){
            System.out.println(linea);
            linea = br.readLine();
            }
        br.close();
        }
        catch(IOException e){
            System.out.println("error");
        }
        
    }

    
}
