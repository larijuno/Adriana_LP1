package view;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class ViagemView extends BaseView {

    private final TextField txtKm = new TextField();
    private final TextField txtGas = new TextField();
    private final Button btnCalcular;

    public ViagemView() {
        super("Calculadora de viagem");
        btnCalcular = botaoPrincipal("Calcular");

        GridPane form = novoFormulario();
        form.add(new Label("Digite a distância da viagem (km):"), 0, 0);
        form.add(txtKm, 1, 0);
        form.add(new Label("Digite o preço do combustível (R$):"), 0, 1);
        form.add(txtGas, 1, 1);

        corpo.getChildren().addAll(
                regra("O carro faz 12 km/L. Viagens com mais de 500 km têm 5% de desconto."),
                cartao(form, btnCalcular),
                lblResultado);
    }

    public TextField getTxtKm() {
        return txtKm;
    }

    public TextField getTxtGas() {
        return txtGas;
    }

    public Button getBtnCalcular() {
        return btnCalcular;
    }
}
