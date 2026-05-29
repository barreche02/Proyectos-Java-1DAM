/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package robots;

/**
 *
 * @author mnedac
 */
public class Fregar extends Robot{

    public Fregar(int bateria, String nombre) {
        super(bateria, nombre);
        letra='f';
    }

    @Override
    public void ejecutar(char[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                if(bateria>0 && tablero[i][j]=='b'){
                    tablero[i][j]=letra;
                    bateria=bateria-2;
                }else{
                    i=tablero.length+1;
                    j=tablero.length+1;
                }
            }
        }
    }
    
    public void cleanFregar(){
        System.out.println("probando Fregar");
    }
    
}
