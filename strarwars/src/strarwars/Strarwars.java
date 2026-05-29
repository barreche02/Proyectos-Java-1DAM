/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package strarwars;

/**
 *
 * @author mnedac
 */
public class Strarwars {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Dark_Vader d1 = new Dark_Vader();
        Luke l1 = new Luke();
        Leia l2 = new Leia();
        Karel k =new Karel();
        d1.hablar();
        l1.hablar();
        l2.hablar();
        k.hablar();
        /*Dark_Vader[] jedis = new Dark_Vader[5];
        jedis[0]=d1;
        jedis[1]=l1;
        jedis[2]=l2;
        jedis[3]=k;*/
        Dark_Vader[]jedis={d1,l1,l2,k};
        //System.out.println(jedis[2].getDiplomacia());//no deja
        System.out.println(jedis[3]);
        jedis[1].hablar();
        Dark_Vader l3 = new Luke();
        //Luke l4 = new Dark_Vader();//no deja
    }
    
}
