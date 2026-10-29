package model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

//3-Compra com desconto
//Um supermercado oferece desconto de 10% para compras acima de R$ 100.
//Lucas foi comprar os itens: Arroz, Feijão, Óleo de soja, Açúcar, Café, Macarrão,
//Farinha, Fubá de milho, Molho ou extrato de tomate e Sal refinado.
//Se o valor for maior que R$ 100, aplique o desconto; caso contrário, mantenha o preço original.
//Saída: listagem do caixa (item, quantidade, preço parcial) e o valor final a ser pago.

public class Compra {

    private final List<ItemCompra> itens = new ArrayList<>();
    private double total;   // valor da compra (sem desconto)
    private double valor;   // valor final a pagar (com desconto, se houver)

    // Catálogo: categoria -> opções (mesmos produtos e preços do exercício original)
    public static Map<String, List<Produto>> catalogo() {
        Map<String, List<Produto>> c = new LinkedHashMap<>();
        c.put("Arroz", List.of(new Produto("Arroz tipo 1 - 5 kg", 25)));
        c.put("Feijão", List.of(
                new Produto("Feijão Carioca 1 kg", 5),
                new Produto("Feijão Preto 1 kg", 6),
                new Produto("Feijão Carioca 2 kg", 9),
                new Produto("Feijão Preto 2 kg", 11)));
        c.put("Óleo de soja", List.of(new Produto("Óleo de soja 900 ml", 6)));
        c.put("Açúcar", List.of(
                new Produto("Açúcar Refinado 1 kg", 4),
                new Produto("Açúcar Cristal 1 kg", 5)));
        c.put("Café", List.of(
                new Produto("Café torrado e moído 250 g", 18),
                new Produto("Café torrado e moído 500 g", 32)));
        c.put("Macarrão", List.of(
                new Produto("Macarrão Espaguete 500 g", 6),
                new Produto("Macarrão Parafuso 500 g", 6)));
        c.put("Farinha", List.of(
                new Produto("Farinha de trigo 500 g", 5),
                new Produto("Farinha de mandioca 500 g", 5),
                new Produto("Farinha de trigo 1 kg", 9),
                new Produto("Farinha de mandioca 1 kg", 10)));
        c.put("Fubá de milho", List.of(new Produto("Fubá de milho 500 g", 4)));
        c.put("Tomate", List.of(
                new Produto("Molho de tomate 300 g", 3),
                new Produto("Extrato de tomate 300 g", 4)));
        c.put("Sal", List.of(new Produto("Sal refinado 1 kg", 2)));
        return c;
    }

    /** Adiciona um item ao caixa (quantidades zero são ignoradas). */
    public void adicionar(Produto produto, int quantidade) {
        if (quantidade > 0) {
            itens.add(new ItemCompra(produto, quantidade));
        }
    }

    public void limpar() {
        itens.clear();
    }

    // Mesma lógica do exercício original: soma tudo e, se passar de R$ 100, tira 10%
    public void comprar() {
        total = 0;
        for (ItemCompra item : itens) {
            total = total + item.getSubtotal();
        }
        if (total > 100) {
            valor = total - ((total / 100) * 10);
        } else {
            valor = total;
        }
    }

    public boolean temDesconto() {
        return total > 100;
    }

    public List<ItemCompra> getItens() {
        return itens;
    }

    public double getTotal() {
        return total;
    }

    public double getValor() {
        return valor;
    }
}
