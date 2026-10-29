package view;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class CameloView extends BaseView {

    private final TextField txtQtd = new TextField("35");
    private final Button btnDividir;

    public CameloView() {
        super("Os trinta e cinco camelos");
        btnDividir = botaoPrincipal("Dividir a herança");

        GridPane form = novoFormulario();
        form.add(new Label("Digite a quantidade de camelos:"), 0, 0);
        form.add(txtQtd, 1, 0);

        corpo.getChildren().addAll(
                regra("O mais velho recebe 1/2, o do meio 1/3 e o mais novo 1/9."),
                cartao(form, btnDividir),
                lblResultado);
    }

    public TextField getTxtQtd() {
        return txtQtd;
    }

    public Button getBtnDividir() {
        return btnDividir;
    }
}
