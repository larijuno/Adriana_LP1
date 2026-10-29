package controller;

import java.util.Locale;

import javafx.scene.control.TextField;

/** Pequenos auxiliares para ler números da tela e formatar valores. */
public final class Formatacao {

    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    private Formatacao() {
    }

    public static String moeda(double valor) {
        return String.format(PT_BR, "R$ %.2f", valor);
    }

    public static String numero(double valor) {
        return String.format(PT_BR, "%.2f", valor);
    }

    /** Lê um inteiro do campo; lança NumberFormatException se não for um número válido. */
    public static int lerInt(TextField campo) {
        return Integer.parseInt(campo.getText().trim());
    }

    /** Lê um decimal do campo (aceita vírgula ou ponto); lança NumberFormatException se inválido. */
    public static double lerDouble(TextField campo) {
        return Double.parseDouble(campo.getText().trim().replace(',', '.'));
    }
}
