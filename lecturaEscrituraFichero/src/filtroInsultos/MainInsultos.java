/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package filtroInsultos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class MainInsultos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el texto");
        String frase = sc.nextLine();
        String[][] diccionario = new String[5][2];
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("original.txt"));
            bw.write(frase);
            bw.close();

            FileReader fr = new FileReader("codec.txt");
            BufferedReader br = new BufferedReader(fr);
            String linea = br.readLine();

            int cont = 0;
            while (linea != null) {
                String[] split = linea.split(":");
                diccionario[cont][0] = split[0];
                diccionario[cont][1] = split[1];
                cont++;
                linea = br.readLine();
            }

            br.close();
            
            for (int i = 0; i < diccionario.length; i++) {
                frase=frase.replaceAll(diccionario[i][0], diccionario[i][1]);
            }
            bw = new BufferedWriter(new FileWriter("definitivo.txt"));
            bw.write(frase);
            bw.close();
            
        } catch (IOException e) {
            System.out.println("no se puede leer");
        }
        /*
        for (int i = 0; i < diccionario.length; i++) {
                System.out.println(Arrays.toString(diccionario[i]));
            }
         */
    }

}
