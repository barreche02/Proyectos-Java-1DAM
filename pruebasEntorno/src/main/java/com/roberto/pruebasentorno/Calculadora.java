/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.roberto.pruebasentorno;

/**
 *
 * @author mnedac
 */
public class Calculadora {
    public static int sumar(int a, int b){
        return a + b;
    }
    public static int resta(int a, int b){
        return a - b;
    }
    public static int multiplicacion(int a, int b){
        return a * b;
    }
    public static int division(int a, int b){
        if(b==0){
            throw new ArithmeticException("no se puede dividir por 0");
        }
        return a / b;
    }
    public static int valorAbsoluto(int a){
        if(a<0){
            return -a;
        }
        return a;
    }
    public static int potencia(int a, int b){
        if(b < 0){
            throw new ArithmeticException("el exponente no puede ser negativo");
        }
        int aux=1;
        for (int i = 0; i < b; i++) {
            aux*=a;
        }
        return aux;
    }
}
