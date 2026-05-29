/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parking;

/**
 *
 * @author mnedac
 */
public class Aparcamiento {
    private Vehiculo [][] vehiculos = new Vehiculo[3][3];
    private int posx;
    private int posy;
    private boolean lleno;
    
    Aparcamiento(){
        lleno=false;
        posx=0;
        posy=0;
    }
    public void agregarCoche(Coche c){
        if(!lleno){              
              vehiculos [posx][posy]=c; 
              posy++;
              if(posy==3){
                  posy=0;
                  posx++;
              }          
            if(posx==3){
                lleno=true;
                System.out.println("esta lleno");
            }    
        }      
    }
    public void agregarMoto(Moto m){
        if(!lleno){              
              vehiculos [posx][posy]=m; 
              posy++;
              if(posy==3){
                  posy=0;
                  posx++;
              }          
            if(posx==3){
                lleno=true;
                System.out.println("esta lleno");
            }    
        } 
    }
    public void mostrar(){
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(vehiculos[i][j]);            
            }
            System.out.println("");
        }
    }
}
