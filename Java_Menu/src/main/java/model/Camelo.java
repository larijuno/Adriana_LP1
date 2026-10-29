package model;

//5-OS TRINTA E CINCO CAMELOS
//Somos irmãos e recebemos como herança esses 35 camelos. Segundo a vontade expressa de meu pai,
//devo eu receber a metade, o meu irmão Hamed Namir uma terça parte, e ao Harim, o mais moço,
//deve tocar apenas a nona parte.
//
//Entrada: Quantidade de camelos, parcela de divisões.
//Processamento: cálculo
//Saída: lista com a quantidade de camelos para cada pessoa.

public class Camelo {

    private int qtdCamelos;
    private int irmao1;
    private int irmao2;
    private int irmao3;

    public Camelo() {
    }

    public Camelo(int qtdCamelos) {
        this.qtdCamelos = qtdCamelos;
    }

    // Mesma lógica do exercício original
    public void camelo() {
        if (qtdCamelos % 2 == 0) {
            irmao1 = qtdCamelos / 2;
            irmao2 = qtdCamelos / 3;
            irmao3 = qtdCamelos / 9;
        } else {
            irmao1 = (qtdCamelos + 1) / 2;
            irmao2 = (qtdCamelos + 1) / 3;
            irmao3 = (qtdCamelos + 1) / 9;
        }
    }

    public int getSobra() {
        return qtdCamelos - irmao1 - irmao2 - irmao3;
    }

    public int getQtdCamelos() {
        return qtdCamelos;
    }

    public void setQtdCamelos(int qtdCamelos) {
        this.qtdCamelos = qtdCamelos;
    }

    public int getIrmao1() {
        return irmao1;
    }

    public int getIrmao2() {
        return irmao2;
    }

    public int getIrmao3() {
        return irmao3;
    }
}
