/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.text.DecimalFormat;

/**
 * Classe utilitária para cálculos relacionados ao Aluno.
 * RF04: Cálculo de IMC.
 */
public class CalculadoraIMC {

    private static final DecimalFormat df = new DecimalFormat("0.00");

    /**
     * Calcula o Índice de Massa Corporal (IMC).
     * Fórmula: Peso / (Altura * Altura)
     * * @param peso Em kg (ex: 80.5)
     * @param altura Em metros (ex: 1.75)
     * @return O valor do IMC formatado.
     */
    public static String calcular(double peso, double altura) {
        if (altura <= 0 || peso <= 0) {
            return "N/A";
        }
        double imc = peso / (altura * altura);
        return df.format(imc);
    }

    /**
     * Retorna a classificação do IMC.
     * * @param imc O valor numérico do IMC.
     * @return A string de classificação.
     */
    public static String getClassificacao(double imc) {
        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc < 24.9) {
            return "Normal";
        } else if (imc < 29.9) {
            return "Sobrepeso";
        } else if (imc < 34.9) {
            return "Obesidade Grau I";
        } else if (imc < 39.9) {
            return "Obesidade Grau II";
        } else {
            return "Obesidade Grau III";
        }
    }
    
    /**
     * Método de conveniência que aceita o IMC como String.
     */
    public static String getClassificacao(String imcStr) {
        try {
            // Tratamento para o caso de "N/A"
            double imc = Double.parseDouble(imcStr.replace(",", "."));
            return getClassificacao(imc);
        } catch (NumberFormatException e) {
            return "Dados inválidos";
        }
    }
}
