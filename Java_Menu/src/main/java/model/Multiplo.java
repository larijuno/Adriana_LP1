package model;

//Entrada: Dois números inteiros.
//Processamento: Verificar se o primeiro é múltiplo do segundo.
//Saída: Resultado da verificação.

public class Multiplo {

    private int num1;
    private int num2;

    public Multiplo() {
    }

    public Multiplo(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    // Mesma lógica do exercício original; em vez de imprimir, devolve o texto do resultado
    public String multiplicar() {
        int n1 = num1;
        int n2 = num2;
        int x;

        if (n1 == 0 || n2 == 0) {
            return "Qualquer número vezes 0 é 0";
        }

        if (n1 < n2) {
            x = n1;
            n1 = n2;
            n2 = x;
        }
        if ((n1 % n2) == 0) {
            return n1 + " é múltiplo de " + n2
                    + "\nO resultado é " + n1 / n2;
        }
        return n1 + " não é múltiplo de " + n2;
    }

    public int getNum1() {
        return num1;
    }

    public void setNum1(int num1) {
        this.num1 = num1;
    }

    public int getNum2() {
        return num2;
    }

    public void setNum2(int num2) {
        this.num2 = num2;
    }
}
