package controller;

import java.util.List;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import model.Aluguel;
import model.Camelo;
import model.Compra;
import model.Login;
import model.Multiplo;
import model.Temperatura;
import model.Viagem;
import view.AluguelView;
import view.CameloView;
import view.CompraView;
import view.LoginView;
import view.MenuView;
import view.MultiploView;
import view.ObjetosView;
import view.Tema;
import view.TemperaturaView;
import view.ViagemView;

/** Controller do menu: abre a janela do exercício escolhido (o antigo "Main" com menu). */
public class MenuController {

    public MenuController(MenuView view) {
        List<Button> botoes = view.getBotoes();
        for (int i = 0; i < botoes.size(); i++) {
            int num = i + 1;
            botoes.get(i).setOnAction(e -> abrir(num));
        }
    }

    private void abrir(int num) {
        Parent root;

        if (num == 1) {
            MultiploView v = new MultiploView();
            new MultiploController(new Multiplo(), v);
            root = v.getRoot();

        } else if (num == 2) {
            LoginView v = new LoginView();
            new LoginController(new Login(), v);
            root = v.getRoot();

        } else if (num == 3) {
            CompraView v = new CompraView(Compra.catalogo());
            new CompraController(new Compra(), v);
            root = v.getRoot();

        } else if (num == 4) {
            TemperaturaView v = new TemperaturaView();
            new TemperaturaController(new Temperatura(), v);
            root = v.getRoot();

        } else if (num == 5) {
            CameloView v = new CameloView();
            new CameloController(new Camelo(), v);
            root = v.getRoot();

        } else if (num == 6) {
            ViagemView v = new ViagemView();
            new ViagemController(new Viagem(), v);
            root = v.getRoot();

        } else if (num == 7) {
            AluguelView v = new AluguelView();
            new AluguelController(new Aluguel(), v);
            root = v.getRoot();

        } else if (num >= 8 && num <= 11) {
            // Parte 2: uma janela para cada imagem, com os 3 objetos dela
            String[][] objetos = {
                    {"Manequim", "Arara", "Estante"},
                    {"Trilha", "Bicicleta", "Arvore"},
                    {"Mascara", "Parede", "Estatua"},
                    {"Cabelo", "Rosto", "Desenho"}
            };
            ObjetosView v = new ObjetosView("Imagem " + (num - 7), objetos[num - 8]);
            new ObjetosController(v);
            root = v.getRoot();

        } else {
            return; // opção inválida
        }

        Stage janela = new Stage();
        String opcao = MenuView.OPCOES[num - 1];
        janela.setTitle(opcao.substring(opcao.indexOf("-") + 2));
        Scene cena = new Scene(root);
        Tema.aplicar(cena);
        janela.setScene(cena);
        janela.show();
    }
}
