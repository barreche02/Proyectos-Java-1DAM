/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema4;

/**
 *
 * @author mnedac
 */
public class repaso {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int random;
        int cont=0;
        char[]hebra1=new char[16];
        char[]hebra2=new char[16];
        char[]hebra3=new char[16];
        char[]hebra4=new char[16];
        random =(int)(Math.random()*4+1);
        for (int i = 0; i < 4; i++) {           
            hebra1[i]='A';
            hebra2[i]='T';
            hebra3[i]='G';  
            switch (random) {
                case 1:
                    hebra4[i]='A';
                    break;
                case 2:
                    hebra4[i]='G';
                    break;
                case 3:
                    hebra4[i]='T';
                    break;
                case 4:
                    hebra4[i]='C';
                    break;
                default:
                    break;
            }
        }
        random =(int)(Math.random()*4+1);
        for (int i = 4; i < 8; i++) {
            
            hebra1[i]='T';
            hebra2[i]='A';
            hebra3[i]='C';  
            switch (random) {
                case 1:
                    hebra4[i]='A';
                    break;
                case 2:
                    hebra4[i]='G';
                    break;
                case 3:
                    hebra4[i]='T';
                    break;
                case 4:
                    hebra4[i]='C';
                    break;
                default:
                    break;
            }
        }
        random =(int)(Math.random()*4+1);
        for (int i = 8; i < 12; i++) {         
            hebra1[i]='G';
            hebra2[i]='G';
            hebra3[i]='T';
            switch (random) {
                case 1:
                    hebra4[i]='A';
                    break;
                case 2:
                    hebra4[i]='G';
                    break;
                case 3:
                    hebra4[i]='T';
                    break;
                case 4:
                    hebra4[i]='C';
                    break;
                default:
                    break;
            }
            
        }
        random =(int)(Math.random()*4+1);
        for (int i = 12; i < 16; i++) {           
            hebra1[i]='C';
            hebra2[i]='C';
            hebra3[i]='A'; 
            switch (random) {
                case 1:
                    hebra4[i]='A';
                    break;
                case 2:
                    hebra4[i]='G';
                    break;
                case 3:
                    hebra4[i]='T';
                    break;
                case 4:
                    hebra4[i]='C';
                    break;
                default:
                    break;
            }
        }
        
       
        
        mostrar(hebra1);
        System.out.println(" ");
        mostrar(hebra2);
        System.out.println(" ");
        mostrar(hebra3);
        System.out.println(" ");
        mostrar(hebra4);
            
    }

    private static void mostrar(char[] hebra1) {
        for (int i = 0; i < hebra1.length; i++) {
            System.out.print(hebra1[i]+" ");
        }
    }
    
}
