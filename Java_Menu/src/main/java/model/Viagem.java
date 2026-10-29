package model;

//Leia a distância da viagem e o preço do combustível.
// Calcule quanto será gasto, considerando que o carro faz 12 km/L.
// Se a viagem tiver mais de 500 km, aplique um desconto de 5% no custo calculado.

public class Viagem {

    private double km;
    private double gas;
    private double gasto;
    private double desconto;
    private double x;   // total com desconto

    public Viagem() {
    }

    public Viagem(double km, double gas) {
        this.km = km;
        this.gas = gas;
    }

    // Mesma lógica do exercício original
    public void viajar() {
        gasto = ((km / 12.0) * gas);

        if (km > 500) {
            desconto = ((gasto / 100) * 5);
            x = (gasto - desconto);
        } else {
            desconto = 0;
            x = gasto;
        }
    }

    public boolean temDesconto() {
        return km > 500;
    }

    public double getKm() {
        return km;
    }

    public void setKm(double km) {
        this.km = km;
    }

    public double getGas() {
        return gas;
    }

    public void setGas(double gas) {
        this.gas = gas;
    }

    public double getGasto() {
        return gasto;
    }

    public double getDesconto() {
        return desconto;
    }

    public double getX() {
        return x;
    }
}
