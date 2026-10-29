package model;

/** Um produto do supermercado (descrição + preço). */
public class Produto {

    private final String descricao;
    private final double preco;

    public Produto(String descricao, double preco) {
        this.descricao = descricao;
        this.preco = preco;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPreco() {
        return preco;
    }

    // Usado pelo ComboBox para mostrar o produto na tela
    @Override
    public String toString() {
        return String.format("%s - R$ %.2f", descricao, preco);
    }
}
