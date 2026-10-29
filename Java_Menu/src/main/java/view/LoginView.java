package view;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.GridPane;

public class LoginView extends BaseView {

    private final PasswordField txtSenha = new PasswordField();
    private final Button btnEntrar;

    public LoginView() {
        super("Bem vindo(a)!");
        btnEntrar = botaoPrincipal("Entrar");

        GridPane form = novoFormulario();
        form.add(new Label("Digite sua senha:"), 0, 0);
        form.add(txtSenha, 1, 0);

        corpo.getChildren().addAll(cartao(form, btnEntrar), lblResultado);
    }

    public PasswordField getTxtSenha() {
        return txtSenha;
    }

    public Button getBtnEntrar() {
        return btnEntrar;
    }
}
