/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package brawlstars;

/**
 *
 * @author mnedac
 */
public class Shelly extends Brawler{

    public Shelly() throws BrawlException {
        //super(3600, 1200, "Shelly");
        super(-500,1200,"Shelly");
        //super(134/0,1200,"Shelly");
    }

    @Override
    public void usarSuper() {
        System.out.println("Shely usa superbalas dispersas");
    }
    
}
