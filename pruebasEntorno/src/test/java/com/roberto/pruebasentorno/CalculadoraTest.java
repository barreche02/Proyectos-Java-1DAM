/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.roberto.pruebasentorno;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author mnedac
 */
public class CalculadoraTest {
    
    /*@Test
    public void prueba(){
        //izq = resultado -- der = lo q quiero evaluar
        assertEquals(8,Math.pow(2,3));
    }*/

    @Test
    public void testSumar() {     
        assertEquals(7, Calculadora.sumar(3, 4));
    }

    @Test
    public void testResta() {
    }

    @Test
    public void testMultiplicacion() {
    }

    @Test
    public void testDivision() {
    }

    @Test
    public void testValorAbsoluto() {
    }

    @Test
    public void testPotencia() {
    }
    
}
