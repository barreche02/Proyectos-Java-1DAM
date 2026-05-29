/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parking;

/**
 *
 * @author mnedac
 */
public class Coche extends Vehiculo{
    private String letra;
    private int ruedas;
    public Coche(String matricula){
        super(matricula);
        letra="C";
        ruedas=4;
    }
    
}
