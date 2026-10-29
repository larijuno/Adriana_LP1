package controller;

import model.Camelo;
import view.CameloView;

public class CameloController {

    private final Camelo model;
    private final CameloView view;

    public CameloController(Camelo model, CameloView view) {
        this.model = model;
        this.view = view;
        view.getBtnDividir().setOnAction(e -> dividir());
    }

    private void dividir() {
        try {
            int qtd = Formatacao.lerInt(view.getTxtQtd());
            if (qtd <= 0) {
                view.setErro("A quantidade de camelos deve ser maior que zero.");
                return;
            }
            model.setQtdCamelos(qtd);
            model.camelo();

            // Mesmas mensagens do exercício original
            view.setResultado(
                    "O irmao mais velho receberá " + model.getIrmao1() + " camelos\n"
                  + "O irmao do meio receberá " + model.getIrmao2() + " camelos\n"
                  + "O irmao mais novo receberá " + model.getIrmao3() + " camelos\n"
                  + "Sobra para o matemático " + model.getSobra() + " camelo(s)");
        } catch (NumberFormatException ex) {
            view.setErro("Digite uma quantidade inteira de camelos.");
        }
    }
}
