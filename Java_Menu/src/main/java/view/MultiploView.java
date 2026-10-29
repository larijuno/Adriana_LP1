package view;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class MultiploView extends BaseView {

    private final TextField txtNum1 = new TextField();
    private final TextField txtNum2 = new TextField();
    private final Button btnVerificar;

    public MultiploView() {
        super("Verificação de Múltiplo");
        btnVerificar = botaoPrincipal("Verificar");

        GridPane form = novoFormulario();
        form.add(new Label("Digite um número:"), 0, 0);
        form.add(txtNum1, 1, 0);
        form.add(new Label("Digite outro número:"), 0, 1);
        form.add(txtNum2, 1, 1);

        corpo.getChildren().addAll(cartao(form, btnVerificar), lblResultado);
    }

    public TextField getTxtNum1() {
        return txtNum1;
    }

    public TextField getTxtNum2() {
        return txtNum2;
    }

    public Button getBtnVerificar() {
        return btnVerificar;
    }
}
