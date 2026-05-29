/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica6fernándezsánchez;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author mnedac
 */
public class Practica6FernándezSánchez {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Dato datos[] = new Dato[10];
        try {
            BufferedReader bf = new BufferedReader(new FileReader("telemetria.txt"));
            String linea = bf.readLine();
            int cont = 0;
            while (linea != null) {
                String[] split = linea.split(":");
                try {
                    datos[cont] = new Dato(split[0], Double.parseDouble(split[1]), split[2]);
                } catch (ErrorUnidadException eu) {
                    try {
                        datos[cont] = new Dato(split[0], Double.parseDouble(split[1])*4.4, "NEWTON");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                } catch (NumberFormatException e) {
                    try {
                       datos[cont] = new Dato(split[0],0.0, "NEWTON"); 
                    } catch (Exception e1) {
                        System.out.println(e1.getMessage());
                    }
                    
                }
                cont++;
                linea = bf.readLine();
            }
            bf.close();

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("memoria de la sonda llena ignorando datos sobrantes");
        } catch (IOException e) {
            System.out.println("error de archivo");
        }
        
        try {
        BufferedWriter bw = new BufferedWriter(new FileWriter("resultado.txt",true));  
            for (int i = 0; i < datos.length; i++) {
                bw.write(datos[i].toString());
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("error de archivo");
        }
        
    }

}
