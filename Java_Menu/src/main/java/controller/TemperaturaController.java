package controller;

import javafx.scene.control.TextField;
import model.Temperatura;
import view.TemperaturaView;

public class TemperaturaController {

    private final Temperatura model;
    private final TemperaturaView view;

    public TemperaturaController(Temperatura model, TemperaturaView view) {
        this.model = model;
        this.view = view;
        view.getBtnAnalisar().setOnAction(e -> analisar());
    }

    private void analisar() {
        TextField[] campos = view.getTxtTemp();
        int[] temp = new int[campos.length];
        try {
            for (int i = 0; i < campos.length; i++) {
                temp[i] = Formatacao.lerInt(campos[i]);
            }
        } catch (NumberFormatException ex) {
            view.setErro("Digite uma temperatura inteira válida em todos os meses.");
            view.setAnalise("");
            return;
        }
        model.setTemp(temp);
        model.temperatura();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < temp.length; i++) {
            sb.append(Temperatura.MESES[i]).append(" ").append(temp[i])
              .append("ºC: ").append(model.classificar(i)).append("\n");
        }
        sb.append("\nMédia anual de 2025: ").append(Formatacao.numero(model.getMedia())).append("ºC");

        view.setAnalise(sb.toString());
        view.setResultado(model.getConclusao());
    }
}
