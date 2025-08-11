package com.example;

/**
 * Classe que implementa as operações matemáticas básicas e avançadas de uma calculadora.
 * Fornece métodos para somar, subtrair, multiplicar, dividir, calcular porcentagem e raiz quadrada.
 */
public class Calculadora {

    /**
     * Soma dois números de ponto flutuante.
     *
     * @param a O primeiro número.
     * @param b O segundo número.
     * @return O resultado da soma.
     */
    public double somar(double a, double b) {
        return a + b;
    }

    /**
     * Subtrai o segundo número do primeiro.
     *
     * @param a O número do qual se subtrai (minuendo).
     * @param b O número a ser subtraído (subtraendo).
     * @return O resultado da subtração.
     */
    public double subtrair(double a, double b) {
        return a - b;
    }

    /**
     * Multiplica dois números de ponto flutuante.
     *
     * @param a O primeiro fator.
     * @param b O segundo fator.
     * @return O resultado da multiplicação.
     */
    public double multiplicar(double a, double b) {
        return a * b;
    }

    /**
     * Divide o primeiro número pelo segundo.
     *
     * @param a O dividendo.
     * @param b O divisor.
     * @return O resultado da divisão.
     * @throws IllegalArgumentException se o divisor for zero.
     */
    public double dividir(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Não é possível dividir por zero.");
        }
        return a / b;
    }

    /**
     * Calcula a porcentagem de um número.
     *
     * @param numero O número sobre o qual a porcentagem será calculada.
     * @param percentual O valor do percentual a ser aplicado.
     * @return O resultado do cálculo de porcentagem.
     */
    public double porcentagem(double numero, double percentual) {
        return (numero * percentual) / 100.0;
    }

    /**
     * Calcula a raiz quadrada de um número.
     *
     * @param a O número para o qual a raiz quadrada será calculada.
     * @return A raiz quadrada do número.
     * @throws IllegalArgumentException se o número for negativo.
     */
    public double raizQuadrada(double a) {
        if (a < 0) {
            throw new IllegalArgumentException("Não é possível calcular a raiz de um número negativo.");
        }
        return Math.sqrt(a);
    }
}