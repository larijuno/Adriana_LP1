package model;

//Leia a quantidade de dias e a quilometragem percorrida.
// Calcule o preço do aluguel considerando uma diária fixa
// e uma cobrança adicional por quilômetro acima de determinado limite.
// Regras: Diária R$ 90.00 | 100 km inclusos por dia | R$ 0.50 por km extra.

public class Aluguel {

    private int dia;
    private double km;
    private double limiteKm;
    private double precoBase;
    private double kmExtra;
    private double taxaExtra;
    private double precoTotal;

    public Aluguel() {
    }

    public Aluguel(int dia, double km) {
        this.dia = dia;
        this.km = km;
    }

    // Mesma lógica do exercício original
    public void alugar() {
        limiteKm = dia * 100;
        precoBase = dia * 90;

        if (km > limiteKm) {
            kmExtra = km - limiteKm;
            taxaExtra = kmExtra * 0.50;
            precoTotal = precoBase + taxaExtra;
        } else {
            kmExtra = 0;
            taxaExtra = 0;
            precoTotal = precoBase;
        }
    }

    public boolean isDentroDoLimite() {
        return km <= limiteKm;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public double getKm() {
        return km;
    }

    public void setKm(double km) {
        this.km = km;
    }

    public double getLimiteKm() {
        return limiteKm;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public double getKmExtra() {
        return kmExtra;
    }

    public double getTaxaExtra() {
        return taxaExtra;
    }

    public double getPrecoTotal() {
        return precoTotal;
    }
}
