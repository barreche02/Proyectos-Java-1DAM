package medacquenoentras;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author Roberto Fernández Sánchez
 */
public class LeerPersona {

    public static void main(String[] args) {
        try{
           FileReader fr = new FileReader("personas.txt");
            BufferedReader br = new BufferedReader(fr);             
            String linea = br.readLine();
            String[]lineas=new String[100];  
            int cont=0;
            while(linea!=null){   
            lineas[cont]=linea;
            linea = br.readLine();   
            cont++;
            }
            br.close(); 
            for (int i = 0; i < lineas.length; i++) {
                if(lineas[i]!=null){
                    System.out.println(lineas[i].toString());
                }
            }          
        }catch(IOException e){
            System.out.println("Error al leer el archivo");
        }
        
    }
    
}
