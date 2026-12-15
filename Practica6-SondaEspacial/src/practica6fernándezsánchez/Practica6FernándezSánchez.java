package practica6fernándezsánchez;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class Practica6FernándezSánchez {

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
            System.out.println("Memoria de la sonda llena: se ignoran los datos sobrantes");
        } catch (IOException e) {
            System.out.println("Error al leer o escribir el archivo");
        }
        
        try {
        BufferedWriter bw = new BufferedWriter(new FileWriter("resultado.txt",true));  
            for (int i = 0; i < datos.length; i++) {
                bw.write(datos[i].toString());
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Error al leer o escribir el archivo");
        }
        
    }

}
