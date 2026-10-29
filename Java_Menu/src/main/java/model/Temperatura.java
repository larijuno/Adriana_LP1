package model;

//Uma estação meteorológica registrou a temperatura média do município de São José dos Campos.
// Leia cada temperatura em graus Celsius. Se estiver abaixo de 18 °C, informe "Frio";
// caso contrário, informe "Temperatura agradável".
// Em seguida, determine se em São José dos Campos a temperatura é, em geral, agradável ou faz frio.

public class Temperatura {

    public static final String[] MESES = {
            "Jan", "Fev", "Mar", "Abr", "Mai", "Jun",
            "Jul", "Ago", "Set", "Out", "Nov", "Dez"
    };

    // Temperaturas usadas como valor inicial (as mesmas do exercício original)
    public static final int[] PADRAO = {
            24, 24, 24, 22, 19, 18,
            18, 19, 20, 22, 23, 24
    };

    private int[] temp;
    private double media;

    public Temperatura() {
        this(PADRAO.clone());
    }

    public Temperatura(int[] temp) {
        this.temp = temp;
    }

    // Mesma lógica do exercício original: soma as temperaturas e calcula a média
    public void temperatura() {
        int soma = 0;
        for (int i = 0; i < MESES.length; i++) {
            soma += temp[i];
        }
        media = soma / 12.0;
    }

    public String classificar(int mes) {
        if (temp[mes] < 18) {
            return "Frio";
        } else {
            return "Temperatura agradável.";
        }
    }

    public String getConclusao() {
        if (media < 18) {
            return "Em geral, a temperatura em São José dos Campos é fria.";
        } else {
            return "Em geral, a temperatura em São José dos Campos é agradável.";
        }
    }

    public double getMedia() {
        return media;
    }

    public int[] getTemp() {
        return temp;
    }

    public void setTemp(int[] temp) {
        this.temp = temp;
    }
}
