package controller;

import model.Multiplo;
import view.MultiploView;

public class MultiploController {

    private final Multiplo model;
    private final MultiploView view;

    public MultiploController(Multiplo model, MultiploView view) {
        this.model = model;
        this.view = view;
        view.getBtnVerificar().setOnAction(e -> verificar());
    }

    private void verificar() {
        try {
            model.setNum1(Formatacao.lerInt(view.getTxtNum1()));
            model.setNum2(Formatacao.lerInt(view.getTxtNum2()));
            view.setResultado(model.multiplicar());
        } catch (NumberFormatException ex) {
            view.setErro("Digite dois números inteiros válidos.");
        }
    }
}
