/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aventuraPirata;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author mnedac
 */
public class AventuraPirata {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Jugador j1 = new Jugador();
        Elemento[][]tablero=new Elemento[5][5];
        rellenar(tablero,j1);
        mostrar(tablero);
        int posX=0, posNuevaX=0;
        int posY=0, posNuevaY=0;
        
        Cofre c = new Cofre(1,1);
        Jugador j = new Jugador();
        Sirena s = new Sirena();
        
        j.luchar();
        s.accion();
        c.accion();
        System.out.println("inserta la primera nota (0-6 == Do-Si)");
        int nota1=sc.nextInt();
        System.out.println("inserta la segunda nota");
        int nota2=sc.nextInt();
        System.out.println("inserta la tercera nota");
        int nota3=sc.nextInt();
        if(nota1==s.getRand1()  && nota2==s.getRand2()  && nota3==s.getRand3()){
            System.out.println("has ganado");
        }else{
            System.out.println("has perdido");
        }
        /*
        do{
            System.out.println("Dime coord Y");
            posNuevaX=sc.nextInt();
            System.out.println("Dime coord Y");
            posNuevaY=sc.nextInt();
            if(tablero[posNuevaX][posNuevaY].getLetra()=='_'){
                tablero[posX][posY]=new Agua();
                tablero[posNuevaX][posNuevaY]=j;
            }else if(tablero[posNuevaX][posNuevaY].getLetra()=='P'){
                j.luchar();
                ((Pureta)tablero[posNuevaX][posNuevaY]).setVivo(false);
                tablero[posNuevaX][posNuevaY]=j;
                tablero[posX][posY]=new Agua();
            }
        }while(true);
*/
    }

    private static void rellenar(Elemento[][] tablero, Jugador j) {
        Jugador j1 = new Jugador();
        Pirata p1 = new Pirata(2,0);
        Pirata p2 = new Pirata(0,4);
        Pirata p3 = new Pirata(3,2);
        Cofre c1 = new Cofre(0,2);
        Cofre c2 = new Cofre(4,0);
        Sirena s = new Sirena();
        Agua ag = new Agua();
        for (int i = 0; i < tablero.length; i++) {
            Arrays.fill(tablero[i], ag);
        }
        tablero[0][0]=j1;
        tablero[2][0]=p1;
        tablero[0][4]=p2;
        tablero[3][2]=p3;
        tablero[0][2]=c1;
        tablero[4][0]=c2;
        tablero[3][4]=s;
    }

    private static void mostrar(Elemento[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            System.out.println(Arrays.toString(tablero[i]));
        }
    }
    
}
