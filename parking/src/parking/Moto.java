/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parking;

/**
 *
 * @author mnedac
 */
public class Moto extends Vehiculo{
    private String letra;
    private int ruedas;
    public Moto(String matricula){
        super(matricula);
        letra="M";
        ruedas=2;
    }
    
}
