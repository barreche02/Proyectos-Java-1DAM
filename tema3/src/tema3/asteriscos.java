/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema3;

/**
 *
 * @author mnedac
 */
public class asteriscos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        /*for (int filas = 5; filas>0; filas--) {
            for (int columnas = 0; columnas < filas;columnas++) {
                System.out.print("* ");
                
            }
            System.out.println("");
       }*/
        for (int filas = 0; filas<5; filas++) {
            for (int columnas = 0; columnas<5;columnas++) {
                if (filas==2&&columnas==2) {
                    System.out.print("  ");
                }else{
                   System.out.print("* ");  
                }                    
    }
            System.out.println(" ");  
  }          
 }
}