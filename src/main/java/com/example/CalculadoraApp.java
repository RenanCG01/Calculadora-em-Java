package com.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Classe que constrói e exibe a interface gráfica da calculadora.
 * Utiliza a biblioteca Swing para criar os componentes visuais e gerencia
 * a interação do usuário, delegando os cálculos para a classe {@link Calculadora}.
 */
public class CalculadoraApp {

    private final Calculadora calc = new Calculadora();
    private JTextField display;
    private String operadorAtual = "";
    private double valor1 = 0;
    private boolean novoNumero = true;

    /**
     * Construtor que inicializa a interface gráfica da calculadora.
     */
    public CalculadoraApp() {
        // Configurações do Frame principal
        JFrame frame = new JFrame("Calculadora");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(340, 540);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null); // Centraliza na tela
        frame.setLayout(new BorderLayout());

        // --- Painel do Display ---
        display = new JTextField("0");
        display.setEditable(false);
        display.setBackground(new Color(45, 45, 45));
        display.setForeground(Color.WHITE);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Segoe UI", Font.BOLD, 60));
        display.setBorder(new EmptyBorder(20, 10, 20, 10));
        frame.add(display, BorderLayout.NORTH);

        // --- Painel dos Botões ---
        JPanel panelBotoes = new JPanel();
        panelBotoes.setLayout(new GridLayout(5, 4, 10, 10));
        panelBotoes.setBackground(new Color(55, 55, 55));
        panelBotoes.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Nomes dos botões
        String[] botoes = {
                "C", "√", "%", "/",
                "7", "8", "9", "*",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "+/-", "0", ".", "="
        };

        // Adiciona os botões ao painel
        for (String texto : botoes) {
            JButton botao = criarBotao(texto);
            panelBotoes.add(botao);
        }

        frame.add(panelBotoes, BorderLayout.CENTER);

        // Finaliza a configuração do Frame
        frame.setVisible(true);
    }

    /**
     * Cria e estiliza um botão para a calculadora.
     *
     * @param texto O texto (rótulo) do botão.
     * @return Um objeto JButton estilizado e com ActionListener.
     */
    private JButton criarBotao(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createEmptyBorder());

        // Estilização condicional
        if ("0123456789.".contains(texto)) {
            botao.setBackground(new Color(80, 80, 80));
            botao.setForeground(Color.WHITE);
        } else if ("=".equals(texto)) {
            botao.setBackground(new Color(255, 159, 10));
            botao.setForeground(Color.WHITE);
        } else {
            botao.setBackground(new Color(65, 65, 65));
            botao.setForeground(Color.WHITE);
        }

        // Adiciona o listener de ação
        botao.addActionListener(new BotaoListener());

        return botao;
    }

    /**
     * ActionListener interno para manipular os eventos de clique dos botões.
     */
    private class BotaoListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String comando = e.getActionCommand();

            try {
                // Lógica para números
                if ("0123456789".contains(comando)) {
                    if (novoNumero) {
                        display.setText(comando);
                        novoNumero = false;
                    } else {
                        if (display.getText().equals("0")) {
                            display.setText(comando);
                        } else {
                            display.setText(display.getText() + comando);
                        }
                    }
                } else if (".".equals(comando)) {
                    if (!display.getText().contains(".")) {
                        display.setText(display.getText() + ".");
                    }
                } else if ("C".equals(comando)) {
                    // Limpar tudo
                    display.setText("0");
                    valor1 = 0;
                    operadorAtual = "";
                    novoNumero = true;
                } else if ("+/-".equals(comando)) {
                    // Inverter sinal
                    double valor = Double.parseDouble(display.getText());
                    display.setText(String.valueOf(valor * -1));
                } else if ("√".equals(comando)) {
                    double valor = Double.parseDouble(display.getText());
                    double resultado = calc.raizQuadrada(valor);
                    display.setText(String.valueOf(resultado));
                    novoNumero = true;
                } else if ("%".equals(comando)) {
                    double valor = Double.parseDouble(display.getText());
                    double resultado = calc.porcentagem(valor1, valor);
                    display.setText(String.valueOf(resultado));
                    novoNumero = true;
                } else if ("=".equals(comando)) {
                    // Calcular resultado final
                    if (!operadorAtual.isEmpty()) {
                        double valor2 = Double.parseDouble(display.getText());
                        double resultado = executarOperacao(valor1, valor2, operadorAtual);
                        display.setText(formatarResultado(resultado));
                        operadorAtual = "";
                        novoNumero = true;
                    }
                } else { // Operadores (+, -, *, /)
                    valor1 = Double.parseDouble(display.getText());
                    operadorAtual = comando;
                    novoNumero = true;
                }
            } catch (Exception ex) {
                display.setText("Erro");
                novoNumero = true;
            }
        }
    }

    /**
     * Executa a operação matemática com base no operador fornecido.
     *
     * @param v1 O primeiro valor.
     * @param v2 O segundo valor.
     * @param op O operador (+, -, *, /).
     * @return O resultado da operação.
     */
    private double executarOperacao(double v1, double v2, String op) {
        switch (op) {
            case "+": return calc.somar(v1, v2);
            case "-": return calc.subtrair(v1, v2);
            case "*": return calc.multiplicar(v1, v2);
            case "/": return calc.dividir(v1, v2);
            default: return 0;
        }
    }

    /**
     * Formata o resultado para exibição, removendo o ".0" de números inteiros.
     *
     * @param resultado O número a ser formatado.
     * @return A string formatada.
     */
    private String formatarResultado(double resultado) {
        if (resultado == (long) resultado) {
            return String.format("%d", (long) resultado);
        } else {
            return String.format("%s", resultado);
        }
    }

    /**
     * Ponto de entrada principal da aplicação.
     *
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        // Garante que a GUI seja criada na thread de despacho de eventos
        SwingUtilities.invokeLater(CalculadoraApp::new);
    }
}