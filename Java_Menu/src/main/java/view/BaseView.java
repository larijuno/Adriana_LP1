package view;

import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

/**
 * Parte comum a todas as telas: cabeçalho com título, corpo da janela
 * e um rótulo para mostrar o resultado (normal, sucesso ou erro).
 * As cores ficam no arquivo estilo.css.
 */
public abstract class BaseView {

    protected final VBox root = new VBox(0);
    protected final VBox corpo = new VBox(16);
    protected final Label lblTitulo = new Label();
    protected final Label lblResultado = new Label();

    protected BaseView(String titulo) {
        Label lblSubtitulo = new Label("EXERCÍCIOS JAVA");
        lblSubtitulo.getStyleClass().add("subtitulo");

        lblTitulo.setText(titulo);
        lblTitulo.getStyleClass().add("titulo");

        VBox cabecalho = new VBox(2);
        cabecalho.getStyleClass().add("cabecalho");
        cabecalho.getChildren().addAll(lblSubtitulo, lblTitulo);

        corpo.getStyleClass().add("corpo");

        // O resultado fica escondido até haver algo para mostrar
        lblResultado.getStyleClass().add("resultado");
        lblResultado.setWrapText(true);
        lblResultado.setMaxWidth(Double.MAX_VALUE);
        lblResultado.setVisible(false);
        lblResultado.setManaged(false);

        root.getStyleClass().add("fundo");
        root.setMinWidth(460);
        root.getChildren().addAll(cabecalho, corpo);
    }

    protected GridPane novoFormulario() {
        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(10);
        return grid;
    }

    protected VBox cartao(Node... nos) {
        VBox cartao = new VBox(14);
        cartao.getStyleClass().add("cartao");
        cartao.getChildren().addAll(nos);
        return cartao;
    }

    protected Button botaoPrincipal(String texto) {
        Button botao = new Button(texto);
        botao.getStyleClass().add("botao-principal");
        return botao;
    }

    protected Label regra(String texto) {
        Label rotulo = new Label(texto);
        rotulo.getStyleClass().add("regra");
        rotulo.setWrapText(true);
        rotulo.setMaxWidth(Double.MAX_VALUE);
        return rotulo;
    }

    public Parent getRoot() {
        return root;
    }

    public void setResultado(String texto) {
        mostrar(texto, null);
    }

    public void setSucesso(String texto) {
        mostrar(texto, "sucesso");
    }

    public void setErro(String texto) {
        mostrar(texto, "erro");
    }

    private void mostrar(String texto, String estilo) {
        lblResultado.getStyleClass().removeAll("sucesso", "erro");
        if (estilo != null) {
            lblResultado.getStyleClass().add(estilo);
        }
        lblResultado.setText(texto);
        lblResultado.setVisible(true);
        lblResultado.setManaged(true);
    }
}
