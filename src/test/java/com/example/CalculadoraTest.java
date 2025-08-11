package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de testes unitários para a classe {@link Calculadora}.
 * Garante que todas as operações matemáticas estão funcionando como esperado.
 */
public class CalculadoraTest {

    private Calculadora calc;

    /**
     * Configura o ambiente de teste inicializando um novo objeto Calculadora
     * antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        calc = new Calculadora();
    }

    /**
     * Testa o método de soma com números positivos e negativos.
     */
    @Test
    @DisplayName("Teste de Soma")
    public void testSomar() {
        assertEquals(5.0, calc.somar(2, 3));
        assertEquals(-1.0, calc.somar(-2, 1));
        assertEquals(0.0, calc.somar(-2, 2));
        assertEquals(4.5, calc.somar(2.0, 2.5));
    }

    /**
     * Testa o método de subtração com diferentes combinações de números.
     */
    @Test
    @DisplayName("Teste de Subtração")
    public void testSubtrair() {
        assertEquals(-1.0, calc.subtrair(2, 3));
        assertEquals(5.0, calc.subtrair(10, 5));
        assertEquals(-5.0, calc.subtrair(-2, 3));
        assertEquals(0.5, calc.subtrair(3.0, 2.5));
    }

    /**
     * Testa o método de multiplicação.
     */
    @Test
    @DisplayName("Teste de Multiplicação")
    public void testMultiplicar() {
        assertEquals(6.0, calc.multiplicar(2, 3));
        assertEquals(0.0, calc.multiplicar(10, 0));
        assertEquals(-15.0, calc.multiplicar(5, -3));
        assertEquals(6.25, calc.multiplicar(2.5, 2.5));
    }

    /**
     * Testa o método de divisão, incluindo o caso de divisão por zero.
     */
    @Test
    @DisplayName("Teste de Divisão")
    public void testDividir() {
        assertEquals(2.0, calc.dividir(10, 5));
        assertEquals(2.5, calc.dividir(5, 2));

        // Teste para divisão por zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calc.dividir(10, 0);
        });

        String expectedMessage = "Não é possível dividir por zero.";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));
    }

    /**
     * Testa o método de cálculo de porcentagem.
     */
    @Test
    @DisplayName("Teste de Porcentagem")
    public void testPorcentagem() {
        assertEquals(10.0, calc.porcentagem(200, 5));
        assertEquals(50.0, calc.porcentagem(100, 50));
        assertEquals(0.0, calc.porcentagem(100, 0));
    }

    /**
     * Testa o método de cálculo da raiz quadrada, incluindo o caso de número negativo.
     */
    @Test
    @DisplayName("Teste de Raiz Quadrada")
    public void testRaizQuadrada() {
        assertEquals(9.0, calc.raizQuadrada(81));
        assertEquals(1.4142135623730951, calc.raizQuadrada(2));

        // Teste para raiz de número negativo
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calc.raizQuadrada(-4);
        });

        String expectedMessage = "Não é possível calcular a raiz de um número negativo.";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));
    }
}