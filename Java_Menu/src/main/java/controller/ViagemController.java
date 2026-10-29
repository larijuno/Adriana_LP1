package controller;

import model.Viagem;
import view.ViagemView;

public class ViagemController {

    private final Viagem model;
    private final ViagemView view;

    public ViagemController(Viagem model, ViagemView view) {
        this.model = model;
        this.view = view;
        view.getBtnCalcular().setOnAction(e -> calcular());
    }

    private void calcular() {
        try {
            double km = Formatacao.lerDouble(view.getTxtKm());
            double gas = Formatacao.lerDouble(view.getTxtGas());
            if (km <= 0 || gas <= 0) {
                view.setErro("Distância e preço do combustível devem ser maiores que zero.");
                return;
            }
            model.setKm(km);
            model.setGas(gas);
            model.viajar();

            // Mesmas mensagens do exercício original
            String texto = "O seu total ficou " + Formatacao.moeda(model.getGasto());
            if (model.temDesconto()) {
                texto += "\nO seu total com o desconto de 5%, pela viagem ser de mais de 500km, ficou "
                        + Formatacao.moeda(model.getX());
            }
            view.setResultado(texto);
        } catch (NumberFormatException ex) {
            view.setErro("Digite números válidos (ex.: 550 e 5,89).");
        }
    }
}
