/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strarwars;

/**
 *
 * @author mnedac
 */
public class Luke extends Dark_Vader {
    public Luke(){
        super();
        lado_oscuro=false;
        habilidad_espadaLaser=2;
    }

    @Override
    public void hablar() {
        System.out.println("hola soy tu hijo");
    }
    
}
