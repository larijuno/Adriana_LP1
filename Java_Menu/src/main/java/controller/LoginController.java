package controller;

import model.Login;
import view.LoginView;

public class LoginController {

    private final Login model;
    private final LoginView view;

    public LoginController(Login model, LoginView view) {
        this.model = model;
        this.view = view;
        view.getBtnEntrar().setOnAction(e -> entrar());
    }

    private void entrar() {
        try {
            model.setSenha(Formatacao.lerInt(view.getTxtSenha()));
        } catch (NumberFormatException ex) {
            view.setErro("A senha deve conter apenas números.");
            return;
        }

        if (model.isAcessoPermitido()) {
            view.setSucesso(model.login());
        } else {
            view.setErro(model.login());
        }
    }
}
