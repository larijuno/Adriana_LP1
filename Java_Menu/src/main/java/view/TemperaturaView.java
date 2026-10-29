package view;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Temperatura;

public class TemperaturaView extends BaseView {

    private final TextField[] txtTemp = new TextField[12];
    private final Button btnAnalisar;
    private final TextArea txtAnalise = new TextArea();

    public TemperaturaView() {
        super("Temperatura em São José dos Campos");
        btnAnalisar = botaoPrincipal("Analisar temperaturas");

        GridPane form = novoFormulario();
        for (int i = 0; i < 12; i++) {
            txtTemp[i] = new TextField(String.valueOf(Temperatura.PADRAO[i]));
            txtTemp[i].setPrefWidth(70);
            int coluna = (i / 6) * 3;   // meses 0-5 na 1ª coluna, 6-11 na 2ª
            int linha = i % 6;
            form.add(new Label(Temperatura.MESES[i]), coluna, linha);
            form.add(txtTemp[i], coluna + 1, linha);
            form.add(new Label("ºC"), coluna + 2, linha);
        }

        txtAnalise.setEditable(false);
        txtAnalise.setPrefRowCount(15);
        txtAnalise.setPrefWidth(400);
        txtAnalise.getStyleClass().add("caixa");

        VBox direita = new VBox(14);
        direita.getChildren().addAll(lblResultado, txtAnalise);

        HBox conteudo = new HBox(18);
        conteudo.getChildren().addAll(cartao(form, btnAnalisar), direita);

        corpo.getChildren().addAll(
                regra("Temperatura média de cada mês. Você pode alterar os valores. Abaixo de 18 ºC é \"Frio\"."),
                conteudo);
    }

    public TextField[] getTxtTemp() {
        return txtTemp;
    }

    public Button getBtnAnalisar() {
        return btnAnalisar;
    }

    public void setAnalise(String texto) {
        txtAnalise.setText(texto);
    }
}
