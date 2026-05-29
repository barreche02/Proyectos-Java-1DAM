/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mayusculas;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author mnedac
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        FileWriter fw=null;
        FileReader fr=null;
        try{                
            fr = new FileReader("champions.txt");
            BufferedReader br = new BufferedReader(fr);    
            
            String linea = br.readLine();
            String[]lineas=new String[4];  
            int cont=0;
            while(linea!=null){   
            lineas[cont]=linea;
            linea = br.readLine();   
            cont++;
            }
            br.close();
             
            fw = new FileWriter("champions.txt");
            BufferedWriter bw = new BufferedWriter(fw);
            
            for (int i = 0; i < lineas.length; i++) {
                bw.write(lineas[i].toUpperCase());
                bw.newLine();
            }          
            bw.close();
        }
        catch(IOException e){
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
    }
    
}
