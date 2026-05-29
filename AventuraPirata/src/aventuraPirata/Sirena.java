/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aventuraPirata;

import javax.sound.midi.MidiChannel;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.Synthesizer;

/**
 *
 * @author mnedac
 */
public class Sirena extends Elemento implements Interactuar{
    private int rand1;
    private int rand2;
    private int rand3;
    public Sirena() {
        posX=4;
        posY=3;
        letra='S';
    }

    @Override
    public void accion() {
        int[]notas={60,62,64,65,67,69,72};
        
    try{
    Synthesizer sintetizador = MidiSystem.getSynthesizer();
    sintetizador.open();
    MidiChannel[]canales = sintetizador.getChannels();
    MidiChannel canalPiano = canales[7];
  
    rand1=(int)(Math.random()*6);
    rand2=(int)(Math.random()*6);
    rand3=(int)(Math.random()*6);
    
    canalPiano.noteOn(notas[rand1], 100);
    Thread.sleep(1000);
    canalPiano.noteOn(notas[rand2], 100);
    Thread.sleep(1000);
    canalPiano.noteOn(notas[rand3], 100);
    Thread.sleep(1000);
    
    sintetizador.close();
    
}   catch(Exception e){
        System.out.println("ha petao");
    }
   }

    public int getRand1() {
        return rand1;
    }

    public void setRand1(int rand1) {
        this.rand1 = rand1;
    }

    public int getRand2() {
        return rand2;
    }

    public void setRand2(int rand2) {
        this.rand2 = rand2;
    }

    public int getRand3() {
        return rand3;
    }

    public void setRand3(int rand3) {
        this.rand3 = rand3;
    }
    
}
