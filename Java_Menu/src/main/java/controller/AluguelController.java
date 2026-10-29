package controller;

import model.Aluguel;
import view.AluguelView;

public class AluguelController {

    private final Aluguel model;
    private final AluguelView view;

    public AluguelController(Aluguel model, AluguelView view) {
        this.model = model;
        this.view = view;
        view.getBtnCalcular().setOnAction(e -> calcular());
    }

    private void calcular() {
        try {
            int dia = Formatacao.lerInt(view.getTxtDia());
            double km = Formatacao.lerDouble(view.getTxtKm());
            if (dia <= 0 || km < 0) {
                view.setErro("Informe pelo menos 1 dia e uma quilometragem válida.");
                return;
            }
            model.setDia(dia);
            model.setKm(km);
            model.alugar();

            // Mesmas mensagens do exercício original
            StringBuilder sb = new StringBuilder();
            if (!model.isDentroDoLimite()) {
                sb.append("Preço das diárias: ").append(Formatacao.moeda(model.getPrecoBase())).append("\n");
                sb.append("Km excedidos: ").append(Formatacao.numero(model.getKmExtra())).append(" km\n");
                sb.append("Taxa extra por km: ").append(Formatacao.moeda(model.getTaxaExtra())).append("\n");
            } else {
                sb.append("Dentro do limite de km do plano.\n");
            }
            sb.append("O valor total do aluguel ficou: ").append(Formatacao.moeda(model.getPrecoTotal()));
            view.setResultado(sb.toString());
        } catch (NumberFormatException ex) {
            view.setErro("Digite números válidos para dias e quilometragem.");
        }
    }
}
