package view;

import java.util.ArrayList;
import java.util.List;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/** Tela inicial: o menu com os 7 exercícios. */
public class MenuView {

    public static final String[] OPCOES = {
            "1 - Verificação de Múltiplo",
            "2 - Sistema de Login Simplificado",
            "3 - Compra com desconto",
            "4 - Temperatura",
            "5 - Os trinta e cinco camelos",
            "6 - Calculadora de viagem",
            "7 - Aluguel de carro",
            "8 - Imagem 1 (Manequim, Arara, Estante)",
            "9 - Imagem 2 (Trilha, Bicicleta, Arvore)",
            "10 - Imagem 3 (Mascara, Parede, Estatua)",
            "11 - Imagem 4 (Cabelo, Rosto, Desenho)"
    };

    private final VBox root = new VBox(0);
    private final List<Button> botoes = new ArrayList<>();

    public MenuView() {
        Label subtitulo = new Label("EXERCÍCIOS JAVA");
        subtitulo.getStyleClass().add("subtitulo");
        Label titulo = new Label("Qual você deseja executar?");
        titulo.getStyleClass().add("titulo");

        VBox cabecalho = new VBox(2);
        cabecalho.getStyleClass().add("cabecalho");
        cabecalho.getChildren().addAll(subtitulo, titulo);

        VBox corpo = new VBox(8);
        corpo.getStyleClass().add("corpo");
        for (int i = 0; i < OPCOES.length; i++) {
            Button botao = new Button(OPCOES[i]);
            botao.getStyleClass().add("botao-menu");
            if (i >= 7) {
                botao.getStyleClass().add("botao-objetos");   // parte 2 com outra cor
            }
            botao.setMaxWidth(Double.MAX_VALUE);
            botoes.add(botao);
            corpo.getChildren().add(botao);
        }

        root.getStyleClass().add("fundo");
        root.setMinWidth(400);
        root.getChildren().addAll(cabecalho, corpo);
    }

    public List<Button> getBotoes() {
        return botoes;
    }

    public Parent getRoot() {
        return root;
    }
}
