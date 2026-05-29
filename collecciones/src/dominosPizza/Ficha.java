/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominosPizza;

/**
 *
 * @author mnedac
 */
public class Ficha  implements Comparable<Ficha>{
    private int valor1;
    private int valor2;
    private Integer peso;

    public Ficha(int valor1, int valor2){
        this.valor1 = valor1;
        this.valor2 = valor2;
        
        if(valor1==valor2){
            peso = valor1 + 12;   
        }else{
            peso = valor1 + valor2;
        }
        
    }

    @Override
    public String toString() {
        return valor1+":"+valor2;
    }

    @Override
    public int compareTo(Ficha f) {
        return peso.compareTo(f.peso);
    }

    public int getValor1() {
        return valor1;
    }

    public void setValor1(int valor1) {
        this.valor1 = valor1;
    }

    public int getValor2() {
        return valor2;
    }

    public void setValor2(int valor2) {
        this.valor2 = valor2;
    }

    public Integer getPeso() {
        return peso;
    }

    public void setPeso(Integer peso) {
        this.peso = peso;
    }
    
}
