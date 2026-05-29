/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strarwars;

/**
 *
 * @author mnedac
 */
public class Karel extends Leia{
    public Karel(){
        super();
        lado_oscuro=true;
        diplomacia=3;
        habilidad_espadaLaser=4;
    }

    @Override
    public void hablar() {
        System.out.println("hola, soy tu nieto");
    }
    
}
