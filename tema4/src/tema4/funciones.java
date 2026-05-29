/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema4;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class funciones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("introduce una letra");
        char resp=sc.next().charAt(0);
        boolean esvocal = vocal(resp);
        System.out.println(esvocal);
        
        /*
        int a =4;
        int b =5;
        System.out.println(suma(a,b));
*/
        /*
        int[] d ={2,4};
        int[] e ={4,6};
        int[] f = new int[2];
        f = resta(d,e);
        System.out.println(Arrays.toString(f));
*/
        /*
        int resultado=aleatorio(5);
        System.out.println(resultado);
        int resultado2=aleatorio(10);
        System.out.println(resultado2);
        int resultado3=aleatorio(99);
        System.out.println(resultado3);
*/  
        

        
    }


    private static int suma(int a, int b) {
        int c = a + b;
        return c;
    }

    private static int[] resta(int[] d, int[] e) {
        int[]f =new int[2];
        for (int i = 0; i < d.length; i++) {
           f[i]=d[i]-e[i];        
        }
         return f;
    }

    private static int aleatorio(int a) {
        int num = (int) (Math.random()*a);
        return num;
    }

    private static boolean vocal(char resp) {
        boolean esvocal=true;
        if(resp!='a'&&resp!='e'&&resp!='i'&&resp!='o'&&resp!='u'){
             esvocal= false;
        }
        return esvocal;        
               
    }
  
}
