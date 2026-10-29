package view;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class AluguelView extends BaseView {

    private final TextField txtDia = new TextField();
    private final TextField txtKm = new TextField();
    private final Button btnCalcular;

    public AluguelView() {
        super("Aluguel de carro");
        btnCalcular = botaoPrincipal("Calcular aluguel");

        GridPane form = novoFormulario();
        form.add(new Label("Quantidade de dias alugado:"), 0, 0);
        form.add(txtDia, 1, 0);
        form.add(new Label("Quilometragem percorrida:"), 0, 1);
        form.add(txtKm, 1, 1);

        corpo.getChildren().addAll(
                regra("Regras: Diária R$ 90,00 | 100 km inclusos por dia | R$ 0,50 por km extra."),
                cartao(form, btnCalcular),
                lblResultado);
    }

    public TextField getTxtDia() {
        return txtDia;
    }

    public TextField getTxtKm() {
        return txtKm;
    }

    public Button getBtnCalcular() {
        return btnCalcular;
    }
}
