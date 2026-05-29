/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excepcionesbanco;

/**
 *
 * @author mnedac
 */
public class Cuenta {
    private String titular;
    private int numero;
    private double saldo;

    public Cuenta(String titular, int numero, double saldo) throws SaldoInsuficienteException {
        if(saldo<0){
            throw new SaldoInsuficienteException("no se puede hacer ese movimiento, saldo insuficiente");
        }
        this.titular = titular;
        this.numero = numero;
        this.saldo = saldo;
    }
    
    
    void movimiento(double valor) throws SaldoInsuficienteException{
        if(saldo+valor<0){
            throw new SaldoInsuficienteException("no se puede hacer ese movimiento, saldo insuficiente");
        }
        saldo+=valor;
    }

    @Override
    public String toString() {
        return "Cuenta{" + "titular=" + titular + ", numero=" + numero + ", saldo=" + saldo + '}';
    }
    
}
