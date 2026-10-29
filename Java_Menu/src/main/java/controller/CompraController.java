package controller;

import model.Compra;
import model.ItemCompra;
import view.CompraView;

public class CompraController {

    private final Compra model;
    private final CompraView view;

    public CompraController(Compra model, CompraView view) {
        this.model = model;
        this.view = view;
        view.getBtnCalcular().setOnAction(e -> calcular());
    }

    private void calcular() {
        // Monta a compra com o que está selecionado na tela
        model.limpar();
        for (int i = 0; i < view.getCombos().size(); i++) {
            model.adicionar(view.getCombos().get(i).getValue(),
                    view.getQuantidades().get(i).getValue());
        }

        if (model.getItens().isEmpty()) {
            view.setErro("Escolha a quantidade de pelo menos um item.");
            view.setCaixa("");
            return;
        }

        model.comprar();

        // Listagem do caixa: item, quantidade, preço unitário e preço parcial
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-28s %3s %9s %10s%n", "Item", "Qtd", "Preço", "Parcial"));
        sb.append("-".repeat(53)).append("\n");
        for (ItemCompra item : model.getItens()) {
            sb.append(String.format("%-28s %3d %9s %10s%n",
                    item.getProduto().getDescricao(),
                    item.getQuantidade(),
                    Formatacao.moeda(item.getProduto().getPreco()),
                    Formatacao.moeda(item.getSubtotal())));
        }
        sb.append("-".repeat(53)).append("\n");
        sb.append("Total: ").append(Formatacao.moeda(model.getTotal())).append("\n");
        if (model.temDesconto()) {
            sb.append("Desconto de 10%: - ")
              .append(Formatacao.moeda(model.getTotal() - model.getValor())).append("\n");
        }
        sb.append("VALOR FINAL A PAGAR: ").append(Formatacao.moeda(model.getValor()));
        view.setCaixa(sb.toString());

        // Mesmas mensagens do exercício original
        if (model.temDesconto()) {
            view.setSucesso("O seu total ficou " + Formatacao.moeda(model.getTotal()) + "\n"
                    + "O seu total com o desconto de 10% ficou " + Formatacao.moeda(model.getValor()));
        } else {
            view.setResultado("O seu total ficou " + Formatacao.moeda(model.getTotal()));
        }
    }
}
