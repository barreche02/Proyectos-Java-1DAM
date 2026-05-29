/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package claseTexto;

/**
 *
 * @author mnedac
 */
public class Texto {
    int tamaño;
    String cadena;
    
    Texto(int tamaño){
        this.tamaño=tamaño;
        cadena="";
    }
    
    void insertarPrimero(String texto){    
        if(texto.length()+cadena.length()<=tamaño){
            cadena = texto + cadena;
        }else{
            System.out.println("no puedo");
        }
    }
    
    void insertarFinal(String texto){    
        if(texto.length()+cadena.length()<=tamaño){
            cadena = cadena + texto;
        }else{
            System.out.println("no puedo");
        }
    }
    
    int numeroVocal(){
       int numV=0;
        for (int i = 0; i < cadena.length(); i++) {
            if(cadena.charAt(i)=='a'||cadena.charAt(i)=='e'||cadena.charAt(i)=='i'||cadena.charAt(i)=='o'||cadena.charAt(i)=='u'){
                numV++;
            }
        }
       return numV;
    }
    
    void mostrar(){
        System.out.println(cadena);
    }
}
