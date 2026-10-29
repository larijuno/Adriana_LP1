package view;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Produto;

public class CompraView extends BaseView {

    // Uma linha por categoria: ComboBox (produto) + Spinner (quantidade)
    private final List<ComboBox<Produto>> combos = new ArrayList<>();
    private final List<Spinner<Integer>> quantidades = new ArrayList<>();
    private final Button btnCalcular;
    private final TextArea txtCaixa = new TextArea();

    public CompraView(Map<String, List<Produto>> catalogo) {
        super("Compra com desconto");
        btnCalcular = botaoPrincipal("Calcular compra");

        GridPane form = novoFormulario();
        form.add(new Label("Item"), 0, 0);
        form.add(new Label("Opção"), 1, 0);
        form.add(new Label("Quantidade"), 2, 0);

        int linha = 1;
        for (Map.Entry<String, List<Produto>> categoria : catalogo.entrySet()) {
            ComboBox<Produto> combo = new ComboBox<>();
            combo.getItems().addAll(categoria.getValue());
            combo.getSelectionModel().selectFirst();
            combo.setPrefWidth(300);

            Spinner<Integer> qtd = new Spinner<>(0, 99, 0);
            qtd.setPrefWidth(90);

            form.add(new Label(categoria.getKey()), 0, linha);
            form.add(combo, 1, linha);
            form.add(qtd, 2, linha);

            combos.add(combo);
            quantidades.add(qtd);
            linha++;
        }

        txtCaixa.setEditable(false);
        txtCaixa.setPrefRowCount(18);
        txtCaixa.setPrefWidth(470);
        txtCaixa.getStyleClass().add("caixa");

        // Esquerda: escolha dos itens | Direita: resultado e listagem do caixa
        VBox direita = new VBox(14);
        direita.getChildren().addAll(lblResultado, txtCaixa);

        HBox conteudo = new HBox(18);
        conteudo.getChildren().addAll(cartao(form, btnCalcular), direita);

        corpo.getChildren().addAll(regra("Compras acima de R$ 100,00 têm 10% de desconto."), conteudo);
    }

    public List<ComboBox<Produto>> getCombos() {
        return combos;
    }

    public List<Spinner<Integer>> getQuantidades() {
        return quantidades;
    }

    public Button getBtnCalcular() {
        return btnCalcular;
    }

    public void setCaixa(String texto) {
        txtCaixa.setText(texto);
    }
}
