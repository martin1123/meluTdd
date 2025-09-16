package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculadoraTest {

    @Test
    public void testSumar() {
        Calculadora calculadora = new Calculadora();

        int resultado = calculadora.sumar(10,45);

        assertEquals(55, resultado);
    }

    @Test
    public void testDividir() {
        Calculadora calculadora = new Calculadora();

        int resultado = calculadora.dividir(10,2);

        assertEquals(5, resultado);
    }

    @Test
    public void shouldReturnSumOfTwoNumbersWhenReceiveSumOperation() {
        Calculadora calculadora = new Calculadora();

        int resultado = calculadora.operar(Operacion.SUMA, 5, 6);

        assertEquals(11, resultado);
    }

    @Test
    public void shouldReturnSubstractOfTwoNumbersWhenReceiveSubsOperation() {
        Calculadora calculadora = new Calculadora();

        int resultado = calculadora.operar(Operacion.RESTA, 10, 2);

        assertEquals(8, resultado);
    }

    @Test
    public void shouldReturnMultiplyOfTwoNumbersWhenReceiveMultOperation() {
        Calculadora calculadora = new Calculadora();

        int resultado = calculadora.operar(Operacion.MULTIPLICACION, 10, 2);

        assertEquals(20, resultado);
    }

    @Test
    public void shouldReturnDivOfTwoNumbersWhenReceiveDivOperation() {
        Calculadora calculadora = new Calculadora();

        int resultado = calculadora.operar(Operacion.DIVISION, 10, 2);

        assertEquals(5, resultado);
    }

}
